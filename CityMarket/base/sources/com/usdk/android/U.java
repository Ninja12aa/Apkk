package com.usdk.android;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import com.citymarket.nuevaapp.R;

/* JADX INFO: loaded from: classes3.dex */
public class U extends p158k.d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f26109u;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            U.this.finish();
        }
    }

    public final void k(String str) {
        if (f26109u) {
            finish();
            return;
        }
        Intent intent = new Intent("usdk_lost_state_action");
        if (str != null) {
            intent.putExtra("three_ds_server_trans_id", str);
        }
        if (p112h1.a.a(this).c(intent)) {
            finish();
        } else {
            AlertDialog.Builder message = new AlertDialog.Builder(this).setMessage(getString(R.string.dialog_msg_app_lost_state, str));
            message.setPositiveButton(getString(R.string.btn_back_to_app), new a());
            AlertDialog alertDialogCreate = message.create();
            alertDialogCreate.setTitle(getString(R.string.dialog_title_app_lost_state));
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.show();
        }
        f26109u = true;
    }
}
