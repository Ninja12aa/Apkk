package androidx.fragment.app;

import android.app.Dialog;
import android.view.View;

/* renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0670u extends P {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ P f6077S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0671v f6078T;

    public C0670u(DialogInterfaceOnCancelListenerC0671v dialogInterfaceOnCancelListenerC0671v, P p6) {
        this.f6078T = dialogInterfaceOnCancelListenerC0671v;
        this.f6077S = p6;
    }

    @Override // androidx.fragment.app.P
    public final View b(int i5) {
        P p6 = this.f6077S;
        if (p6.c()) {
            return p6.b(i5);
        }
        Dialog dialog = this.f6078T.f6090b0;
        if (dialog != null) {
            return dialog.findViewById(i5);
        }
        return null;
    }

    @Override // androidx.fragment.app.P
    public final boolean c() {
        return this.f6077S.c() || this.f6078T.f6094f0;
    }
}
