package X5;

import F5.n;
import P5.C0586f;
import P5.C0587g;
import P5.InterfaceC0585e;
import P5.o0;
import U5.s;
import s5.C1686n;
import v5.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements InterfaceC0585e, o0 {

    /* renamed from: H, reason: collision with root package name */
    public final C0587g f5207H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ c f5208L;

    public b(c cVar, C0587g c0587g) {
        this.f5208L = cVar;
        this.f5207H = c0587g;
    }

    @Override // P5.o0
    public final void a(s sVar, int i6) {
        this.f5207H.a(sVar, i6);
    }

    @Override // P5.InterfaceC0585e
    public final U3.f f(Object obj, n nVar) {
        c cVar = this.f5208L;
        C0586f c0586f = new C0586f(cVar, this);
        U3.f f2 = this.f5207H.f((C1686n) obj, c0586f);
        if (f2 != null) {
            c.f5209g.set(cVar, null);
        }
        return f2;
    }

    @Override // v5.e
    public final j getContext() {
        return this.f5207H.f3795X;
    }

    @Override // P5.InterfaceC0585e
    public final void i(Object obj) {
        this.f5207H.i(obj);
    }

    @Override // v5.e
    public final void resumeWith(Object obj) {
        this.f5207H.resumeWith(obj);
    }
}
