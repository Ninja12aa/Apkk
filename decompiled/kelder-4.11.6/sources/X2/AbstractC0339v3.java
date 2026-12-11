package X2;

import java.util.concurrent.TimeUnit;

/* renamed from: X2.v3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0339v3 {
    public static long a(int i5, long j) {
        long j6 = i5;
        v0.e.b(j6 > 0, "sampleRate must be greater than 0.");
        return (TimeUnit.SECONDS.toNanos(1L) * j) / j6;
    }

    public static long b(int i5, long j) {
        long j6 = i5;
        v0.e.b(j6 > 0, "bytesPerFrame must be greater than 0.");
        return j / j6;
    }
}
