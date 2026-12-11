package C2;

import F2.C;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v;

/* loaded from: classes.dex */
public class l extends DialogInterfaceOnCancelListenerC0671v {

    /* renamed from: g0, reason: collision with root package name */
    public AlertDialog f832g0;

    /* renamed from: h0, reason: collision with root package name */
    public DialogInterface.OnCancelListener f833h0;

    /* renamed from: i0, reason: collision with root package name */
    public AlertDialog f834i0;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v
    public final Dialog i(Bundle bundle) {
        AlertDialog alertDialog = this.f832g0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.f6086X = false;
        if (this.f834i0 == null) {
            Context context = getContext();
            C.h(context);
            this.f834i0 = new AlertDialog.Builder(context).create();
        }
        return this.f834i0;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f833h0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
