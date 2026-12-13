package P0;

import O0.l;
import a1.AbstractC0350b;
import a1.C0351c;
import a1.I;
import a1.K;
import a1.s;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class b implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f5218a;

    /* renamed from: c, reason: collision with root package name */
    public I f5220c;

    /* renamed from: d, reason: collision with root package name */
    public int f5221d;

    /* renamed from: f, reason: collision with root package name */
    public long f5223f;

    /* renamed from: g, reason: collision with root package name */
    public long f5224g;

    /* renamed from: b, reason: collision with root package name */
    public final K f5219b = new K();

    /* renamed from: e, reason: collision with root package name */
    public long f5222e = -9223372036854775807L;

    public b(l lVar) {
        this.f5218a = lVar;
    }

    @Override // P0.i
    public final void a(long j9, long j10) {
        this.f5222e = j9;
        this.f5224g = j10;
    }

    @Override // P0.i
    public final void b(long j9) {
        AbstractC1506a.i(this.f5222e == -9223372036854775807L);
        this.f5222e = j9;
    }

    @Override // P0.i
    public final void c(C1521p c1521p, long j9, int i9, boolean z8) {
        int x8 = c1521p.x() & 3;
        int x9 = c1521p.x() & 255;
        long L8 = E2.e.L(this.f5224g, j9, this.f5222e, this.f5218a.f4884b);
        if (x8 != 0) {
            if (x8 == 1 || x8 == 2) {
                int i10 = this.f5221d;
                if (i10 > 0) {
                    I i11 = this.f5220c;
                    String str = AbstractC1527v.f17731a;
                    i11.b(this.f5223f, 1, i10, 0, null);
                    this.f5221d = 0;
                }
            } else if (x8 != 3) {
                throw new IllegalArgumentException(String.valueOf(x8));
            }
            int a2 = c1521p.a();
            I i12 = this.f5220c;
            i12.getClass();
            i12.d(c1521p, a2, 0);
            int i13 = this.f5221d + a2;
            this.f5221d = i13;
            this.f5223f = L8;
            if (z8 && x8 == 3) {
                I i14 = this.f5220c;
                String str2 = AbstractC1527v.f17731a;
                i14.b(L8, 1, i13, 0, null);
                this.f5221d = 0;
                return;
            }
            return;
        }
        int i15 = this.f5221d;
        if (i15 > 0) {
            I i16 = this.f5220c;
            String str3 = AbstractC1527v.f17731a;
            i16.b(this.f5223f, 1, i15, 0, null);
            this.f5221d = 0;
        }
        if (x9 == 1) {
            int a4 = c1521p.a();
            I i17 = this.f5220c;
            i17.getClass();
            i17.d(c1521p, a4, 0);
            I i18 = this.f5220c;
            String str4 = AbstractC1527v.f17731a;
            i18.b(L8, 1, a4, 0, null);
            return;
        }
        byte[] bArr = c1521p.f17717a;
        K k2 = this.f5219b;
        k2.getClass();
        k2.p(bArr, bArr.length);
        k2.u(2);
        long j10 = L8;
        for (int i19 = 0; i19 < x9; i19++) {
            C0351c p9 = AbstractC0350b.p(k2);
            I i20 = this.f5220c;
            i20.getClass();
            int i21 = p9.f8312d;
            i20.d(c1521p, i21, 0);
            I i22 = this.f5220c;
            String str5 = AbstractC1527v.f17731a;
            i22.b(j10, 1, p9.f8312d, 0, null);
            j10 = ((p9.f8313e / p9.f8310b) * 1000000) + j10;
            k2.u(i21);
        }
    }

    @Override // P0.i
    public final void d(s sVar, int i9) {
        I w9 = sVar.w(i9, 1);
        this.f5220c = w9;
        w9.c(this.f5218a.f4885c);
    }
}
