package p1;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.k;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class f extends k {

    /* renamed from: t, reason: collision with root package name */
    private Dialog f14329t;

    /* renamed from: u, reason: collision with root package name */
    private DialogInterface.OnCancelListener f14330u;

    /* renamed from: v, reason: collision with root package name */
    private Dialog f14331v;

    public static f D(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        f fVar = new f();
        Dialog dialog2 = (Dialog) t1.e.n(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        fVar.f14329t = dialog2;
        if (onCancelListener != null) {
            fVar.f14330u = onCancelListener;
        }
        return fVar;
    }

    @Override // androidx.fragment.app.k
    public void C(FragmentManager fragmentManager, String str) {
        super.C(fragmentManager, str);
    }

    @Override // androidx.fragment.app.k, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f14330u;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.k
    public Dialog u(Bundle bundle) {
        Dialog dialog = this.f14329t;
        if (dialog == null) {
            A(false);
            if (this.f14331v == null) {
                this.f14331v = new AlertDialog.Builder((Context) t1.e.m(getContext())).create();
            }
            return this.f14331v;
        }
        return dialog;
    }
}
