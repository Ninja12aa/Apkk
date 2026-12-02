package B0;

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0056t extends G2.h {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C0060x f616M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0057u f617Q;

    public C0056t(DialogInterfaceOnCancelListenerC0057u dialogInterfaceOnCancelListenerC0057u, C0060x c0060x) {
        this.f617Q = dialogInterfaceOnCancelListenerC0057u;
        this.f616M = c0060x;
    }

    @Override // G2.h
    public final View h(int i6) {
        C0060x c0060x = this.f616M;
        if (c0060x.i()) {
            return c0060x.h(i6);
        }
        Dialog dialog = this.f617Q.f626Y0;
        if (dialog != null) {
            return dialog.findViewById(i6);
        }
        return null;
    }

    @Override // G2.h
    public final boolean i() {
        if (!this.f616M.i() && !this.f617Q.f629c1) {
            return false;
        }
        return true;
    }
}
