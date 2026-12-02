package p1;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f extends k {

    /* renamed from: t, reason: collision with root package name */
    private Dialog f14332t;

    /* renamed from: u, reason: collision with root package name */
    private DialogInterface.OnCancelListener f14333u;

    /* renamed from: v, reason: collision with root package name */
    private Dialog f14334v;

    public static f D(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        f fVar = new f();
        Dialog dialog2 = (Dialog) t1.e.n(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        fVar.f14332t = dialog2;
        if (onCancelListener != null) {
            fVar.f14333u = onCancelListener;
        }
        return fVar;
    }

    @Override // androidx.fragment.app.k
    public void C(FragmentManager fragmentManager, String str) {
        super.C(fragmentManager, str);
    }

    @Override // androidx.fragment.app.k, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f14333u;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.k
    public Dialog u(Bundle bundle) {
        Dialog dialog = this.f14332t;
        if (dialog == null) {
            A(false);
            if (this.f14334v == null) {
                this.f14334v = new AlertDialog.Builder((Context) t1.e.m(getContext())).create();
            }
            return this.f14334v;
        }
        return dialog;
    }
}
