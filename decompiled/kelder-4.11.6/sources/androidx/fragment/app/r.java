package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class r implements DialogInterface.OnCancelListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0671v f6059S;

    public r(DialogInterfaceOnCancelListenerC0671v dialogInterfaceOnCancelListenerC0671v) {
        this.f6059S = dialogInterfaceOnCancelListenerC0671v;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0671v dialogInterfaceOnCancelListenerC0671v = this.f6059S;
        Dialog dialog = dialogInterfaceOnCancelListenerC0671v.f6090b0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0671v.onCancel(dialog);
        }
    }
}
