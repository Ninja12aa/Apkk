package k;

/* renamed from: k.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0886F {

    /* renamed from: d, reason: collision with root package name */
    public static C0886F f13480d;

    /* renamed from: a, reason: collision with root package name */
    public long f13481a;

    /* renamed from: b, reason: collision with root package name */
    public long f13482b;

    /* renamed from: c, reason: collision with root package name */
    public int f13483c;

    public final void a(long j9, double d4, double d7) {
        double d9 = (0.01720197f * ((j9 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(d9) * 0.03341960161924362d) + d9 + 1.796593063d + 3.141592653589793d;
        double sin2 = (Math.sin(2.0d * sin) * (-0.0069d)) + (Math.sin(d9) * 0.0053d) + Math.round((r2 - 9.0E-4f) - r6) + 9.0E-4f + ((-d7) / 360.0d);
        double asin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(sin));
        double d10 = 0.01745329238474369d * d4;
        double sin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(asin) * Math.sin(d10))) / (Math.cos(asin) * Math.cos(d10));
        if (sin3 >= 1.0d) {
            this.f13483c = 1;
            this.f13481a = -1L;
            this.f13482b = -1L;
        } else {
            if (sin3 <= -1.0d) {
                this.f13483c = 0;
                this.f13481a = -1L;
                this.f13482b = -1L;
                return;
            }
            double acos = (float) (Math.acos(sin3) / 6.283185307179586d);
            this.f13481a = Math.round((sin2 + acos) * 8.64E7d) + 946728000000L;
            long round = Math.round((sin2 - acos) * 8.64E7d) + 946728000000L;
            this.f13482b = round;
            if (round >= j9 || this.f13481a <= j9) {
                this.f13483c = 1;
            } else {
                this.f13483c = 0;
            }
        }
    }
}
