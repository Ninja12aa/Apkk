package com.medallia.digital.mobilesdk;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;

/* JADX INFO: loaded from: classes3.dex */
class S1 implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static S1 f24295c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f24296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableContextWrapper f24297b;

    public static void a(Application application) {
        c().b(application);
    }

    private void b(Application application) {
        if (this.f24296a == null) {
            this.f24296a = application;
            this.f24297b = application == null ? null : new MutableContextWrapper(application.getApplicationContext());
        }
    }

    public static S1 c() {
        if (f24295c == null) {
            f24295c = new S1();
        }
        return f24295c;
    }

    public Application a() {
        return this.f24296a;
    }

    public void a(Context context) {
        MutableContextWrapper mutableContextWrapper = this.f24297b;
        if (context == null) {
            Application application = this.f24296a;
            context = application != null ? application.getApplicationContext() : null;
        }
        mutableContextWrapper.setBaseContext(context);
    }

    public Context b() {
        Application application = this.f24296a;
        if (application != null) {
            return application.getApplicationContext();
        }
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        f24295c = null;
        this.f24297b = null;
        this.f24296a = null;
    }

    public MutableContextWrapper d() {
        return this.f24297b;
    }
}
