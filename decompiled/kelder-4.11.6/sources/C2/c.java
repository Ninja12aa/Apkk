package C2;

import F2.C;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* loaded from: classes.dex */
public class c extends DialogFragment {

    /* renamed from: S, reason: collision with root package name */
    public AlertDialog f811S;

    /* renamed from: T, reason: collision with root package name */
    public DialogInterface.OnCancelListener f812T;

    /* renamed from: U, reason: collision with root package name */
    public AlertDialog f813U;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f812T;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f811S;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.f813U == null) {
            Activity activity = getActivity();
            C.h(activity);
            this.f813U = new AlertDialog.Builder(activity).create();
        }
        return this.f813U;
    }
}
