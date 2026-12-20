package com.genexus.android.gam;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import u3.g0;
import y3.f1;

/* loaded from: classes.dex */
public class AuthManagementActivity extends Activity {

    /* renamed from: c, reason: collision with root package name */
    public static boolean f7645c = false;

    /* renamed from: d, reason: collision with root package name */
    public static Intent f7646d;

    /* renamed from: e, reason: collision with root package name */
    public static int f7647e;

    /* renamed from: a, reason: collision with root package name */
    private boolean f7648a = false;

    /* renamed from: b, reason: collision with root package name */
    private Intent f7649b;

    private static Intent a(Context context) {
        return new Intent(context, (Class<?>) AuthManagementActivity.class);
    }

    static Intent b(Context context, Intent intent) {
        Intent a10 = a(context);
        a10.putExtra("authIntent", intent);
        f7645c = true;
        f7646d = null;
        f7647e = 0;
        return a10;
    }

    private void c(Bundle bundle) {
        if (bundle == null) {
            g0.f34465j.t("Auth", "No stored state - unable to handle response");
            finish();
        } else {
            this.f7649b = (Intent) f1.f(bundle, "authIntent", Intent.class);
            this.f7648a = bundle.getBoolean("authStarted", false);
        }
    }

    private void d() {
        g0.f34465j.h("Auth", "Authorization canceled by user - returning to caller activity");
        f7645c = false;
        f7646d = new Intent();
        f7647e = 0;
        finish();
    }

    private void e() {
        Uri data = getIntent().getData();
        g0.f34465j.b("Authorization complete - processing response Uri: " + data);
        a.a(this, data);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f7645c = false;
        f7646d = null;
        f7647e = 0;
        g0.f34465j.h("Auth", "AuthManagementActivity oncreate");
        if (bundle == null) {
            bundle = getIntent().getExtras();
        }
        c(bundle);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        g0.f34465j.h("Auth", "AuthManagementActivity onNewIntent");
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        f7645c = false;
        f7646d = null;
        f7647e = 0;
        g0.f34465j.h("Auth", "AuthManagementActivity onResume");
        if (!this.f7648a) {
            startActivity(this.f7649b);
            this.f7648a = true;
        } else if (getIntent().getData() != null) {
            e();
        } else {
            d();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("authStarted", this.f7648a);
        bundle.putParcelable("authIntent", this.f7649b);
    }
}
