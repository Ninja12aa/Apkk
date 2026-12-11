package K0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f2196a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2197b;

    public e(long j, long j6) {
        if (j6 == 0) {
            this.f2196a = 0L;
            this.f2197b = 1L;
        } else {
            this.f2196a = j;
            this.f2197b = j6;
        }
    }

    public static e a(double d4) {
        long j;
        long j6;
        long j7 = 1;
        if (d4 >= 9.223372036854776E18d || d4 <= -9.223372036854776E18d) {
            return new e(d4 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
        }
        double abs = Math.abs(d4);
        long j8 = 0;
        long j9 = 1;
        double d6 = abs;
        long j10 = 0;
        while (true) {
            double d7 = d6 % 1.0d;
            long j11 = (long) (d6 - d7);
            j = j10 + (j11 * j7);
            j6 = (j11 * j8) + j9;
            d6 = 1.0d / d7;
            long j12 = j7;
            if (Math.abs(abs - (j / j6)) <= 1.0E-8d * abs) {
                break;
            }
            j9 = j8;
            j7 = j;
            j10 = j12;
            j8 = j6;
        }
        if (d4 < 0.0d) {
            j = -j;
        }
        return new e(j, j6);
    }

    public final String toString() {
        return this.f2196a + "/" + this.f2197b;
    }
}
