package t1;

import a1.B;
import a1.D;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: t1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1267h implements InterfaceC1265f {

    /* renamed from: a, reason: collision with root package name */
    public final long f16169a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16170b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16171c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16172d;

    /* renamed from: e, reason: collision with root package name */
    public final long f16173e;

    /* renamed from: f, reason: collision with root package name */
    public final long f16174f;

    /* renamed from: g, reason: collision with root package name */
    public final long[] f16175g;

    public C1267h(long j9, int i9, long j10, int i10, long j11, long[] jArr) {
        this.f16169a = j9;
        this.f16170b = i9;
        this.f16171c = j10;
        this.f16172d = i10;
        this.f16173e = j11;
        this.f16175g = jArr;
        this.f16174f = j11 != -1 ? j9 + j11 : -1L;
    }

    @Override // t1.InterfaceC1265f
    public final long b(long j9) {
        long j10 = j9 - this.f16169a;
        if (!g() || j10 <= this.f16170b) {
            return 0L;
        }
        long[] jArr = this.f16175g;
        AbstractC1506a.j(jArr);
        double d4 = (j10 * 256.0d) / this.f16173e;
        int e9 = AbstractC1527v.e(jArr, (long) d4, true);
        long j11 = this.f16171c;
        long j12 = (e9 * j11) / 100;
        long j13 = jArr[e9];
        int i9 = e9 + 1;
        long j14 = (j11 * i9) / 100;
        return Math.round((j13 == (e9 == 99 ? 256L : jArr[i9]) ? 0.0d : (d4 - j13) / (r0 - j13)) * (j14 - j12)) + j12;
    }

    @Override // t1.InterfaceC1265f
    public final long c() {
        return this.f16174f;
    }

    @Override // t1.InterfaceC1265f
    public final long f() {
        return this.f16169a + this.f16170b;
    }

    @Override // a1.C
    public final boolean g() {
        return this.f16175g != null;
    }

    @Override // a1.C
    public final B h(long j9) {
        double d4;
        double d7;
        boolean g2 = g();
        int i9 = this.f16170b;
        long j10 = this.f16169a;
        if (!g2) {
            D d9 = new D(0L, j10 + i9);
            return new B(d9, d9);
        }
        long j11 = AbstractC1527v.j(j9, 0L, this.f16171c);
        double d10 = (j11 * 100.0d) / this.f16171c;
        double d11 = 0.0d;
        if (d10 <= 0.0d) {
            d4 = 256.0d;
        } else if (d10 >= 100.0d) {
            d4 = 256.0d;
            d11 = 256.0d;
        } else {
            int i10 = (int) d10;
            long[] jArr = this.f16175g;
            AbstractC1506a.j(jArr);
            double d12 = jArr[i10];
            if (i10 == 99) {
                d4 = 256.0d;
                d7 = 256.0d;
            } else {
                d4 = 256.0d;
                d7 = jArr[i10 + 1];
            }
            d11 = ((d7 - d12) * (d10 - i10)) + d12;
        }
        long j12 = this.f16173e;
        D d13 = new D(j11, j10 + AbstractC1527v.j(Math.round((d11 / d4) * j12), i9, j12 - 1));
        return new B(d13, d13);
    }

    @Override // t1.InterfaceC1265f
    public final int j() {
        return this.f16172d;
    }

    @Override // a1.C
    public final long k() {
        return this.f16171c;
    }
}
