package com.facebook.appevents;

import H1.C0144a;
import H1.C0147d;
import H1.F;
import H1.I;
import H1.K;
import H1.RunnableC0146c;
import H1.t;
import N1.A;
import N1.C0178t;
import N1.w;
import V.J;
import W2.u;
import X2.H;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.cloudbridge.AppEventsCAPIManager;
import com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AppEventQueue {
    private static final int FLUSH_PERIOD_IN_SECONDS = 15;
    private static final int NO_CONNECTIVITY_ERROR_CODE = -1;
    private static ScheduledFuture<?> scheduledFuture;
    public static final AppEventQueue INSTANCE = new AppEventQueue();
    private static final String TAG = AppEventQueue.class.getName();
    private static final int NUM_LOG_EVENTS_TO_TRY_TO_FLUSH_AFTER = 100;
    private static volatile AppEventCollection appEventCollection = new AppEventCollection();
    private static final ScheduledExecutorService singleThreadExecutor = Executors.newSingleThreadScheduledExecutor();
    private static final Runnable flushRunnable = new RunnableC0146c(10);

    private AppEventQueue() {
    }

    public static final void add(AccessTokenAppIdPair accessTokenAppId, AppEvent appEvent) {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            l.f(accessTokenAppId, "accessTokenAppId");
            l.f(appEvent, "appEvent");
            singleThreadExecutor.execute(new J(19, accessTokenAppId, appEvent));
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void add$lambda$3(AccessTokenAppIdPair accessTokenAppId, AppEvent appEvent) {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            l.f(accessTokenAppId, "$accessTokenAppId");
            l.f(appEvent, "$appEvent");
            appEventCollection.addEvent(accessTokenAppId, appEvent);
            if (AppEventsLogger.Companion.getFlushBehavior() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY && appEventCollection.getEventCount() > NUM_LOG_EVENTS_TO_TRY_TO_FLUSH_AFTER) {
                flushAndWait(FlushReason.EVENT_THRESHOLD);
            } else if (scheduledFuture == null) {
                scheduledFuture = singleThreadExecutor.schedule(flushRunnable, 15L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    public static final F buildRequestForSession(AccessTokenAppIdPair accessTokenAppId, SessionEventsState appEvents, boolean z2, FlushStatistics flushState) {
        if (!S1.a.b(AppEventQueue.class)) {
            try {
                l.f(accessTokenAppId, "accessTokenAppId");
                l.f(appEvents, "appEvents");
                l.f(flushState, "flushState");
                String applicationId = accessTokenAppId.getApplicationId();
                C0178t k6 = w.k(applicationId, false);
                String str = F.j;
                F q2 = u.q(null, String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId}, 1)), null, null);
                q2.f1845i = true;
                Bundle bundle = q2.f1840d;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                String accessTokenString = accessTokenAppId.getAccessTokenString();
                if (accessTokenString == null) {
                    Date date = C0144a.f1892d0;
                    C0144a b2 = H.b();
                    accessTokenString = b2 != null ? b2.f1899W : null;
                }
                if (accessTokenString != null) {
                    bundle.putString("access_token", accessTokenString);
                }
                String pushNotificationsRegistrationId = InternalAppEventsLogger.Companion.getPushNotificationsRegistrationId();
                if (pushNotificationsRegistrationId != null) {
                    bundle.putString("device_token", pushNotificationsRegistrationId);
                }
                String installReferrer = AppEventsLoggerImpl.Companion.getInstallReferrer();
                if (installReferrer != null) {
                    bundle.putString("install_referrer", installReferrer);
                }
                q2.f1840d = bundle;
                int populateRequest = appEvents.populateRequest(q2, H1.w.a(), k6 != null ? k6.f2711a : false, z2);
                if (populateRequest != 0) {
                    flushState.setNumEvents(flushState.getNumEvents() + populateRequest);
                    q2.j(new C0147d(accessTokenAppId, q2, appEvents, flushState, 2));
                    return q2;
                }
            } catch (Throwable th) {
                S1.a.a(AppEventQueue.class, th);
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildRequestForSession$lambda$4(AccessTokenAppIdPair accessTokenAppId, F postRequest, SessionEventsState appEvents, FlushStatistics flushState, I response) {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            l.f(accessTokenAppId, "$accessTokenAppId");
            l.f(postRequest, "$postRequest");
            l.f(appEvents, "$appEvents");
            l.f(flushState, "$flushState");
            l.f(response, "response");
            handleResponse(accessTokenAppId, postRequest, response, appEvents, flushState);
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    public static final List<F> buildRequests(AppEventCollection appEventCollection2, FlushStatistics flushResults) {
        if (S1.a.b(AppEventQueue.class)) {
            return null;
        }
        try {
            l.f(appEventCollection2, "appEventCollection");
            l.f(flushResults, "flushResults");
            boolean f6 = H1.w.f(H1.w.a());
            ArrayList arrayList = new ArrayList();
            for (AccessTokenAppIdPair accessTokenAppIdPair : appEventCollection2.keySet()) {
                SessionEventsState sessionEventsState = appEventCollection2.get(accessTokenAppIdPair);
                if (sessionEventsState == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                F buildRequestForSession = buildRequestForSession(accessTokenAppIdPair, sessionEventsState, f6, flushResults);
                if (buildRequestForSession != null) {
                    arrayList.add(buildRequestForSession);
                    if (AppEventsCAPIManager.INSTANCE.isEnabled$facebook_core_release()) {
                        AppEventsConversionsAPITransformerWebRequests.transformGraphRequestAndSendToCAPIGEndPoint(buildRequestForSession);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
            return null;
        }
    }

    public static final void flush(FlushReason reason) {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            l.f(reason, "reason");
            singleThreadExecutor.execute(new b(0, reason));
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flush$lambda$2(FlushReason reason) {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            l.f(reason, "$reason");
            flushAndWait(reason);
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    public static final void flushAndWait(FlushReason reason) {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            l.f(reason, "reason");
            appEventCollection.addPersistedEvents(AppEventDiskStore.readAndClearStore());
            try {
                FlushStatistics sendEventsToServer = sendEventsToServer(reason, appEventCollection);
                if (sendEventsToServer != null) {
                    Intent intent = new Intent(AppEventsLogger.ACTION_APP_EVENTS_FLUSHED);
                    intent.putExtra(AppEventsLogger.APP_EVENTS_EXTRA_NUM_EVENTS_FLUSHED, sendEventsToServer.getNumEvents());
                    intent.putExtra(AppEventsLogger.APP_EVENTS_EXTRA_FLUSH_RESULT, sendEventsToServer.getResult());
                    R0.b.a(H1.w.a()).c(intent);
                }
            } catch (Exception e6) {
                Log.w(TAG, "Caught unexpected exception while flushing app events: ", e6);
            }
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flushRunnable$lambda$0() {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            scheduledFuture = null;
            if (AppEventsLogger.Companion.getFlushBehavior() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) {
                flushAndWait(FlushReason.TIMER);
            }
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    public static final Set<AccessTokenAppIdPair> getKeySet() {
        if (S1.a.b(AppEventQueue.class)) {
            return null;
        }
        try {
            return appEventCollection.keySet();
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
            return null;
        }
    }

    public static final void handleResponse(AccessTokenAppIdPair accessTokenAppId, F request, I response, SessionEventsState appEvents, FlushStatistics flushState) {
        FlushResult flushResult;
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            l.f(accessTokenAppId, "accessTokenAppId");
            l.f(request, "request");
            l.f(response, "response");
            l.f(appEvents, "appEvents");
            l.f(flushState, "flushState");
            t tVar = response.f1856c;
            FlushResult flushResult2 = FlushResult.SUCCESS;
            if (tVar == null) {
                flushResult = flushResult2;
            } else if (tVar.f1977T == -1) {
                flushResult = FlushResult.NO_CONNECTIVITY;
            } else {
                String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{response.toString(), tVar.toString()}, 2));
                flushResult = FlushResult.SERVER_ERROR;
            }
            synchronized (H1.w.f1988b) {
            }
            appEvents.clearInFlightAndStats(tVar != null);
            FlushResult flushResult3 = FlushResult.NO_CONNECTIVITY;
            if (flushResult == flushResult3) {
                H1.w.c().execute(new J(20, accessTokenAppId, appEvents));
            }
            if (flushResult == flushResult2 || flushState.getResult() == flushResult3) {
                return;
            }
            flushState.setResult(flushResult);
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleResponse$lambda$5(AccessTokenAppIdPair accessTokenAppId, SessionEventsState appEvents) {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            l.f(accessTokenAppId, "$accessTokenAppId");
            l.f(appEvents, "$appEvents");
            AppEventStore.persistEvents(accessTokenAppId, appEvents);
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    public static final void persistToDisk() {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            singleThreadExecutor.execute(new RunnableC0146c(9));
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void persistToDisk$lambda$1() {
        if (S1.a.b(AppEventQueue.class)) {
            return;
        }
        try {
            AppEventStore.persistEvents(appEventCollection);
            appEventCollection = new AppEventCollection();
        } catch (Throwable th) {
            S1.a.a(AppEventQueue.class, th);
        }
    }

    public static final FlushStatistics sendEventsToServer(FlushReason reason, AppEventCollection appEventCollection2) {
        if (!S1.a.b(AppEventQueue.class)) {
            try {
                l.f(reason, "reason");
                l.f(appEventCollection2, "appEventCollection");
                FlushStatistics flushStatistics = new FlushStatistics();
                List<F> buildRequests = buildRequests(appEventCollection2, flushStatistics);
                if (!buildRequests.isEmpty()) {
                    L3.a aVar = A.f2570c;
                    K k6 = K.f1863U;
                    String TAG2 = TAG;
                    l.e(TAG2, "TAG");
                    L3.a.r(k6, TAG2, "Flushing %d events due to %s.", Integer.valueOf(flushStatistics.getNumEvents()), reason.toString());
                    Iterator<F> it = buildRequests.iterator();
                    while (it.hasNext()) {
                        it.next().c();
                    }
                    return flushStatistics;
                }
            } catch (Throwable th) {
                S1.a.a(AppEventQueue.class, th);
                return null;
            }
        }
        return null;
    }
}
