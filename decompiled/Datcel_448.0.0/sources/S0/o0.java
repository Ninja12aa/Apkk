package S0;

import v0.C1372o;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class o0 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f6123a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6124b;

    /* renamed from: c, reason: collision with root package name */
    public long f6125c;

    public o0(long j9) {
        C1372o c1372o = p0.f6133w;
        this.f6123a = AbstractC1527v.r(2) * 2 * ((j9 * 44100) / 1000000);
        b(0L);
    }

    public final void b(long j9) {
        C1372o c1372o = p0.f6133w;
        this.f6125c = AbstractC1527v.j(AbstractC1527v.r(2) * 2 * ((j9 * 44100) / 1000000), 0L, this.f6123a);
    }

    @Override // S0.j0
    public final boolean f() {
        return true;
    }

    @Override // S0.j0
    public final int g(A0.l lVar, B0.g gVar, int i9) {
        if (!this.f6124b || (i9 & 2) != 0) {
            lVar.f51c = p0.f6133w;
            this.f6124b = true;
            return -5;
        }
        long j9 = this.f6125c;
        long j10 = this.f6123a - j9;
        if (j10 == 0) {
            gVar.i(4);
            return -4;
        }
        C1372o c1372o = p0.f6133w;
        gVar.f255t = ((j9 / 4) * 1000000) / 44100;
        gVar.i(1);
        byte[] bArr = p0.f6135y;
        int min = (int) Math.min(bArr.length, j10);
        if ((4 & i9) == 0) {
            gVar.C(min);
            gVar.f253e.put(bArr, 0, min);
        }
        if ((i9 & 1) == 0) {
            this.f6125c += min;
        }
        return -4;
    }

    @Override // S0.j0
    public final int h(long j9) {
        long j10 = this.f6125c;
        b(j9);
        return (int) ((this.f6125c - j10) / p0.f6135y.length);
    }

    @Override // S0.j0
    public final void a() {
    }
}
