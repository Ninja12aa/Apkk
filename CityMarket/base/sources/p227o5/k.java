package p227o5;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class k extends DialogInterfaceOnCancelListenerC1469f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AlertDialog f33913q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DialogInterface.OnCancelListener f33914r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AlertDialog f33915s;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f
    @NonNull
    public final Dialog g() {
        AlertDialog alertDialog = this.f33913q;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.f15051h = false;
        if (this.f33915s == null) {
            Context context = getContext();
            C3247p.h(context);
            this.f33915s = new AlertDialog.Builder(context).create();
        }
        return this.f33915s;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f33914r;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
