package l0;

import android.app.Dialog;
import android.view.View;

/* renamed from: l0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0957p extends D2.e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0961t f13927b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0958q f13928c;

    public C0957p(DialogInterfaceOnCancelListenerC0958q dialogInterfaceOnCancelListenerC0958q, C0961t c0961t) {
        this.f13928c = dialogInterfaceOnCancelListenerC0958q;
        this.f13927b = c0961t;
    }

    @Override // D2.e
    public final View u(int i9) {
        C0961t c0961t = this.f13927b;
        if (c0961t.v()) {
            return c0961t.u(i9);
        }
        Dialog dialog = this.f13928c.f13940v0;
        if (dialog != null) {
            return dialog.findViewById(i9);
        }
        return null;
    }

    @Override // D2.e
    public final boolean v() {
        return this.f13927b.v() || this.f13928c.f13944z0;
    }
}
