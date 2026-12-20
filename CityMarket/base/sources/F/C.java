package F;

import android.os.SystemClock;

/* JADX INFO: compiled from: SharedCameraGraphModules_Companion_ProvideSystemClockOffsetsFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C implements dagger.internal.d {
    public static G.v a() {
        y.f1936a.getClass();
        G.v.f2386b.getClass();
        long j10 = Long.MAX_VALUE;
        long j11 = 0;
        long j12 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < 3; i10++) {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            long j13 = jElapsedRealtimeNanos2 - jElapsedRealtimeNanos;
            if (j13 < j12) {
                j11 = ((jElapsedRealtimeNanos + jElapsedRealtimeNanos2) / 2000000) - jCurrentTimeMillis;
                j12 = j13;
            }
        }
        long j14 = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            long jNanoTime = System.nanoTime();
            long jElapsedRealtimeNanos3 = SystemClock.elapsedRealtimeNanos();
            long jNanoTime2 = System.nanoTime();
            long j15 = jNanoTime2 - jNanoTime;
            if (j15 < j10) {
                j14 = jElapsedRealtimeNanos3 - ((jNanoTime + jNanoTime2) / ((long) 2));
                j10 = j15;
            }
        }
        return new G.v(j11, j14, null);
    }

    @Override // Yc.a
    public final Object get() {
        return a();
    }
}
