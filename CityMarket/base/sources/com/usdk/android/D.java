package com.usdk.android;

import android.app.Activity;
import android.app.ProgressDialog;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.ProgressBar;
import com.citymarket.nuevaapp.R;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class D extends ProgressDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f26047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26048b;

    private D(Activity activity, int i10) {
        super(activity);
        this.f26048b = TimeUnit.SECONDS.toMillis(i10);
        this.f26047a = activity;
    }

    public static D a(Activity activity) {
        D d10 = new D(activity, 0);
        d10.setIndeterminate(true);
        d10.setCancelable(false);
        return d10;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.f26047a.getWindow().getDecorView().getRootView().isShown()) {
            long j10 = this.f26048b;
            if (j10 > 0 && 0 + j10 > System.currentTimeMillis()) {
                try {
                    TimeUnit.MILLISECONDS.sleep((0 + j10) - System.currentTimeMillis());
                } catch (InterruptedException e10) {
                    Log.d("UsdkProgressDialog", "Cannot prolong progress dialog duration", e10);
                }
            }
            super.dismiss();
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.three_ds_progress_dialog);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        ((ProgressBar) findViewById(R.id.progress)).getIndeterminateDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }
}
