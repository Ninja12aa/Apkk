package a1;

import android.os.SystemClock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final double f39a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double a(long j6) {
        return (b() - j6) * f39a;
    }

    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
