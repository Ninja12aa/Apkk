package e;

import B0.H;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.InterfaceC0720s;
import androidx.lifecycle.InterfaceC0722u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0913e implements InterfaceC0720s {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7194H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f7195L;

    public /* synthetic */ C0913e(int i6, Object obj) {
        this.f7194H = i6;
        this.f7195L = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0720s
    public final void o(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
        Window window;
        View peekDecorView;
        switch (this.f7194H) {
            case 0:
                H h6 = (H) this.f7195L;
                if (enumC0716n == EnumC0716n.ON_STOP && (window = h6.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    return;
                }
                return;
            case 1:
                H h7 = (H) this.f7195L;
                if (enumC0716n == EnumC0716n.ON_DESTROY) {
                    h7.f7215L.f7363a = null;
                    if (!h7.isChangingConfigurations()) {
                        h7.g().a();
                    }
                    i iVar = h7.f7219Y;
                    H h8 = iVar.f7203Q;
                    h8.getWindow().getDecorView().removeCallbacks(iVar);
                    h8.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                    return;
                }
                return;
            default:
                M0.e eVar = (M0.e) this.f7195L;
                G5.i.f("this$0", eVar);
                if (enumC0716n == EnumC0716n.ON_START) {
                    eVar.f1964f = true;
                    return;
                } else {
                    if (enumC0716n == EnumC0716n.ON_STOP) {
                        eVar.f1964f = false;
                        return;
                    }
                    return;
                }
        }
    }
}
