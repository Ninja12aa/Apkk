package G1;

import M1.A;
import M1.D;
import M1.H;
import M1.T;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import n4.C1488c;
import o4.C1501b;
import t1.F;
import t1.s;
import u.m0;
import u1.AbstractC1773h;
import u1.C1776k;
import v1.C1828a;
import v1.C1830c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1053H;

    public /* synthetic */ c(int i6) {
        this.f1053H = i6;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i6 = this.f1053H;
        G5.i.f("activity", activity);
        switch (i6) {
            case 0:
                C1501b c1501b = H.f1999d;
                C1501b.s(F.APP_EVENTS, d.f1054a, "onActivityCreated");
                d.f1055b.execute(new E1.c(3));
                return;
            default:
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i6 = this.f1053H;
        G5.i.f("activity", activity);
        switch (i6) {
            case 0:
                C1501b c1501b = H.f1999d;
                C1501b.s(F.APP_EVENTS, d.f1054a, "onActivityDestroyed");
                x1.d dVar = x1.d.f14010a;
                if (!R1.a.b(x1.d.class)) {
                    try {
                        x1.g a6 = x1.g.f14024f.a();
                        if (!R1.a.b(a6)) {
                            try {
                                a6.f14030e.remove(Integer.valueOf(activity.hashCode()));
                            } catch (Throwable th) {
                                R1.a.a(th, a6);
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, x1.d.class);
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i6 = this.f1053H;
        G5.i.f("activity", activity);
        switch (i6) {
            case 0:
                C1501b c1501b = H.f1999d;
                F f2 = F.APP_EVENTS;
                String str = d.f1054a;
                C1501b.s(f2, str, "onActivityPaused");
                AtomicInteger atomicInteger = d.f1059f;
                int i7 = 0;
                if (atomicInteger.decrementAndGet() < 0) {
                    atomicInteger.set(0);
                    Log.w(str, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
                }
                d.a();
                long currentTimeMillis = System.currentTimeMillis();
                String l4 = T.l(activity);
                x1.d dVar = x1.d.f14010a;
                if (!R1.a.b(x1.d.class)) {
                    try {
                        if (x1.d.f14015f.get()) {
                            x1.g.f14024f.a().c(activity);
                            x1.j jVar = x1.d.f14013d;
                            if (jVar != null && !R1.a.b(jVar)) {
                                try {
                                    if (((Activity) jVar.f14038b.get()) != null) {
                                        try {
                                            Timer timer = jVar.f14039c;
                                            if (timer != null) {
                                                timer.cancel();
                                            }
                                            jVar.f14039c = null;
                                        } catch (Exception e5) {
                                            Log.e(x1.j.f14036e, "Error unscheduling indexing job", e5);
                                        }
                                    }
                                } catch (Throwable th) {
                                    R1.a.a(th, jVar);
                                }
                            }
                            SensorManager sensorManager = x1.d.f14012c;
                            if (sensorManager != null) {
                                sensorManager.unregisterListener(x1.d.f14011b);
                            }
                        }
                    } catch (Throwable th2) {
                        R1.a.a(th2, x1.d.class);
                    }
                }
                d.f1055b.execute(new b(currentTimeMillis, l4, i7));
                return;
            default:
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i6 = this.f1053H;
        G5.i.f("activity", activity);
        switch (i6) {
            case 0:
                C1501b c1501b = H.f1999d;
                C1501b.s(F.APP_EVENTS, d.f1054a, "onActivityResumed");
                d.f1064l = new WeakReference(activity);
                d.f1059f.incrementAndGet();
                d.a();
                long currentTimeMillis = System.currentTimeMillis();
                d.j = currentTimeMillis;
                String l4 = T.l(activity);
                x1.k kVar = x1.d.f14011b;
                x1.d dVar = x1.d.f14010a;
                int i7 = 2;
                if (!R1.a.b(x1.d.class)) {
                    try {
                        if (x1.d.f14015f.get()) {
                            x1.g.f14024f.a().a(activity);
                            Context applicationContext = activity.getApplicationContext();
                            String b6 = s.b();
                            A b7 = D.b(b6);
                            if (b7 != null && b7.f1971g) {
                                SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                                if (sensorManager != null) {
                                    x1.d.f14012c = sensorManager;
                                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                                    x1.j jVar = new x1.j(activity);
                                    x1.d.f14013d = jVar;
                                    m0 m0Var = new m0(b7, b6);
                                    if (!R1.a.b(kVar)) {
                                        try {
                                            kVar.f14041a = m0Var;
                                        } catch (Throwable th) {
                                            R1.a.a(th, kVar);
                                        }
                                    }
                                    sensorManager.registerListener(kVar, defaultSensor, 2);
                                    if (b7.f1971g) {
                                        jVar.c();
                                    }
                                }
                            } else {
                                R1.a.b(dVar);
                            }
                            R1.a.b(dVar);
                        }
                    } catch (Throwable th2) {
                        R1.a.a(th2, x1.d.class);
                    }
                }
                if (!R1.a.b(C1828a.class)) {
                    try {
                        if (C1828a.f13693b) {
                            CopyOnWriteArraySet copyOnWriteArraySet = C1830c.f13695d;
                            if (!new HashSet(C1830c.a()).isEmpty()) {
                                HashMap hashMap = v1.d.f13699X;
                                C1828a.b(activity);
                            }
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th3) {
                        R1.a.a(th3, C1828a.class);
                    }
                }
                K1.d.d(activity);
                String str = d.f1065m;
                if (str != null && O5.h.h(str, "ProxyBillingActivity", false) && !l4.equals("ProxyBillingActivity")) {
                    d.f1056c.execute(new E1.c(i7));
                }
                d.f1055b.execute(new a(currentTimeMillis, l4, activity.getApplicationContext()));
                d.f1065m = l4;
                return;
            default:
                i a6 = i.f1068b.a();
                if (a6 != null) {
                    a6.b(activity);
                    return;
                }
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i6 = this.f1053H;
        G5.i.f("activity", activity);
        switch (i6) {
            case 0:
                G5.i.f("outState", bundle);
                C1501b c1501b = H.f1999d;
                C1501b.s(F.APP_EVENTS, d.f1054a, "onActivitySaveInstanceState");
                return;
            default:
                G5.i.f("bundle", bundle);
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i6 = this.f1053H;
        G5.i.f("activity", activity);
        switch (i6) {
            case 0:
                d.f1063k++;
                C1501b c1501b = H.f1999d;
                C1501b.s(F.APP_EVENTS, d.f1054a, "onActivityStarted");
                return;
            default:
                i a6 = i.f1068b.a();
                if (a6 != null) {
                    a6.b(activity);
                    return;
                }
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i6 = this.f1053H;
        G5.i.f("activity", activity);
        switch (i6) {
            case 0:
                C1501b c1501b = H.f1999d;
                C1501b.s(F.APP_EVENTS, d.f1054a, "onActivityStopped");
                String str = C1776k.f13454c;
                C1488c c1488c = AbstractC1773h.f13450a;
                if (!R1.a.b(AbstractC1773h.class)) {
                    try {
                        AbstractC1773h.f13451b.execute(new E1.c(16));
                    } catch (Throwable th) {
                        R1.a.a(th, AbstractC1773h.class);
                    }
                }
                d.f1063k--;
                return;
            default:
                return;
        }
    }
}
