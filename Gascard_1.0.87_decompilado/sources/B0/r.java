package B0;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r implements DialogInterface.OnDismissListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0057u f614H;

    public r(DialogInterfaceOnCancelListenerC0057u dialogInterfaceOnCancelListenerC0057u) {
        this.f614H = dialogInterfaceOnCancelListenerC0057u;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0057u dialogInterfaceOnCancelListenerC0057u = this.f614H;
        Dialog dialog = dialogInterfaceOnCancelListenerC0057u.f626Y0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0057u.onDismiss(dialog);
        }
    }
}
