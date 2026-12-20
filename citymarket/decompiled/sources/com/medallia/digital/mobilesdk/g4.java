package com.medallia.digital.mobilesdk;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;

/* loaded from: classes3.dex */
class g4 implements l8 {

    /* renamed from: c, reason: collision with root package name */
    private static g4 f23467c;

    /* renamed from: a, reason: collision with root package name */
    private Application f23468a;

    /* renamed from: b, reason: collision with root package name */
    private MutableContextWrapper f23469b;

    g4() {
    }

    protected static g4 c() {
        if (f23467c == null) {
            f23467c = new g4();
        }
        return f23467c;
    }

    protected Application a() {
        return this.f23468a;
    }

    protected Context b() {
        Application application = this.f23468a;
        if (application != null) {
            return application.getApplicationContext();
        }
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        f23467c = null;
        this.f23469b = null;
        this.f23468a = null;
    }

    protected MutableContextWrapper d() {
        return this.f23469b;
    }

    protected static void a(Application application) {
        c().b(application);
    }

    private void b(Application application) {
        if (this.f23468a == null) {
            this.f23468a = application;
            this.f23469b = application == null ? null : new MutableContextWrapper(application.getApplicationContext());
        }
    }

    protected void a(Context context) {
        MutableContextWrapper mutableContextWrapper = this.f23469b;
        if (context == null) {
            Application application = this.f23468a;
            context = application != null ? application.getApplicationContext() : null;
        }
        mutableContextWrapper.setBaseContext(context);
    }
}
