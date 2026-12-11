package M;

import B.J;
import D.X;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import X2.K3;
import android.util.Size;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final class m extends X {

    /* renamed from: o, reason: collision with root package name */
    public final androidx.concurrent.futures.n f2425o;

    /* renamed from: p, reason: collision with root package name */
    public androidx.concurrent.futures.k f2426p;

    /* renamed from: q, reason: collision with root package name */
    public X f2427q;

    /* renamed from: r, reason: collision with root package name */
    public o f2428r;

    public m(Size size, int i5) {
        super(size, i5);
        this.f2425o = K3.a(new J(10, this));
    }

    @Override // D.X
    public final void a() {
        super.a();
        AbstractC0294o.c(new j(this, 2));
    }

    @Override // D.X
    public final ListenableFuture f() {
        return this.f2425o;
    }

    public final boolean g(X x6, Runnable runnable) {
        boolean z2;
        AbstractC0294o.a();
        x6.getClass();
        X x7 = this.f2427q;
        if (x7 == x6) {
            return false;
        }
        v0.e.g(x7 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
        Size size = this.f1022h;
        Size size2 = x6.f1022h;
        v0.e.b(size.equals(size2), "The provider's size(" + size + ") must match the parent(" + size2 + ")");
        int i5 = x6.f1023i;
        int i6 = this.f1023i;
        v0.e.b(i6 == i5, "The provider's format(" + i6 + ") must match the parent(" + i5 + ")");
        synchronized (this.f1015a) {
            z2 = this.f1017c;
        }
        v0.e.g(!z2, "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
        this.f2427q = x6;
        H.l.g(x6.c(), this.f2426p);
        x6.d();
        H.l.f(this.f1019e).addListener(new A.b(14, x6), AbstractC0329u.a());
        H.l.f(x6.f1021g).addListener(runnable, AbstractC0329u.d());
        return true;
    }
}
