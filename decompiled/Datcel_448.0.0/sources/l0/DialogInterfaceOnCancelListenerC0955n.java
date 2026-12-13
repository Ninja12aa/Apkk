package l0;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: l0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0955n implements DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0958q f13925a;

    public DialogInterfaceOnCancelListenerC0955n(DialogInterfaceOnCancelListenerC0958q dialogInterfaceOnCancelListenerC0958q) {
        this.f13925a = dialogInterfaceOnCancelListenerC0958q;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0958q dialogInterfaceOnCancelListenerC0958q = this.f13925a;
        Dialog dialog = dialogInterfaceOnCancelListenerC0958q.f13940v0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0958q.onCancel(dialog);
        }
    }
}
