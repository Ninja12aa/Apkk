package androidx.fragment.app;

import android.view.View;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.InterfaceC0693s;
import androidx.lifecycle.InterfaceC0695u;

/* loaded from: classes.dex */
public final class B implements InterfaceC0693s {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ H f5813S;

    public B(H h6) {
        this.f5813S = h6;
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        View view;
        if (enumC0689n != EnumC0689n.ON_STOP || (view = this.f5813S.mView) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}
