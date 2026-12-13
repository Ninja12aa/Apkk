package P0;

import O0.l;
import a1.I;
import a1.K;
import a1.s;
import java.math.RoundingMode;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f5209a;

    /* renamed from: b, reason: collision with root package name */
    public final K f5210b = new K();

    /* renamed from: c, reason: collision with root package name */
    public final int f5211c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5212d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5213e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5214f;

    /* renamed from: g, reason: collision with root package name */
    public long f5215g;

    /* renamed from: h, reason: collision with root package name */
    public I f5216h;

    /* renamed from: i, reason: collision with root package name */
    public long f5217i;

    public a(l lVar) {
        this.f5209a = lVar;
        this.f5211c = lVar.f4884b;
        String str = (String) lVar.f4886d.get("mode");
        str.getClass();
        if (s8.k.g(str, "AAC-hbr")) {
            this.f5212d = 13;
            this.f5213e = 3;
        } else {
            if (!s8.k.g(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.f5212d = 6;
            this.f5213e = 2;
        }
        this.f5214f = this.f5213e + this.f5212d;
    }

    @Override // P0.i
    public final void a(long j9, long j10) {
        this.f5215g = j9;
        this.f5217i = j10;
    }

    @Override // P0.i
    public final void b(long j9) {
        this.f5215g = j9;
    }

    @Override // P0.i
    public final void c(C1521p c1521p, long j9, int i9, boolean z8) {
        this.f5216h.getClass();
        short u6 = c1521p.u();
        int i10 = u6 / this.f5214f;
        long L8 = E2.e.L(this.f5217i, j9, this.f5215g, this.f5211c);
        K k2 = this.f5210b;
        k2.o(c1521p);
        int i11 = this.f5213e;
        int i12 = this.f5212d;
        if (i10 == 1) {
            int i13 = k2.i(i12);
            k2.t(i11);
            this.f5216h.d(c1521p, c1521p.a(), 0);
            if (z8) {
                this.f5216h.b(L8, 1, i13, 0, null);
                return;
            }
            return;
        }
        c1521p.K((u6 + 7) / 8);
        long j10 = L8;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = k2.i(i12);
            k2.t(i11);
            this.f5216h.d(c1521p, i15, 0);
            this.f5216h.b(j10, 1, i15, 0, null);
            j10 += AbstractC1527v.U(i10, 1000000L, this.f5211c, RoundingMode.DOWN);
        }
    }

    @Override // P0.i
    public final void d(s sVar, int i9) {
        I w9 = sVar.w(i9, 1);
        this.f5216h = w9;
        w9.c(this.f5209a.f4885c);
    }
}
