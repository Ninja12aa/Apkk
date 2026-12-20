package com.genexus.android.core.activities;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public abstract class y extends androidx.appcompat.app.d implements a0, b0 {

    /* renamed from: q, reason: collision with root package name */
    public static String f6654q;

    /* renamed from: o, reason: collision with root package name */
    private y3.x0 f6655o;

    /* renamed from: p, reason: collision with root package name */
    private p3.l f6656p;

    @Override // com.genexus.android.core.activities.a0
    public y3.x0 G() {
        return this.f6655o;
    }

    @Override // androidx.appcompat.app.d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        u3.g0.f34456a.getLifecycle().g(this, context);
    }

    protected boolean b0() {
        return this.f6656p != u3.g0.f34475t.e();
    }

    @Override // com.genexus.android.core.activities.b0
    public void h(boolean z10) {
        if (z10 || b0()) {
            recreate();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h(false);
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6655o = new y3.x0(getApplicationContext());
        o.a(this);
        this.f6656p = u3.g0.f34475t.e();
        if (u3.g0.f34456a.o()) {
            return;
        }
        u3.g0.f34465j.d("Reload app metadata from activity onCreate ");
        startActivity(d0.m(this));
        finish();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onDestroy() {
        this.f6655o.A();
        this.f6655o = null;
        ((InputMethodManager) getSystemService("input_method")).isActive();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onResume() {
        super.onResume();
        h(false);
    }
}
