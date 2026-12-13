package k;

import android.app.Dialog;
import android.os.Bundle;
import l0.DialogInterfaceOnCancelListenerC0958q;

/* renamed from: k.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0881A extends DialogInterfaceOnCancelListenerC0958q {
    @Override // l0.DialogInterfaceOnCancelListenerC0958q
    public Dialog a0(Bundle bundle) {
        return new z(q(), this.f13934p0);
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q
    public final void b0(Dialog dialog, int i9) {
        if (!(dialog instanceof z)) {
            super.b0(dialog, i9);
            return;
        }
        z zVar = (z) dialog;
        if (i9 != 1 && i9 != 2) {
            if (i9 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        zVar.e().h(1);
    }
}
