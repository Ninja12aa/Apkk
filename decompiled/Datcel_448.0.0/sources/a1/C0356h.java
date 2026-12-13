package a1;

import y0.AbstractC1527v;

/* renamed from: a1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0356h {

    /* renamed from: a, reason: collision with root package name */
    public final long f8340a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8341b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8342c;

    /* renamed from: d, reason: collision with root package name */
    public long f8343d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f8344e;

    /* renamed from: f, reason: collision with root package name */
    public long f8345f;

    /* renamed from: g, reason: collision with root package name */
    public long f8346g;

    /* renamed from: h, reason: collision with root package name */
    public long f8347h;

    public C0356h(long j9, long j10, long j11, long j12, long j13, long j14) {
        this.f8340a = j9;
        this.f8341b = j10;
        this.f8344e = j11;
        this.f8345f = j12;
        this.f8346g = j13;
        this.f8342c = j14;
        this.f8347h = a(j10, 0L, j11, j12, j13, j14);
    }

    public static long a(long j9, long j10, long j11, long j12, long j13, long j14) {
        if (j12 + 1 >= j13 || j10 + 1 >= j11) {
            return j12;
        }
        long j15 = (long) ((j9 - j10) * ((j13 - j12) / (j11 - j10)));
        return AbstractC1527v.j(((j15 + j12) - j14) - (j15 / 20), j12, j13 - 1);
    }
}
