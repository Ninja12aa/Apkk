package com.google.android.gms.internal.measurement;

import android.os.Build;
import android.os.Trace;
import com.google.common.collect.AbstractC2397v;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f17330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1850rd f17331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f17332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Af f17333d;

    static {
        AbstractC2397v.s("androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl", "com.google.apps.tiktok.tracing.contrib.mdd.MddTraceFlush", new String[0]);
        f17330a = new AtomicReference(com.google.common.collect.X.f20821j);
        f17331b = new C1850rd("tiktok_systrace");
        f17332c = new WeakHashMap();
        f17333d = new Af();
        new ArrayDeque();
        new ArrayDeque();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    public static Vf a(Uf uf, Vf vf) {
        uf.getClass();
        Vf vf2 = uf.f17749b;
        if (vf2 != vf) {
            if (vf2 == null) {
                uf.f17748a = Build.VERSION.SDK_INT >= 29 ? Trace.isEnabled() : C1918vd.f18434a.a(f17331b);
            }
            if (uf.f17748a) {
                if (vf2 != null) {
                    if (vf != null) {
                        if (vf2.zzb() == vf && vf2.zza() == Thread.currentThread()) {
                            Trace.endSection();
                        } else if (vf2 == vf.zzb() && vf.zza() == Thread.currentThread()) {
                            B8.h.H(vf);
                        }
                    }
                    B8.h.G(vf2);
                    if (vf != null) {
                        B8.h.F(vf);
                    }
                } else if (vf != null) {
                    B8.h.F(vf);
                }
            }
            if (vf2 != vf) {
                uf.f17749b = vf;
                return vf2;
            }
        }
        return vf;
    }

    public static Uf b() {
        return (Uf) f17333d.get();
    }
}
