package u3;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.gms.common.internal.D;

/* renamed from: u3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogFragmentC1284c extends DialogFragment {

    /* renamed from: a, reason: collision with root package name */
    public AlertDialog f16535a;

    /* renamed from: b, reason: collision with root package name */
    public DialogInterface.OnCancelListener f16536b;

    /* renamed from: c, reason: collision with root package name */
    public AlertDialog f16537c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f16536b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f16535a;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.f16537c == null) {
            Activity activity = getActivity();
            D.g(activity);
            this.f16537c = new AlertDialog.Builder(activity).create();
        }
        return this.f16537c;
    }
}
