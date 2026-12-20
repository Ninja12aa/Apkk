package com.huawei.hms.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.UIUtil;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f22984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AlertDialog f22985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Callback f22986c;

    public interface Callback {
        void onCancel(AbstractDialog abstractDialog);

        void onDoWork(AbstractDialog abstractDialog);
    }

    class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AbstractDialog abstractDialog = AbstractDialog.this;
            Callback callback = abstractDialog.f22986c;
            if (callback != null) {
                callback.onDoWork(abstractDialog);
            }
        }
    }

    class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AbstractDialog.this.cancel();
        }
    }

    public class c implements DialogInterface.OnCancelListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            AbstractDialog abstractDialog = AbstractDialog.this;
            Callback callback = abstractDialog.f22986c;
            if (callback != null) {
                callback.onCancel(abstractDialog);
            }
        }
    }

    public class d implements DialogInterface.OnKeyListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (4 != i10 || keyEvent.getAction() != 1) {
                return false;
            }
            AbstractDialog.this.cancel();
            return true;
        }
    }

    public void cancel() {
        AlertDialog alertDialog = this.f22985b;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public void dismiss() {
        AlertDialog alertDialog = this.f22985b;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f22985b.dismiss();
    }

    public abstract String onGetMessageString(Context context);

    public abstract String onGetPositiveButtonString(Context context);

    public abstract String onGetTitleString(Context context);

    public void setMessage(CharSequence charSequence) {
        AlertDialog alertDialog = this.f22985b;
        if (alertDialog != null) {
            alertDialog.setMessage(charSequence);
        }
    }

    public void setTitle(CharSequence charSequence) {
        AlertDialog alertDialog = this.f22985b;
        if (alertDialog != null) {
            alertDialog.setTitle(charSequence);
        }
    }

    public void show(Activity activity, Callback callback) {
        this.f22984a = activity;
        this.f22986c = callback;
        if (activity == null || activity.isFinishing()) {
            HMSLog.e("AbstractDialog", "In show, The activity is null or finishing.");
            return;
        }
        Activity activity2 = this.f22984a;
        Activity activity3 = this.f22984a;
        AlertDialog.Builder builder = new AlertDialog.Builder(activity3, UIUtil.getDialogThemeId(activity3));
        String strOnGetTitleString = onGetTitleString(activity2);
        if (strOnGetTitleString != null) {
            builder.setTitle(strOnGetTitleString);
        }
        String strOnGetMessageString = onGetMessageString(activity2);
        if (strOnGetMessageString != null) {
            builder.setMessage(strOnGetMessageString);
        }
        String strOnGetPositiveButtonString = onGetPositiveButtonString(activity2);
        if (strOnGetPositiveButtonString != null) {
            builder.setPositiveButton(strOnGetPositiveButtonString, new a());
        }
        AlertDialog alertDialogCreate = builder.create();
        this.f22985b = alertDialogCreate;
        alertDialogCreate.setCanceledOnTouchOutside(false);
        this.f22985b.setOnCancelListener(new c());
        this.f22985b.setOnKeyListener(new d());
        UIUtil.enableFocusedForButtonsInTV(this.f22985b);
        this.f22985b.show();
    }
}
