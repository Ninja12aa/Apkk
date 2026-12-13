package S0;

import java.util.ArrayList;
import v0.AbstractC1352O;
import v0.C1351N;
import y0.AbstractC1506a;

/* renamed from: S0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0258h extends u0 {

    /* renamed from: A, reason: collision with root package name */
    public final boolean f6059A;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayList f6060B;

    /* renamed from: C, reason: collision with root package name */
    public final C1351N f6061C;

    /* renamed from: D, reason: collision with root package name */
    public C0256f f6062D;

    /* renamed from: E, reason: collision with root package name */
    public C0257g f6063E;

    /* renamed from: F, reason: collision with root package name */
    public long f6064F;

    /* renamed from: G, reason: collision with root package name */
    public long f6065G;

    /* renamed from: y, reason: collision with root package name */
    public final long f6066y;

    /* renamed from: z, reason: collision with root package name */
    public final long f6067z;

    public C0258h(C0255e c0255e) {
        super(c0255e.f6040a);
        this.f6066y = c0255e.f6041b;
        this.f6067z = c0255e.f6042c;
        this.f6059A = c0255e.f6043d;
        this.f6060B = new ArrayList();
        this.f6061C = new C1351N();
    }

    @Override // S0.u0
    public final void D(AbstractC1352O abstractC1352O) {
        if (this.f6063E != null) {
            return;
        }
        F(abstractC1352O);
    }

    public final void F(AbstractC1352O abstractC1352O) {
        long j9;
        C1351N c1351n = this.f6061C;
        abstractC1352O.n(0, c1351n);
        long j10 = c1351n.f16802p;
        C0256f c0256f = this.f6062D;
        ArrayList arrayList = this.f6060B;
        long j11 = this.f6067z;
        if (c0256f == null || arrayList.isEmpty()) {
            j9 = this.f6066y;
            this.f6064F = j10 + j9;
            this.f6065G = j11 != Long.MIN_VALUE ? j10 + j11 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                C0254d c0254d = (C0254d) arrayList.get(i9);
                long j12 = this.f6064F;
                long j13 = this.f6065G;
                c0254d.f6033e = j12;
                c0254d.f6034f = j13;
            }
        } else {
            j9 = this.f6064F - j10;
            j11 = j11 == Long.MIN_VALUE ? Long.MIN_VALUE : this.f6065G - j10;
        }
        try {
            C0256f c0256f2 = new C0256f(abstractC1352O, j9, j11);
            this.f6062D = c0256f2;
            o(c0256f2);
        } catch (C0257g e9) {
            this.f6063E = e9;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((C0254d) arrayList.get(i10)).f6035t = this.f6063E;
            }
        }
    }

    @Override // S0.AbstractC0251a
    public final H b(J j9, W0.e eVar, long j10) {
        C0254d c0254d = new C0254d(this.f6181x.b(j9, eVar, j10), this.f6059A, this.f6064F, this.f6065G);
        this.f6060B.add(c0254d);
        return c0254d;
    }

    @Override // S0.AbstractC0262l, S0.AbstractC0251a
    public final void l() {
        C0257g c0257g = this.f6063E;
        if (c0257g != null) {
            throw c0257g;
        }
        super.l();
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
        ArrayList arrayList = this.f6060B;
        AbstractC1506a.i(arrayList.remove(h9));
        this.f6181x.q(((C0254d) h9).f6029a);
        if (arrayList.isEmpty()) {
            C0256f c0256f = this.f6062D;
            c0256f.getClass();
            F(c0256f.f6200b);
        }
    }

    @Override // S0.AbstractC0262l, S0.AbstractC0251a
    public final void t() {
        super.t();
        this.f6063E = null;
        this.f6062D = null;
    }
}
