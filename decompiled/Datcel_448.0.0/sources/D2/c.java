package D2;

import J2.B;
import J2.C0094v;
import J2.C0097y;
import J2.N;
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
import q2.E;
import q2.s;
import r2.AbstractC1194h;
import r2.C1196j;
import s2.C1233a;
import s2.C1235c;

/* loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1385a;

    public /* synthetic */ c(int i9) {
        this.f1385a = i9;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i9 = this.f1385a;
        kotlin.jvm.internal.k.f(activity, "activity");
        switch (i9) {
            case 0:
                i4.e eVar = B.f3472c;
                i4.e.l(E.f15452c, d.f1386a, "onActivityCreated");
                d.f1387b.execute(new B2.c(3));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i9 = this.f1385a;
        kotlin.jvm.internal.k.f(activity, "activity");
        switch (i9) {
            case 0:
                i4.e eVar = B.f3472c;
                i4.e.l(E.f15452c, d.f1386a, "onActivityDestroyed");
                u2.d dVar = u2.d.f16494a;
                if (!O2.a.b(u2.d.class)) {
                    try {
                        u2.g a2 = u2.g.f16508f.a();
                        if (!O2.a.b(a2)) {
                            try {
                                a2.f16514e.remove(Integer.valueOf(activity.hashCode()));
                            } catch (Throwable th) {
                                O2.a.a(th, a2);
                            }
                        }
                        break;
                    } catch (Throwable th2) {
                        O2.a.a(th2, u2.d.class);
                        return;
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i9 = 0;
        int i10 = this.f1385a;
        kotlin.jvm.internal.k.f(activity, "activity");
        switch (i10) {
            case 0:
                i4.e eVar = B.f3472c;
                E e9 = E.f15452c;
                String str = d.f1386a;
                i4.e.l(e9, str, "onActivityPaused");
                AtomicInteger atomicInteger = d.f1391f;
                if (atomicInteger.decrementAndGet() < 0) {
                    atomicInteger.set(0);
                    Log.w(str, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
                }
                d.a();
                long currentTimeMillis = System.currentTimeMillis();
                String l = N.l(activity);
                u2.d dVar = u2.d.f16494a;
                if (!O2.a.b(u2.d.class)) {
                    try {
                        if (u2.d.f16499f.get()) {
                            u2.g.f16508f.a().c(activity);
                            u2.k kVar = u2.d.f16497d;
                            if (kVar != null && !O2.a.b(kVar)) {
                                try {
                                    if (((Activity) kVar.f16524b.get()) != null) {
                                        try {
                                            Timer timer = kVar.f16525c;
                                            if (timer != null) {
                                                timer.cancel();
                                            }
                                            kVar.f16525c = null;
                                        } catch (Exception e10) {
                                            Log.e(u2.k.f16522e, "Error unscheduling indexing job", e10);
                                        }
                                    }
                                } catch (Throwable th) {
                                    O2.a.a(th, kVar);
                                }
                            }
                            SensorManager sensorManager = u2.d.f16496c;
                            if (sensorManager != null) {
                                sensorManager.unregisterListener(u2.d.f16495b);
                            }
                        }
                    } catch (Throwable th2) {
                        O2.a.a(th2, u2.d.class);
                    }
                }
                d.f1387b.execute(new b(currentTimeMillis, l, i9));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i9 = 2;
        int i10 = this.f1385a;
        kotlin.jvm.internal.k.f(activity, "activity");
        switch (i10) {
            case 0:
                i4.e eVar = B.f3472c;
                i4.e.l(E.f15452c, d.f1386a, "onActivityResumed");
                d.l = new WeakReference(activity);
                d.f1391f.incrementAndGet();
                d.a();
                long currentTimeMillis = System.currentTimeMillis();
                d.f1395j = currentTimeMillis;
                String l = N.l(activity);
                u2.d dVar = u2.d.f16494a;
                if (!O2.a.b(u2.d.class)) {
                    try {
                        if (u2.d.f16499f.get()) {
                            u2.g.f16508f.a().a(activity);
                            Context applicationContext = activity.getApplicationContext();
                            String b9 = s.b();
                            C0094v b10 = C0097y.b(b9);
                            u2.d dVar2 = u2.d.f16494a;
                            if (b10 == null || !b10.f3632g) {
                                O2.a.b(dVar2);
                            } else {
                                SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                                if (sensorManager != null) {
                                    u2.d.f16496c = sensorManager;
                                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                                    u2.k kVar = new u2.k(activity);
                                    u2.d.f16497d = kVar;
                                    u2.l lVar = u2.d.f16495b;
                                    D0.b bVar = new D0.b(16, b10, b9);
                                    if (!O2.a.b(lVar)) {
                                        try {
                                            lVar.f16527a = bVar;
                                        } catch (Throwable th) {
                                            O2.a.a(th, lVar);
                                        }
                                    }
                                    sensorManager.registerListener(lVar, defaultSensor, 2);
                                    if (b10.f3632g) {
                                        kVar.c();
                                    }
                                }
                            }
                            O2.a.b(dVar2);
                        }
                    } catch (Throwable th2) {
                        O2.a.a(th2, u2.d.class);
                    }
                }
                if (!O2.a.b(C1233a.class)) {
                    try {
                        if (C1233a.f15977b) {
                            CopyOnWriteArraySet copyOnWriteArraySet = C1235c.f15979d;
                            if (!new HashSet(C1235c.a()).isEmpty()) {
                                HashMap hashMap = s2.e.f15986e;
                                C1233a.b(activity);
                            }
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th3) {
                        O2.a.a(th3, C1233a.class);
                    }
                }
                H2.d.d(activity);
                String str = d.m;
                if (str != null && P7.h.E(str, "ProxyBillingActivity") && !l.equals("ProxyBillingActivity")) {
                    d.f1388c.execute(new B2.c(i9));
                }
                d.f1387b.execute(new a(currentTimeMillis, l, activity.getApplicationContext()));
                d.m = l;
                break;
            default:
                i a2 = i.f1403b.a();
                if (a2 != null) {
                    a2.b(activity);
                    break;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        int i9 = this.f1385a;
        kotlin.jvm.internal.k.f(activity, "activity");
        switch (i9) {
            case 0:
                kotlin.jvm.internal.k.f(outState, "outState");
                i4.e eVar = B.f3472c;
                i4.e.l(E.f15452c, d.f1386a, "onActivitySaveInstanceState");
                break;
            default:
                kotlin.jvm.internal.k.f(outState, "bundle");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i9 = this.f1385a;
        kotlin.jvm.internal.k.f(activity, "activity");
        switch (i9) {
            case 0:
                d.f1396k++;
                i4.e eVar = B.f3472c;
                i4.e.l(E.f15452c, d.f1386a, "onActivityStarted");
                break;
            default:
                i a2 = i.f1403b.a();
                if (a2 != null) {
                    a2.b(activity);
                    break;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i9 = this.f1385a;
        kotlin.jvm.internal.k.f(activity, "activity");
        switch (i9) {
            case 0:
                i4.e eVar = B.f3472c;
                i4.e.l(E.f15452c, d.f1386a, "onActivityStopped");
                String str = C1196j.f15690c;
                P6.c cVar = AbstractC1194h.f15686a;
                if (!O2.a.b(AbstractC1194h.class)) {
                    try {
                        AbstractC1194h.f15687b.execute(new B2.c(15));
                    } catch (Throwable th) {
                        O2.a.a(th, AbstractC1194h.class);
                    }
                }
                d.f1396k--;
                break;
        }
    }
}
