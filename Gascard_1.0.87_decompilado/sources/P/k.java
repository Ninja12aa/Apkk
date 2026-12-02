package P;

import B.C0036y;
import H.Y;
import O2.AbstractC0161a6;
import O2.M0;
import O2.O0;
import android.util.Size;
import d3.InterfaceFutureC0908a;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends Y {

    /* renamed from: o, reason: collision with root package name */
    public final a0.m f3365o;

    /* renamed from: p, reason: collision with root package name */
    public a0.i f3366p;

    /* renamed from: q, reason: collision with root package name */
    public Y f3367q;

    /* renamed from: r, reason: collision with root package name */
    public m f3368r;

    public k(Size size, int i6) {
        super(size, i6);
        this.f3365o = AbstractC0161a6.a(new C0036y(9, this));
    }

    @Override // H.Y
    public final void a() {
        super.a();
        M0.c(new f(this, 2));
    }

    @Override // H.Y
    public final InterfaceFutureC0908a f() {
        return this.f3365o;
    }

    public final boolean g(Y y2, Runnable runnable) {
        boolean z3;
        boolean z4;
        Size size = this.f1263h;
        M0.a();
        y2.getClass();
        int i6 = y2.f1264i;
        Size size2 = y2.f1263h;
        Y y6 = this.f3367q;
        boolean z6 = false;
        if (y6 == y2) {
            return false;
        }
        if (y6 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", z3);
        AbstractC1394c.a("The provider's size(" + size + ") must match the parent(" + size2 + ")", size.equals(size2));
        int i7 = this.f1264i;
        if (i7 == i6) {
            z6 = true;
        }
        AbstractC1394c.a("The provider's format(" + i7 + ") must match the parent(" + i6 + ")", z6);
        synchronized (this.f1256a) {
            z4 = this.f1258c;
        }
        AbstractC1394c.f("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z4);
        this.f3367q = y2;
        K.i.e(y2.c(), this.f3366p);
        y2.d();
        K.i.d(this.f1260e).a(new h(y2, 1), O0.a());
        K.i.d(y2.f1262g).a(runnable, O0.d());
        return true;
    }
}
