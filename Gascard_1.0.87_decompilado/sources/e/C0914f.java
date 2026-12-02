package e;

import B0.H;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.InterfaceC0720s;
import androidx.lifecycle.InterfaceC0722u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0914f implements InterfaceC0720s {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ w f7196H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ H f7197L;

    public /* synthetic */ C0914f(w wVar, H h6) {
        this.f7196H = wVar;
        this.f7197L = h6;
    }

    @Override // androidx.lifecycle.InterfaceC0720s
    public final void o(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
        if (enumC0716n == EnumC0716n.ON_CREATE) {
            OnBackInvokedDispatcher a6 = g.f7198a.a(this.f7197L);
            G5.i.f("invoker", a6);
            w wVar = this.f7196H;
            wVar.f7258e = a6;
            wVar.c(wVar.f7260g);
        }
    }
}
