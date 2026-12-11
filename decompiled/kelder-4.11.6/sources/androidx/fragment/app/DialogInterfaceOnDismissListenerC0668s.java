package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: androidx.fragment.app.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC0668s implements DialogInterface.OnDismissListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0671v f6064S;

    public DialogInterfaceOnDismissListenerC0668s(DialogInterfaceOnCancelListenerC0671v dialogInterfaceOnCancelListenerC0671v) {
        this.f6064S = dialogInterfaceOnCancelListenerC0671v;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0671v dialogInterfaceOnCancelListenerC0671v = this.f6064S;
        Dialog dialog = dialogInterfaceOnCancelListenerC0671v.f6090b0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0671v.onDismiss(dialog);
        }
    }
}
