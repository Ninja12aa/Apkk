package F0;

import S0.j0;
import v0.C1372o;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class p implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1372o f2201a;

    /* renamed from: c, reason: collision with root package name */
    public long[] f2203c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2204d;

    /* renamed from: e, reason: collision with root package name */
    public G0.g f2205e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2206f;

    /* renamed from: t, reason: collision with root package name */
    public int f2207t;

    /* renamed from: b, reason: collision with root package name */
    public final b5.m f2202b = new b5.m(28);

    /* renamed from: u, reason: collision with root package name */
    public long f2208u = -9223372036854775807L;

    public p(G0.g gVar, C1372o c1372o, boolean z8) {
        this.f2201a = c1372o;
        this.f2205e = gVar;
        this.f2203c = gVar.f2332b;
        b(gVar, z8);
    }

    public final void b(G0.g gVar, boolean z8) {
        int i9 = this.f2207t;
        long j9 = -9223372036854775807L;
        long j10 = i9 == 0 ? -9223372036854775807L : this.f2203c[i9 - 1];
        this.f2204d = z8;
        this.f2205e = gVar;
        long[] jArr = gVar.f2332b;
        this.f2203c = jArr;
        long j11 = this.f2208u;
        if (j11 == -9223372036854775807L) {
            if (j10 != -9223372036854775807L) {
                this.f2207t = AbstractC1527v.a(jArr, j10, false);
            }
        } else {
            int a2 = AbstractC1527v.a(jArr, j11, true);
            this.f2207t = a2;
            if (this.f2204d && a2 == this.f2203c.length) {
                j9 = j11;
            }
            this.f2208u = j9;
        }
    }

    @Override // S0.j0
    public final boolean f() {
        return true;
    }

    @Override // S0.j0
    public final int g(A0.l lVar, B0.g gVar, int i9) {
        int i10 = this.f2207t;
        boolean z8 = i10 == this.f2203c.length;
        if (z8 && !this.f2204d) {
            gVar.f240b = 4;
            return -4;
        }
        if ((i9 & 2) != 0 || !this.f2206f) {
            lVar.f51c = this.f2201a;
            this.f2206f = true;
            return -5;
        }
        if (z8) {
            return -3;
        }
        if ((i9 & 1) == 0) {
            this.f2207t = i10 + 1;
        }
        if ((i9 & 4) == 0) {
            byte[] M8 = this.f2202b.M(this.f2205e.f2331a[i10]);
            gVar.C(M8.length);
            gVar.f253e.put(M8);
        }
        gVar.f255t = this.f2203c[i10];
        gVar.f240b = 1;
        return -4;
    }

    @Override // S0.j0
    public final int h(long j9) {
        int max = Math.max(this.f2207t, AbstractC1527v.a(this.f2203c, j9, true));
        int i9 = max - this.f2207t;
        this.f2207t = max;
        return i9;
    }

    @Override // S0.j0
    public final void a() {
    }
}
