package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class y6 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ z6 f8844b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ y6(z6 z6Var, x6 x6Var) {
        this.f8844b = z6Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        y6 y6Var;
        v4 v4Var;
        Intent intent;
        String str;
        boolean z6;
        try {
            try {
                this.f8844b.f8546a.b().v().a("onActivityCreated");
                intent = activity.getIntent();
            } catch (Throwable th) {
                th = th;
                y6Var.f8844b.f8546a.K().y(activity, bundle);
                throw th;
            }
        } catch (RuntimeException e6) {
            e = e6;
            y6Var = this;
        } catch (Throwable th2) {
            th = th2;
            y6Var = this;
            y6Var.f8844b.f8546a.K().y(activity, bundle);
            throw th;
        }
        if (intent == null) {
            v4Var = this.f8844b.f8546a;
        } else {
            Uri data = intent.getData();
            if (data != null && data.isHierarchical()) {
                this.f8844b.f8546a.N();
                String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                if (!"android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) && !"https://www.google.com".equals(stringExtra) && !"android-app://com.google.appcrawler".equals(stringExtra)) {
                    str = "auto";
                } else {
                    str = "gs";
                }
                String str2 = str;
                String queryParameter = data.getQueryParameter("referrer");
                if (bundle == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z7 = z6;
                y6Var = this;
                try {
                    this.f8844b.f8546a.a().z(new w6(y6Var, z7, data, str2, queryParameter));
                    v4Var = y6Var.f8844b.f8546a;
                } catch (RuntimeException e7) {
                    e = e7;
                    y6Var.f8844b.f8546a.b().r().b("Throwable caught in onActivityCreated", e);
                    v4Var = y6Var.f8844b.f8546a;
                    v4Var.K().y(activity, bundle);
                }
            } else {
                v4Var = this.f8844b.f8546a;
            }
        }
        v4Var.K().y(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f8844b.f8546a.K().z(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f8844b.f8546a.K().A(activity);
        d9 M = this.f8844b.f8546a.M();
        M.f8546a.a().z(new w8(M, M.f8546a.c().b()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        d9 M = this.f8844b.f8546a.M();
        M.f8546a.a().z(new v8(M, M.f8546a.c().b()));
        this.f8844b.f8546a.K().B(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f8844b.f8546a.K().C(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
