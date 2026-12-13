package l0;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: l0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC0956o implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0958q f13926a;

    public DialogInterfaceOnDismissListenerC0956o(DialogInterfaceOnCancelListenerC0958q dialogInterfaceOnCancelListenerC0958q) {
        this.f13926a = dialogInterfaceOnCancelListenerC0958q;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0958q dialogInterfaceOnCancelListenerC0958q = this.f13926a;
        Dialog dialog = dialogInterfaceOnCancelListenerC0958q.f13940v0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0958q.onDismiss(dialog);
        }
    }
}
