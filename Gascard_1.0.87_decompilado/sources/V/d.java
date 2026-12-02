package V;

import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.F;
import androidx.lifecycle.InterfaceC0721t;
import androidx.lifecycle.InterfaceC0722u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements InterfaceC0721t {

    /* renamed from: H, reason: collision with root package name */
    public final e f4544H;

    /* renamed from: L, reason: collision with root package name */
    public final InterfaceC0722u f4545L;

    public d(InterfaceC0722u interfaceC0722u, e eVar) {
        this.f4545L = interfaceC0722u;
        this.f4544H = eVar;
    }

    @F(EnumC0716n.ON_DESTROY)
    public void onDestroy(InterfaceC0722u interfaceC0722u) {
        this.f4544H.k(interfaceC0722u);
    }

    @F(EnumC0716n.ON_START)
    public void onStart(InterfaceC0722u interfaceC0722u) {
        this.f4544H.f(interfaceC0722u);
    }

    @F(EnumC0716n.ON_STOP)
    public void onStop(InterfaceC0722u interfaceC0722u) {
        this.f4544H.g(interfaceC0722u);
    }
}
