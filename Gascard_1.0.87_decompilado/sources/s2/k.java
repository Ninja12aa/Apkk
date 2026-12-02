package s2;

import B0.DialogInterfaceOnCancelListenerC0057u;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class k extends DialogInterfaceOnCancelListenerC0057u {

    /* renamed from: d1, reason: collision with root package name */
    public Dialog f12788d1;

    /* renamed from: e1, reason: collision with root package name */
    public DialogInterface.OnCancelListener f12789e1;

    /* renamed from: f1, reason: collision with root package name */
    public AlertDialog f12790f1;

    @Override // B0.DialogInterfaceOnCancelListenerC0057u
    public final Dialog R(Bundle bundle) {
        Dialog dialog = this.f12788d1;
        if (dialog == null) {
            this.U0 = false;
            if (this.f12790f1 == null) {
                Context n6 = n();
                v.g(n6);
                this.f12790f1 = new AlertDialog.Builder(n6).create();
            }
            return this.f12790f1;
        }
        return dialog;
    }

    @Override // B0.DialogInterfaceOnCancelListenerC0057u, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f12789e1;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
