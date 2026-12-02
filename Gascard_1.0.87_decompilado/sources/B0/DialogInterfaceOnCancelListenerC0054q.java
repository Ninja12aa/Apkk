package B0;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0054q implements DialogInterface.OnCancelListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0057u f612H;

    public DialogInterfaceOnCancelListenerC0054q(DialogInterfaceOnCancelListenerC0057u dialogInterfaceOnCancelListenerC0057u) {
        this.f612H = dialogInterfaceOnCancelListenerC0057u;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0057u dialogInterfaceOnCancelListenerC0057u = this.f612H;
        Dialog dialog = dialogInterfaceOnCancelListenerC0057u.f626Y0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0057u.onCancel(dialog);
        }
    }
}
