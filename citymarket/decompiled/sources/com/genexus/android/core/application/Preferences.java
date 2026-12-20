package com.genexus.android.core.application;

import android.app.ActionBar;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.d;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.d0;
import com.genexus.android.core.application.Preferences;
import g3.q;
import i2.d0;
import i2.t;
import i2.u;
import i2.w;
import r3.l;
import u3.g0;
import y3.u2;
import y3.w2;

/* loaded from: classes.dex */
public class Preferences extends d {

    /* renamed from: o, reason: collision with root package name */
    private Dialog f6661o;

    /* renamed from: p, reason: collision with root package name */
    private EditText f6662p;

    /* renamed from: q, reason: collision with root package name */
    private String f6663q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6664r = false;

    /* renamed from: s, reason: collision with root package name */
    private Intent f6665s = null;

    /* renamed from: t, reason: collision with root package name */
    private final w2 f6666t = new w2() { // from class: a3.s
        @Override // y3.w2
        public final void a(String str, int i10) {
            Preferences.this.o0(str, i10);
        }
    };

    private void i0() {
        Dialog dialog = new Dialog(this);
        this.f6661o = dialog;
        dialog.setContentView(u.f29136f);
        this.f6661o.setTitle(w.U);
        this.f6662p = (EditText) this.f6661o.findViewById(t.f29098i);
        String str = this.f6663q;
        if (str != null && str.length() > 0) {
            this.f6662p.setText(this.f6663q);
        }
        this.f6664r = true;
        ((Button) this.f6661o.findViewById(t.f29110o)).setOnClickListener(new View.OnClickListener() { // from class: a3.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Preferences.this.j0(view);
            }
        });
        ((Button) this.f6661o.findViewById(t.f29082a)).setOnClickListener(new View.OnClickListener() { // from class: a3.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Preferences.this.k0(view);
            }
        });
        ((Button) this.f6661o.findViewById(t.f29112p)).setOnClickListener(new View.OnClickListener() { // from class: a3.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Preferences.this.m0(view);
            }
        });
        this.f6661o.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(View view) {
        String obj = this.f6662p.getText().toString();
        this.f6663q = obj;
        this.f6664r = false;
        u2.b(obj, this.f6666t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(View view) {
        this.f6661o.dismiss();
        this.f6664r = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(View view) {
        try {
            l lVar = new l(q.a.STRING);
            lVar.add("QR");
            Intent intent = new Intent(getApplicationContext(), Class.forName("com.genexus.qrscanner.QRScannerActivity"));
            this.f6665s = intent;
            intent.putExtra("barcodeTypes", lVar);
            d0.u(this.f6665s);
        } catch (ActivityNotFoundException | ClassNotFoundException e10) {
            g0.f34465j.w(e10);
        }
        if (this.f6665s != null) {
            new d0.b(this).o(new String[]{"android.permission.CAMERA"}).r(2417).k(new Runnable() { // from class: a3.u
                @Override // java.lang.Runnable
                public final void run() {
                    Preferences.l0();
                }
            }).d().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(int i10) {
        Context applicationContext;
        int i11;
        if (i10 == 0) {
            setResult(-1, new Intent().putExtra("ServerURL", this.f6663q));
            finish();
            return;
        }
        if (i10 == 1) {
            applicationContext = getApplicationContext();
            i11 = w.W;
        } else {
            if (i10 != 2) {
                return;
            }
            applicationContext = getApplicationContext();
            i11 = w.E;
        }
        Toast.makeText(applicationContext, i11, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(String str, final int i10) {
        g0.f34458c.h(new Runnable() { // from class: a3.t
            @Override // java.lang.Runnable
            public final void run() {
                Preferences.this.n0(i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(View view) {
        i0();
    }

    public static Intent q0(Context context, boolean z10, int i10, String str) {
        Intent intent = new Intent(context, (Class<?>) Preferences.class);
        intent.putExtra("showToast", z10);
        intent.putExtra("messageToast", i10);
        intent.putExtra("ServerURL", str);
        return intent;
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && i10 == 2416) {
            String stringExtra = intent.getStringExtra("result");
            this.f6663q = stringExtra;
            this.f6662p.setText(stringExtra);
        }
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u.f29149s);
        ActivityHelper.V(this);
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setDisplayShowHomeEnabled(true);
        }
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra("showToast", false);
        int intExtra = intent.getIntExtra("messageToast", w.W);
        this.f6663q = intent.getStringExtra("ServerURL");
        if (booleanExtra) {
            Toast.makeText(this, intExtra, 0).show();
        }
        findViewById(t.K).setOnClickListener(new View.OnClickListener() { // from class: a3.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Preferences.this.p0(view);
            }
        });
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onDestroy() {
        Dialog dialog = this.f6661o;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.f6662p = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 != 2417) {
            return;
        }
        if (g0.f34478w.g(iArr)) {
            startActivityForResult(this.f6665s, 2416);
        } else {
            g0.f34465j.c("Camera permission not granted for Scanning");
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        if (bundle.getBoolean("ShowDialog")) {
            this.f6663q = bundle.getString("ServerURL");
            i0();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("ShowDialog", this.f6664r);
        EditText editText = this.f6662p;
        if (editText != null && editText.getText() != null) {
            bundle.putString("ServerURL", this.f6662p.getText().toString());
        }
        super.onSaveInstanceState(bundle);
    }
}
