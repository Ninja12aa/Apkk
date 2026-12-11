package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ISerializer;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.ScopeType;
import io.sentry.ScopesAdapter;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.performance.ActivityLifecycleTimeSpan;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.cache.EnvelopeCache;
import io.sentry.protocol.App;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.MapObjectWriter;
import io.sentry.util.TracingUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class InternalSentrySdk {

    private enum EnvelopeEventState {
        NONE,
        ERRORED,
        UNHANDLED
    }

    public static IScope getCurrentScope() {
        final AtomicReference atomicReference = new AtomicReference();
        ScopesAdapter.getInstance().configureScope(ScopeType.COMBINED, new ScopeCallback() { // from class: io.sentry.android.core.InternalSentrySdk$$ExternalSyntheticLambda1
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                atomicReference.set(iScope.m1725clone());
            }
        });
        return (IScope) atomicReference.get();
    }

    public static Map<String, Object> serializeScope(Context context, SentryAndroidOptions sentryAndroidOptions, IScope iScope) {
        HashMap hashMap = new HashMap();
        if (iScope != null) {
            try {
                ILogger logger = sentryAndroidOptions.getLogger();
                MapObjectWriter mapObjectWriter = new MapObjectWriter(hashMap);
                DeviceInfoUtil deviceInfoUtil = DeviceInfoUtil.getInstance(context, sentryAndroidOptions);
                iScope.getContexts().setDevice(deviceInfoUtil.collectDeviceInformation(true, true));
                iScope.getContexts().setOperatingSystem(deviceInfoUtil.getOperatingSystem());
                User user = iScope.getUser();
                if (user == null) {
                    user = new User();
                    iScope.setUser(user);
                }
                if (user.getId() == null) {
                    try {
                        user.setId(Installation.id(context));
                    } catch (RuntimeException e) {
                        logger.log(SentryLevel.ERROR, "Could not retrieve installation ID", e);
                    }
                }
                App app = iScope.getContexts().getApp();
                if (app == null) {
                    app = new App();
                }
                app.setAppName(ContextUtils.getApplicationName(context));
                TimeSpan appStartTimeSpanWithFallback = AppStartMetrics.getInstance().getAppStartTimeSpanWithFallback(sentryAndroidOptions);
                if (appStartTimeSpanWithFallback.hasStarted()) {
                    app.setAppStartTime(DateUtils.toUtilDate(appStartTimeSpanWithFallback.getStartTimestamp()));
                }
                BuildInfoProvider buildInfoProvider = new BuildInfoProvider(sentryAndroidOptions.getLogger());
                PackageInfo packageInfo = ContextUtils.getPackageInfo(context, 4096, sentryAndroidOptions.getLogger(), buildInfoProvider);
                if (packageInfo != null) {
                    ContextUtils.setAppPackageInfo(packageInfo, buildInfoProvider, deviceInfoUtil, app);
                }
                iScope.getContexts().setApp(app);
                mapObjectWriter.name(SentryBaseEvent.JsonKeys.USER).value(logger, iScope.getUser());
                mapObjectWriter.name("contexts").value(logger, iScope.getContexts());
                mapObjectWriter.name("tags").value(logger, iScope.getTags());
                mapObjectWriter.name("extras").value(logger, iScope.getExtras());
                mapObjectWriter.name(SentryEvent.JsonKeys.FINGERPRINT).value(logger, iScope.getFingerprint());
                mapObjectWriter.name("level").value(logger, iScope.getLevel());
                mapObjectWriter.name(SentryBaseEvent.JsonKeys.BREADCRUMBS).value(logger, iScope.getBreadcrumbs());
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().log(SentryLevel.ERROR, "Could not serialize scope.", th);
                return new HashMap();
            }
        }
        return hashMap;
    }

    public static SentryId captureEnvelope(byte[] bArr, boolean z) {
        ScopesAdapter scopesAdapter = ScopesAdapter.getInstance();
        SentryOptions options = scopesAdapter.getOptions();
        SentryEnvelope readEnvelope = readEnvelope(options, bArr);
        if (readEnvelope == null) {
            return null;
        }
        try {
            ISerializer serializer = options.getSerializer();
            EnvelopeEventState eventStateOf = eventStateOf(readEnvelope, serializer);
            ArrayList arrayList = new ArrayList();
            Iterator<SentryEnvelopeItem> it = readEnvelope.getItems().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            boolean z2 = true;
            Session updateSession = updateSession(scopesAdapter, options, eventStateOf == EnvelopeEventState.UNHANDLED ? Session.State.Crashed : null, eventStateOf != EnvelopeEventState.NONE);
            if (updateSession != null) {
                arrayList.add(SentryEnvelopeItem.fromSession(serializer, updateSession));
                if (z && scopesAdapter.getOptions().getThreadChecker().isMainThread()) {
                    z2 = false;
                }
                deleteCurrentSessionFile(options, z2);
                if (z) {
                    scopesAdapter.startSession();
                }
            }
            return scopesAdapter.captureEnvelope(new SentryEnvelope(readEnvelope.getHeader(), arrayList));
        } catch (Throwable th) {
            options.getLogger().log(SentryLevel.ERROR, "Failed to capture envelope", th);
            return null;
        }
    }

    public static SentryId captureEnvelopeNonTerminating(byte[] bArr) {
        ScopesAdapter scopesAdapter = ScopesAdapter.getInstance();
        SentryOptions options = scopesAdapter.getOptions();
        SentryEnvelope readEnvelope = readEnvelope(options, bArr);
        if (readEnvelope == null) {
            return null;
        }
        try {
            EnvelopeEventState eventStateOf = eventStateOf(readEnvelope, options.getSerializer());
            if (eventStateOf != EnvelopeEventState.NONE) {
                updateSessionNonTerminating(eventStateOf == EnvelopeEventState.UNHANDLED);
            }
            return scopesAdapter.captureEnvelope(readEnvelope);
        } catch (Exception e) {
            options.getLogger().log(SentryLevel.ERROR, "Failed to inspect envelope events", e);
            return null;
        }
    }

    public static void updateSessionForDroppedEventNonTerminating(boolean z) {
        updateSessionNonTerminating(z);
    }

    private static void updateSessionNonTerminating(final boolean z) {
        ScopesAdapter scopesAdapter = ScopesAdapter.getInstance();
        final SentryOptions options = scopesAdapter.getOptions();
        scopesAdapter.configureScope(new ScopeCallback() { // from class: io.sentry.android.core.InternalSentrySdk$$ExternalSyntheticLambda3
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.withSession(new Scope.IWithSession() { // from class: io.sentry.android.core.InternalSentrySdk$$ExternalSyntheticLambda0
                    @Override // io.sentry.Scope.IWithSession
                    public final void accept(Session session) {
                        InternalSentrySdk.lambda$updateSessionNonTerminating$1(SentryOptions.this, r2, session);
                    }
                });
            }
        });
    }

    static /* synthetic */ void lambda$updateSessionNonTerminating$1(SentryOptions sentryOptions, boolean z, Session session) {
        boolean update;
        if (session == null) {
            sentryOptions.getLogger().log(SentryLevel.INFO, "Session is null on updateSessionNonTerminating", new Object[0]);
            return;
        }
        if (session.isTerminated()) {
            sentryOptions.getLogger().log(SentryLevel.INFO, "Session already terminated, not recording the error.", new Object[0]);
            return;
        }
        if (z) {
            update = session.recordNonTerminatingUnhandledError();
        } else {
            update = session.update(null, null, true, null);
        }
        if (update && (sentryOptions.getEnvelopeDiskCache() instanceof EnvelopeCache)) {
            ((EnvelopeCache) sentryOptions.getEnvelopeDiskCache()).persistCurrentSession(session);
        }
    }

    private static EnvelopeEventState eventStateOf(SentryEnvelope sentryEnvelope, ISerializer iSerializer) throws Exception {
        Iterator<SentryEnvelopeItem> it = sentryEnvelope.getItems().iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            SentryEvent event = it.next().getEvent(iSerializer);
            if (event != null) {
                if (event.isCrashed()) {
                    z = true;
                }
                if (event.isCrashed() || event.isErrored()) {
                    z2 = true;
                }
            }
        }
        if (z) {
            return EnvelopeEventState.UNHANDLED;
        }
        return z2 ? EnvelopeEventState.ERRORED : EnvelopeEventState.NONE;
    }

    private static SentryEnvelope readEnvelope(SentryOptions sentryOptions, byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                SentryEnvelope read = sentryOptions.getEnvelopeReader().read(byteArrayInputStream);
                byteArrayInputStream.close();
                return read;
            } finally {
            }
        } catch (IOException | IllegalArgumentException e) {
            sentryOptions.getLogger().log(SentryLevel.ERROR, "Failed to read envelope", e);
            return null;
        }
    }

    public static Map<String, Object> getAppStartMeasurement() {
        AppStartMetrics appStartMetrics = AppStartMetrics.getInstance();
        ArrayList arrayList = new ArrayList();
        addTimeSpanToSerializedSpans(appStartMetrics.createProcessInitSpan(), arrayList);
        addTimeSpanToSerializedSpans(appStartMetrics.getApplicationOnCreateTimeSpan(), arrayList);
        Iterator<TimeSpan> it = appStartMetrics.getContentProviderOnCreateTimeSpans().iterator();
        while (it.hasNext()) {
            addTimeSpanToSerializedSpans(it.next(), arrayList);
        }
        for (ActivityLifecycleTimeSpan activityLifecycleTimeSpan : appStartMetrics.getActivityLifecycleTimeSpans()) {
            addTimeSpanToSerializedSpans(activityLifecycleTimeSpan.getOnCreate(), arrayList);
            addTimeSpanToSerializedSpans(activityLifecycleTimeSpan.getOnStart(), arrayList);
        }
        HashMap hashMap = new HashMap();
        hashMap.put(SentryTransaction.JsonKeys.SPANS, arrayList);
        hashMap.put("type", appStartMetrics.getAppStartType().toString().toLowerCase(Locale.ROOT));
        if (appStartMetrics.getAppStartTimeSpan().hasStarted()) {
            hashMap.put("app_start_timestamp_ms", Long.valueOf(appStartMetrics.getAppStartTimeSpan().getStartTimestampMs()));
        }
        return hashMap;
    }

    private static void addTimeSpanToSerializedSpans(TimeSpan timeSpan, List<Map<String, Object>> list) {
        if (timeSpan.hasNotStarted()) {
            ScopesAdapter.getInstance().getOptions().getLogger().log(SentryLevel.WARNING, "Can not convert not-started TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        if (timeSpan.hasNotStopped()) {
            ScopesAdapter.getInstance().getOptions().getLogger().log(SentryLevel.WARNING, "Can not convert not-stopped TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("description", timeSpan.getDescription());
        hashMap.put("start_timestamp_ms", Long.valueOf(timeSpan.getStartTimestampMs()));
        hashMap.put("end_timestamp_ms", Long.valueOf(timeSpan.getProjectedStopTimestampMs()));
        list.add(hashMap);
    }

    private static void deleteCurrentSessionFile(final SentryOptions sentryOptions, boolean z) {
        if (!z) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.InternalSentrySdk$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        InternalSentrySdk.deleteCurrentSessionFile(SentryOptions.this);
                    }
                });
                return;
            } catch (Throwable th) {
                sentryOptions.getLogger().log(SentryLevel.WARNING, "Submission of deletion of the current session file rejected.", th);
                return;
            }
        }
        deleteCurrentSessionFile(sentryOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void deleteCurrentSessionFile(SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryOptions.getLogger().log(SentryLevel.INFO, "Cache dir is not set, not deleting the current session.", new Object[0]);
        } else {
            if (EnvelopeCache.getCurrentSessionFile(cacheDirPath).delete()) {
                return;
            }
            sentryOptions.getLogger().log(SentryLevel.WARNING, "Failed to delete the current session file.", new Object[0]);
        }
    }

    private static Session updateSession(IScopes iScopes, final SentryOptions sentryOptions, final Session.State state, final boolean z) {
        final AtomicReference atomicReference = new AtomicReference();
        iScopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.core.InternalSentrySdk$$ExternalSyntheticLambda2
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.withSession(new Scope.IWithSession() { // from class: io.sentry.android.core.InternalSentrySdk$$ExternalSyntheticLambda5
                    @Override // io.sentry.Scope.IWithSession
                    public final void accept(Session session) {
                        InternalSentrySdk.lambda$updateSession$4(Session.State.this, r2, iScope, r4, r5, session);
                    }
                });
            }
        });
        return (Session) atomicReference.get();
    }

    static /* synthetic */ void lambda$updateSession$4(Session.State state, boolean z, IScope iScope, AtomicReference atomicReference, SentryOptions sentryOptions, Session session) {
        if (session != null) {
            if (session.update(state, null, z, null)) {
                if (session.getStatus() == Session.State.Crashed) {
                    session.end();
                    iScope.clearSession();
                }
                atomicReference.set(session.m1744clone());
                return;
            }
            return;
        }
        sentryOptions.getLogger().log(SentryLevel.INFO, "Session is null on updateSession", new Object[0]);
    }

    public static void setTrace(String str, String str2, Double d, Double d2) {
        TracingUtils.setTrace(Sentry.getCurrentScopes(), PropagationContext.fromExistingTrace(str, str2, d, d2));
    }
}
