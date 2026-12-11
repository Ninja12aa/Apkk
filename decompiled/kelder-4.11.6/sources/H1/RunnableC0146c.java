package H1;

import android.app.ActivityManager;
import android.util.Log;
import com.facebook.appevents.AnalyticsUserIDStore;
import com.facebook.appevents.AppEventQueue;
import com.facebook.appevents.AppEventsLoggerImpl;
import com.facebook.appevents.FlushReason;
import com.facebook.appevents.UserDataStore;
import com.facebook.appevents.aam.MetadataIndexer;
import com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker$initializeIfNotInitialized$2;
import com.facebook.appevents.iap.InAppPurchaseManager;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.appevents.suggestedevents.SuggestedEventsManager;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import io.flutter.Build;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: H1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0146c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1907S;

    public /* synthetic */ RunnableC0146c(int i5) {
        this.f1907S = i5;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1907S) {
            case 0:
                AppEventQueue.flushAndWait(FlushReason.EAGER_FLUSHING_EVENT);
                return;
            case 1:
                MetadataIndexer.enable$lambda$0();
                return;
            case 2:
                ModelManager.enableMTML$lambda$1();
                return;
            case 3:
                ModelManager.enableMTML$lambda$2();
                return;
            case 4:
                ModelManager.enable$lambda$0();
                return;
            case 5:
                SuggestedEventsManager.enable$lambda$0();
                return;
            case 6:
                AtomicBoolean atomicBoolean = N1.D.f2579c;
                if (S1.a.b(N1.D.class)) {
                    return;
                }
                try {
                    try {
                        Iterator it = N1.D.f2578b.iterator();
                        while (it.hasNext()) {
                            ((N1.B) it.next()).a(true);
                        }
                        atomicBoolean.set(false);
                        return;
                    } catch (Throwable th) {
                        atomicBoolean.set(false);
                        throw th;
                    }
                } catch (Throwable th2) {
                    S1.a.a(N1.D.class, th2);
                    return;
                }
            case 7:
                if (S1.a.b(Q1.a.class)) {
                    return;
                }
                try {
                    Object systemService = w.a().getSystemService("activity");
                    kotlin.jvm.internal.l.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    Q1.a.a((ActivityManager) systemService);
                    return;
                } catch (Exception unused) {
                    return;
                } catch (Throwable th3) {
                    S1.a.a(Q1.a.class, th3);
                    return;
                }
            case 8:
                AnalyticsUserIDStore.initStore$lambda$0();
                return;
            case 9:
                AppEventQueue.persistToDisk$lambda$1();
                return;
            case 10:
                AppEventQueue.flushRunnable$lambda$0();
                return;
            case 11:
                AppEventsLoggerImpl.Companion.initializeTimersIfNeeded$lambda$6();
                return;
            case 12:
                UserDataStore.clear$lambda$2();
                return;
            case 13:
                InAppPurchaseActivityLifecycleTracker$initializeIfNotInitialized$2.onActivityStopped$lambda$1();
                return;
            case 14:
                InAppPurchaseActivityLifecycleTracker$initializeIfNotInitialized$2.onActivityResumed$lambda$0();
                return;
            case 15:
                InAppPurchaseManager.startTracking();
                return;
            case 16:
                ActivityLifecycleTracker.onActivityCreated$lambda$1();
                return;
            case 17:
                CrashlyticsWorker.lambda$await$6();
                return;
            case IWLAN_VALUE:
                FlutterFirebaseCrashlyticsPlugin.lambda$crash$1();
                return;
            case LTE_CA_VALUE:
                m4.g.a(null);
                return;
            case 20:
                o4.b.b();
                return;
            case Build.API_LEVELS.API_21 /* 21 */:
                m4.h.a();
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                m4.l.b();
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                Iterator it2 = m4.l.f10984b.f10982S.iterator();
                while (it2.hasNext()) {
                    m4.l.f10983a.d("persistToFile %s", ((m4.j) it2.next()).f10980S);
                }
                m4.l.d(m4.l.f10984b);
                m4.l.f10984b = new m4.k();
                return;
            case 24:
                int i5 = AlarmManagerSchedulerBroadcastReceiver.f6700a;
                return;
            case 25:
                return;
            default:
                Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                return;
        }
    }
}
