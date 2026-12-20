package com.genexus.android.core.activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.c;
import com.genexus.android.core.controls.k1;
import com.genexus.android.core.controls.l1;
import u4.j;

/* loaded from: classes.dex */
public abstract class w extends androidx.appcompat.app.d implements u4.k, j.a {

    /* renamed from: o, reason: collision with root package name */
    private u4.j f6653o;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(DialogInterface dialogInterface, int i10) {
        M();
    }

    @Override // u4.k
    public boolean J() {
        return ActivityHelper.P(this);
    }

    @Override // u4.k
    public void T(k1.a aVar) {
        setContentView(l1.a().a(this, aVar));
    }

    @Override // u4.k
    public void c(e3.h0 h0Var) {
        Intent k10 = d0.k(h0Var, this, true);
        String stringExtra = getIntent().getStringExtra("NotificationAction");
        if (stringExtra != null) {
            k10.putExtra("NotificationAction", stringExtra);
        }
        String stringExtra2 = getIntent().getStringExtra("NotificationParams");
        if (stringExtra2 != null) {
            k10.putExtra("NotificationParams", stringExtra2);
        }
        u3.g0.f34465j.b("launchEntryScreen action: " + stringExtra + " params " + stringExtra2);
        String stringExtra3 = getIntent().getStringExtra("NotificationObject");
        if (stringExtra3 != null) {
            k10.putExtra("NotificationObject", stringExtra3);
        }
        startActivity(k10);
        k.c(this, k10);
        y3.b.b(this, i2.o.f29021a, i2.o.f29022b);
    }

    @Override // u4.k
    public void d(String str) {
        new c.a(this).setTitle(i2.w.f29177i0).setMessage(str).setPositiveButton(i2.w.f29173g0, new DialogInterface.OnClickListener() { // from class: com.genexus.android.core.activities.v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                w.this.c0(dialogInterface, i10);
            }
        }).show();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 60) {
            if (i11 != -1 || intent == null) {
                finish();
            } else {
                this.f6653o.a(getApplicationContext(), intent.getStringExtra("ServerURL"));
            }
        }
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String action;
        super.onCreate(bundle);
        if (!isTaskRoot() && (action = getIntent().getAction()) != null && action.equals("android.intent.action.MAIN") && getIntent().hasCategory("android.intent.category.LAUNCHER")) {
            u3.g0.f34465j.d("Main Activity is not the root. Finishing Main Activity instead of launching.");
            finish();
            return;
        }
        boolean equals = "android.intent.action.VIEW".equals(getIntent().getAction());
        String stringExtra = getIntent().getStringExtra("ServerURL");
        boolean booleanExtra = getIntent().getBooleanExtra("ReloadMetadata", false);
        e3.z zVar = u3.g0.f34456a.get();
        zVar.H0(booleanExtra);
        this.f6653o = g(zVar, equals);
        if (!u3.g0.f34456a.o() || ((zVar.T() && stringExtra != null) || booleanExtra)) {
            this.f6653o.a(getApplicationContext(), stringExtra);
        } else {
            this.f6653o.d();
        }
    }
}
