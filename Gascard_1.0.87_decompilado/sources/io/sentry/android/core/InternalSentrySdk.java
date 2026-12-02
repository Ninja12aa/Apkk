package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.sentry.C1174q;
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
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.SpanId;
import io.sentry.W0;
import io.sentry.X0;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.e1;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class InternalSentrySdk {

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public enum EnvelopeEventState {
        NONE,
        ERRORED,
        UNHANDLED
    }

    private static void addTimeSpanToSerializedSpans(TimeSpan timeSpan, List<Map<String, Object>> list) {
        if (timeSpan.f9356M == 0) {
            ScopesAdapter.getInstance().getOptions().getLogger().r(SentryLevel.WARNING, "Can not convert not-started TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        if (timeSpan.d()) {
            ScopesAdapter.getInstance().getOptions().getLogger().r(SentryLevel.WARNING, "Can not convert not-stopped TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("description", timeSpan.f9354H);
        hashMap.put("start_timestamp_ms", Long.valueOf(timeSpan.f9355L));
        hashMap.put("end_timestamp_ms", Long.valueOf(timeSpan.b()));
        list.add(hashMap);
    }

    public static SentryId captureEnvelope(byte[] bArr, boolean z3) {
        Session.State state;
        boolean z4;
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
            Iterator it = readEnvelope.f8666b.iterator();
            while (it.hasNext()) {
                arrayList.add((W0) it.next());
            }
            if (eventStateOf == EnvelopeEventState.UNHANDLED) {
                state = Session.State.Crashed;
            } else {
                state = null;
            }
            boolean z6 = false;
            if (eventStateOf != EnvelopeEventState.NONE) {
                z4 = true;
            } else {
                z4 = false;
            }
            Session updateSession = updateSession(scopesAdapter, options, state, z4);
            if (updateSession != null) {
                arrayList.add(W0.e(serializer, updateSession));
                if (!z3 || !scopesAdapter.getOptions().getThreadChecker().c()) {
                    z6 = true;
                }
                deleteCurrentSessionFile(options, z6);
                if (z3) {
                    scopesAdapter.startSession();
                }
            }
            return scopesAdapter.captureEnvelope(new SentryEnvelope(readEnvelope.f8665a, arrayList));
        } catch (Throwable th) {
            options.getLogger().E(SentryLevel.ERROR, "Failed to capture envelope", th);
            return null;
        }
    }

    public static SentryId captureEnvelopeNonTerminating(byte[] bArr) {
        boolean z3;
        ScopesAdapter scopesAdapter = ScopesAdapter.getInstance();
        SentryOptions options = scopesAdapter.getOptions();
        SentryEnvelope readEnvelope = readEnvelope(options, bArr);
        if (readEnvelope == null) {
            return null;
        }
        try {
            EnvelopeEventState eventStateOf = eventStateOf(readEnvelope, options.getSerializer());
            if (eventStateOf != EnvelopeEventState.NONE) {
                if (eventStateOf == EnvelopeEventState.UNHANDLED) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                updateSessionNonTerminating(z3);
            }
            return scopesAdapter.captureEnvelope(readEnvelope);
        } catch (Exception e5) {
            options.getLogger().E(SentryLevel.ERROR, "Failed to inspect envelope events", e5);
            return null;
        }
    }

    private static void deleteCurrentSessionFile(SentryOptions sentryOptions, boolean z3) {
        if (!z3) {
            try {
                sentryOptions.getExecutorService().submit(new io.sentry.J0(sentryOptions, 3));
                return;
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.WARNING, "Submission of deletion of the current session file rejected.", th);
                return;
            }
        }
        deleteCurrentSessionFile(sentryOptions);
    }

    private static EnvelopeEventState eventStateOf(SentryEnvelope sentryEnvelope, ISerializer iSerializer) {
        SentryEvent sentryEvent;
        boolean z3 = false;
        boolean z4 = false;
        for (W0 w02 : sentryEnvelope.f8666b) {
            X0 x02 = w02.f8789a;
            if (x02 != null && x02.f8796X == e1.Event) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(w02.g()), W0.f8788d));
                try {
                    sentryEvent = (SentryEvent) iSerializer.a(bufferedReader, SentryEvent.class);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                sentryEvent = null;
            }
            if (sentryEvent != null) {
                if (sentryEvent.isCrashed()) {
                    z3 = true;
                }
                if (sentryEvent.isCrashed() || sentryEvent.isErrored()) {
                    z4 = true;
                }
            }
        }
        if (z3) {
            return EnvelopeEventState.UNHANDLED;
        }
        if (z4) {
            return EnvelopeEventState.ERRORED;
        }
        return EnvelopeEventState.NONE;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [io.sentry.android.core.performance.TimeSpan, java.lang.Object] */
    public static Map<String, Object> getAppStartMeasurement() {
        io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        TimeSpan timeSpan = c6.f9373Q;
        long j = timeSpan.f9355L;
        long j6 = timeSpan.f9356M;
        long j7 = io.sentry.android.core.performance.g.f9368r0;
        obj.f9354H = "Process Initialization";
        obj.f9355L = j;
        obj.f9356M = j6;
        obj.f9357Q = j7;
        addTimeSpanToSerializedSpans(obj, arrayList);
        addTimeSpanToSerializedSpans(c6.f9375Y, arrayList);
        ArrayList arrayList2 = new ArrayList(c6.f9376Z.values());
        Collections.sort(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            addTimeSpanToSerializedSpans((TimeSpan) it.next(), arrayList);
        }
        ArrayList arrayList3 = new ArrayList(c6.f9377a0);
        Collections.sort(arrayList3);
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            io.sentry.android.core.performance.c cVar = (io.sentry.android.core.performance.c) it2.next();
            addTimeSpanToSerializedSpans(cVar.f9363H, arrayList);
            addTimeSpanToSerializedSpans(cVar.f9364L, arrayList);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("spans", arrayList);
        hashMap.put("type", c6.f9370H.toString().toLowerCase(Locale.ROOT));
        if (c6.f9373Q.e()) {
            hashMap.put("app_start_timestamp_ms", Long.valueOf(c6.f9373Q.f9355L));
        }
        return hashMap;
    }

    public static IScope getCurrentScope() {
        AtomicReference atomicReference = new AtomicReference();
        ScopesAdapter.getInstance().configureScope(ScopeType.COMBINED, new Z(1, atomicReference));
        return (IScope) atomicReference.get();
    }

    public static /* synthetic */ void lambda$getCurrentScope$0(AtomicReference atomicReference, IScope iScope) {
        atomicReference.set(iScope.m17clone());
    }

    public static void lambda$updateSession$4(Session.State state, boolean z3, IScope iScope, AtomicReference atomicReference, SentryOptions sentryOptions, Session session) {
        if (session != null) {
            if (session.c(state, null, z3, null)) {
                if (session.f8715Z == Session.State.Crashed) {
                    session.b(new Date());
                    iScope.clearSession();
                }
                atomicReference.set(session.clone());
                return;
            }
            return;
        }
        sentryOptions.getLogger().r(SentryLevel.INFO, "Session is null on updateSession", new Object[0]);
    }

    public static /* synthetic */ void lambda$updateSession$5(final Session.State state, final boolean z3, final AtomicReference atomicReference, final SentryOptions sentryOptions, final IScope iScope) {
        iScope.withSession(new Scope.IWithSession() { // from class: io.sentry.android.core.e0
            @Override // io.sentry.Scope.IWithSession
            public final void accept(Session session) {
                InternalSentrySdk.lambda$updateSession$4(Session.State.this, z3, iScope, atomicReference, sentryOptions, session);
            }
        });
    }

    public static void lambda$updateSessionNonTerminating$1(SentryOptions sentryOptions, boolean z3, Session session) {
        boolean z4 = false;
        if (session == null) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Session is null on updateSessionNonTerminating", new Object[0]);
            return;
        }
        Session.State state = session.f8715Z;
        Session.State state2 = Session.State.Ok;
        if (state != state2) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Session already terminated, not recording the error.", new Object[0]);
            return;
        }
        String str = null;
        if (z3) {
            AutoClosableReentrantLock autoClosableReentrantLock = session.f8723i0;
            autoClosableReentrantLock.a();
            try {
                if (session.f8715Z != state2) {
                    autoClosableReentrantLock.close();
                } else {
                    session.h0 = true;
                    session.f8711M.incrementAndGet();
                    session.f8714Y = null;
                    Date date = new Date();
                    session.f8710L = date;
                    long time = date.getTime();
                    if (time < 0) {
                        time = Math.abs(time);
                    }
                    session.f8716a0 = Long.valueOf(time);
                    autoClosableReentrantLock.close();
                    z4 = true;
                }
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            z4 = session.c(null, null, true, null);
        }
        if (z4 && (sentryOptions.getEnvelopeDiskCache() instanceof io.sentry.cache.c)) {
            io.sentry.cache.c cVar = (io.sentry.cache.c) sentryOptions.getEnvelopeDiskCache();
            AutoClosableReentrantLock autoClosableReentrantLock2 = cVar.f9820b0;
            autoClosableReentrantLock2.a();
            try {
                File file = (File) cVar.f9813M.f8262H;
                io.sentry.util.a.e(file);
                if (cVar.l(new File(file.getAbsolutePath(), "session.json"), session)) {
                    str = session.f8713X;
                }
                cVar.f9821c0 = str;
                autoClosableReentrantLock2.close();
            } catch (Throwable th3) {
                try {
                    autoClosableReentrantLock2.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    public static /* synthetic */ void lambda$updateSessionNonTerminating$2(SentryOptions sentryOptions, boolean z3, IScope iScope) {
        iScope.withSession(new C1107c0(sentryOptions, z3));
    }

    private static SentryEnvelope readEnvelope(SentryOptions sentryOptions, byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                SentryEnvelope a6 = sentryOptions.getEnvelopeReader().a(byteArrayInputStream);
                byteArrayInputStream.close();
                return a6;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | IllegalArgumentException e5) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to read envelope", e5);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map<String, Object> serializeScope(Context context, SentryAndroidOptions sentryAndroidOptions, IScope iScope) {
        Date date;
        HashMap hashMap = new HashMap();
        if (iScope != null) {
            try {
                ILogger logger = sentryAndroidOptions.getLogger();
                C1174q c1174q = new C1174q(hashMap);
                ArrayDeque arrayDeque = (ArrayDeque) c1174q.f10241H;
                V c6 = V.c(context, sentryAndroidOptions);
                iScope.getContexts().q(c6.a(true, true));
                iScope.getContexts().t(c6.f9021g);
                User user = iScope.getUser();
                if (user == null) {
                    user = new User();
                    iScope.setUser(user);
                }
                if (user.getId() == null) {
                    try {
                        user.setId(AbstractC1105b0.a(context));
                    } catch (RuntimeException e5) {
                        logger.E(SentryLevel.ERROR, "Could not retrieve installation ID", e5);
                    }
                }
                io.sentry.protocol.a e6 = iScope.getContexts().e();
                io.sentry.protocol.a aVar = e6;
                if (e6 == null) {
                    aVar = new Object();
                }
                aVar.f10053X = (String) P.f8963c.a(context);
                TimeSpan b6 = io.sentry.android.core.performance.g.c().b(sentryAndroidOptions);
                if (b6.e()) {
                    if (b6.c() == null) {
                        date = null;
                    } else {
                        date = new Date((long) (r6.f9958H / 1000000.0d));
                    }
                    aVar.f10050L = date;
                }
                Q q6 = new Q(sentryAndroidOptions.getLogger());
                PackageInfo e7 = P.e(context, sentryAndroidOptions.getLogger(), q6);
                if (e7 != null) {
                    P.j(e7, q6, c6, aVar);
                }
                iScope.getContexts().o(aVar);
                arrayDeque.add(SentryBaseEvent.JsonKeys.USER);
                c1174q.V(logger, iScope.getUser());
                arrayDeque.add(SentryBaseEvent.JsonKeys.CONTEXTS);
                c1174q.V(logger, iScope.getContexts());
                arrayDeque.add(SentryBaseEvent.JsonKeys.TAGS);
                c1174q.V(logger, iScope.getTags());
                arrayDeque.add("extras");
                c1174q.V(logger, iScope.getExtras());
                arrayDeque.add(SentryEvent.JsonKeys.FINGERPRINT);
                c1174q.V(logger, iScope.getFingerprint());
                arrayDeque.add("level");
                c1174q.V(logger, iScope.getLevel());
                arrayDeque.add(SentryBaseEvent.JsonKeys.BREADCRUMBS);
                c1174q.V(logger, iScope.getBreadcrumbs());
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Could not serialize scope.", th);
                return new HashMap();
            }
        }
        return hashMap;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, io.sentry.SpanId] */
    public static void setTrace(String str, String str2, Double d6, Double d7) {
        Sentry.getCurrentScopes().configureScope(new Z(14, new PropagationContext(new SentryId(str), new Object(), new SpanId(str2), io.sentry.util.r.a(null, null, d6, d7), null)));
    }

    private static Session updateSession(IScopes iScopes, final SentryOptions sentryOptions, final Session.State state, final boolean z3) {
        final AtomicReference atomicReference = new AtomicReference();
        iScopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.core.d0
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                InternalSentrySdk.lambda$updateSession$5(Session.State.this, z3, atomicReference, sentryOptions, iScope);
            }
        });
        return (Session) atomicReference.get();
    }

    public static void updateSessionForDroppedEventNonTerminating(boolean z3) {
        updateSessionNonTerminating(z3);
    }

    private static void updateSessionNonTerminating(boolean z3) {
        ScopesAdapter scopesAdapter = ScopesAdapter.getInstance();
        scopesAdapter.configureScope(new C1107c0(scopesAdapter.getOptions(), z3));
    }

    public static void deleteCurrentSessionFile(SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Cache dir is not set, not deleting the current session.", new Object[0]);
            return;
        }
        int i6 = io.sentry.cache.c.f9816d0;
        if (new File(cacheDirPath, "session.json").delete()) {
            return;
        }
        sentryOptions.getLogger().r(SentryLevel.WARNING, "Failed to delete the current session file.", new Object[0]);
    }
}
