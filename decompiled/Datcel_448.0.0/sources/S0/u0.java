package S0;

import v0.AbstractC1352O;
import v0.C1381x;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class u0 extends AbstractC0262l {

    /* renamed from: x, reason: collision with root package name */
    public final AbstractC0251a f6181x;

    public u0(AbstractC0251a abstractC0251a) {
        this.f6181x = abstractC0251a;
    }

    @Override // S0.AbstractC0262l
    public final void A(Object obj, AbstractC0251a abstractC0251a, AbstractC1352O abstractC1352O) {
        D(abstractC1352O);
    }

    public abstract void D(AbstractC1352O abstractC1352O);

    public void E() {
        B(null, this.f6181x);
    }

    @Override // S0.AbstractC0251a
    public final AbstractC1352O h() {
        return this.f6181x.h();
    }

    @Override // S0.AbstractC0251a
    public final C1381x j() {
        return this.f6181x.j();
    }

    @Override // S0.AbstractC0251a
    public final boolean k() {
        return this.f6181x.k();
    }

    @Override // S0.AbstractC0251a
    public final void n(A0.B b9) {
        this.f6110w = b9;
        this.f6109v = AbstractC1527v.n(null);
        E();
    }

    @Override // S0.AbstractC0251a
    public void w(C1381x c1381x) {
        this.f6181x.w(c1381x);
    }

    @Override // S0.AbstractC0262l
    public final J x(Object obj, J j9) {
        return C(j9);
    }

    @Override // S0.AbstractC0262l
    public final long y(Object obj, long j9) {
        return j9;
    }

    @Override // S0.AbstractC0262l
    public final int z(int i9, Object obj) {
        return i9;
    }

    public J C(J j9) {
        return j9;
    }
}
