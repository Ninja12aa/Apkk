package com.google.android.gms.internal.measurement;

import B.C0028p;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import n3.C1646C;

/* loaded from: classes.dex */
public abstract class I7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference f6891a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0833g0 f6892b;

    /* renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f6893c;

    /* renamed from: d, reason: collision with root package name */
    public static final F.h f6894d;

    static {
        n3.m.p(5, "androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl");
        f6891a = new AtomicReference(C1646C.f11334b0);
        f6892b = new C0833g0(17);
        f6893c = new WeakHashMap();
        f6894d = new F.h(7);
        new ArrayDeque();
        new ArrayDeque();
    }

    public static W7 a() {
        V7 c6 = c();
        W7 w7 = c6.f7165b;
        if (w7 != null && w7 != O7.f7060Y) {
            return w7;
        }
        C0028p c0028p = M7.f7039Y;
        UUID b2 = J7.f6989c.b();
        String a3 = C7.a(b2);
        n3.m mVar = (n3.m) f6891a.get();
        if (!mVar.isEmpty()) {
            mVar.forEach(new L7(0));
        }
        return new M7(b2, a3, M7.f7039Y, c6);
    }

    public static W7 b(V7 v7, W7 w7) {
        boolean equals;
        v7.getClass();
        W7 w72 = v7.f7165b;
        if (w72 != w7) {
            if (w72 == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    equals = Trace.isEnabled();
                } else {
                    S6.f7115a.getClass();
                    f6892b.getClass();
                    String str = "false";
                    try {
                        str = (String) T6.f7130a.invoke(null, "tiktok_systrace", "false");
                    } catch (Exception e6) {
                        Log.e("SystemProperties", "get error", e6);
                    }
                    equals = str.equals("true");
                }
                v7.f7164a = equals;
            }
            if (v7.f7164a) {
                if (w72 != null) {
                    if (w7 != null) {
                        if (((C7) w72).f6770S == w7 && !AbstractC0926p5.l(w72)) {
                            Trace.endSection();
                        } else if (w72 == ((C7) w7).f6770S && !AbstractC0926p5.l(w7)) {
                            AbstractC0926p5.n(w7);
                        }
                    }
                    AbstractC0926p5.j(w72);
                }
                if (w7 != null) {
                    AbstractC0926p5.h(w7);
                }
            }
            if (w72 != w7) {
                v7.f7165b = w7;
                return w72;
            }
        }
        return w7;
    }

    public static V7 c() {
        return (V7) f6894d.get();
    }
}
