package a1;

import android.os.SystemClock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
