package s2;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class c extends DialogFragment {

    /* renamed from: H, reason: collision with root package name */
    public Dialog f12769H;

    /* renamed from: L, reason: collision with root package name */
    public DialogInterface.OnCancelListener f12770L;

    /* renamed from: M, reason: collision with root package name */
    public AlertDialog f12771M;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f12770L;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f12769H;
        if (dialog == null) {
            setShowsDialog(false);
            if (this.f12771M == null) {
                Activity activity = getActivity();
                v.g(activity);
                this.f12771M = new AlertDialog.Builder(activity).create();
            }
            return this.f12771M;
        }
        return dialog;
    }
}
