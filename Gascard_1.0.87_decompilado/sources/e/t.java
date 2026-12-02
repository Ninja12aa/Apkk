package e;

import B0.O;
import androidx.lifecycle.AbstractC0718p;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.InterfaceC0720s;
import androidx.lifecycle.InterfaceC0722u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t implements InterfaceC0720s, InterfaceC0911c {

    /* renamed from: H, reason: collision with root package name */
    public final AbstractC0718p f7247H;

    /* renamed from: L, reason: collision with root package name */
    public final O f7248L;

    /* renamed from: M, reason: collision with root package name */
    public u f7249M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ w f7250Q;

    public t(w wVar, AbstractC0718p abstractC0718p, O o6) {
        G5.i.f("lifecycle", abstractC0718p);
        G5.i.f("onBackPressedCallback", o6);
        this.f7250Q = wVar;
        this.f7247H = abstractC0718p;
        this.f7248L = o6;
        abstractC0718p.a(this);
    }

    @Override // e.InterfaceC0911c
    public final void cancel() {
        this.f7247H.b(this);
        this.f7248L.f427b.remove(this);
        u uVar = this.f7249M;
        if (uVar != null) {
            uVar.cancel();
        }
        this.f7249M = null;
    }

    @Override // androidx.lifecycle.InterfaceC0720s
    public final void o(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
        if (enumC0716n == EnumC0716n.ON_START) {
            O o6 = this.f7248L;
            G5.i.f("onBackPressedCallback", o6);
            w wVar = this.f7250Q;
            wVar.f7255b.addLast(o6);
            u uVar = new u(wVar, o6);
            o6.f427b.add(uVar);
            wVar.d();
            o6.f428c = new v(0, wVar, w.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 1);
            this.f7249M = uVar;
            return;
        }
        if (enumC0716n == EnumC0716n.ON_STOP) {
            u uVar2 = this.f7249M;
            if (uVar2 != null) {
                uVar2.cancel();
                return;
            }
            return;
        }
        if (enumC0716n == EnumC0716n.ON_DESTROY) {
            cancel();
        }
    }
}
