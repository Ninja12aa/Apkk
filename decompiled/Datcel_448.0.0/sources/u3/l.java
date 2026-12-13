package u3;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.gms.common.internal.D;
import l0.DialogInterfaceOnCancelListenerC0958q;

/* loaded from: classes.dex */
public class l extends DialogInterfaceOnCancelListenerC0958q {

    /* renamed from: A0, reason: collision with root package name */
    public AlertDialog f16553A0;

    /* renamed from: B0, reason: collision with root package name */
    public DialogInterface.OnCancelListener f16554B0;

    /* renamed from: C0, reason: collision with root package name */
    public AlertDialog f16555C0;

    @Override // l0.DialogInterfaceOnCancelListenerC0958q
    public final Dialog a0(Bundle bundle) {
        AlertDialog alertDialog = this.f16553A0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.f13936r0 = false;
        if (this.f16555C0 == null) {
            Context q4 = q();
            D.g(q4);
            this.f16555C0 = new AlertDialog.Builder(q4).create();
        }
        return this.f16555C0;
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f16554B0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
