package androidx.appcompat.app;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class t {

    /* renamed from: d, reason: collision with root package name */
    private static t f801d;

    /* renamed from: a, reason: collision with root package name */
    public long f802a;

    /* renamed from: b, reason: collision with root package name */
    public long f803b;

    /* renamed from: c, reason: collision with root package name */
    public int f804c;

    t() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t b() {
        if (f801d == null) {
            f801d = new t();
        }
        return f801d;
    }

    public void a(long j6, double d6, double d7) {
        double d8 = (0.01720197f * (((float) (j6 - 946728000000L)) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(d8) * 0.03341960161924362d) + d8 + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double round = ((float) Math.round((r2 - 9.0E-4f) - r6)) + 9.0E-4f + ((-d7) / 360.0d) + (Math.sin(d8) * 0.0053d) + (Math.sin(2.0d * sin) * (-0.0069d));
        double asin = Math.asin(Math.sin(sin) * Math.sin(0.4092797040939331d));
        double d9 = 0.01745329238474369d * d6;
        double sin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d9) * Math.sin(asin))) / (Math.cos(d9) * Math.cos(asin));
        if (sin2 >= 1.0d) {
            this.f804c = 1;
            this.f802a = -1L;
            this.f803b = -1L;
        } else {
            if (sin2 <= -1.0d) {
                this.f804c = 0;
                this.f802a = -1L;
                this.f803b = -1L;
                return;
            }
            double acos = (float) (Math.acos(sin2) / 6.283185307179586d);
            this.f802a = Math.round((round + acos) * 8.64E7d) + 946728000000L;
            long round2 = Math.round((round - acos) * 8.64E7d) + 946728000000L;
            this.f803b = round2;
            if (round2 < j6 && this.f802a > j6) {
                this.f804c = 0;
            } else {
                this.f804c = 1;
            }
        }
    }
}
