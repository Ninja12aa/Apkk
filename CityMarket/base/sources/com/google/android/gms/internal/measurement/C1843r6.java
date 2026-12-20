package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1843r6 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f18302a;

    public C1843r6(C1860s6 c1860s6) {
        Objects.requireNonNull(c1860s6);
        this.f18302a = c1860s6;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f18302a.a(new C1725k6(this, bundle, B5.t(activity)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f18302a.a(new C1827q6(this, B5.t(activity)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f18302a.a(new C1776n6(this, B5.t(activity)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f18302a.a(new C1759m6(this, B5.t(activity)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        B5 b5T = B5.t(activity);
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        this.f18302a.a(new C1810p6(this, b5T, binderC1707j5));
        Bundle bundleT3 = binderC1707j5.T3(50L);
        if (bundleT3 != null) {
            bundle.putAll(bundleT3);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f18302a.a(new C1742l6(this, B5.t(activity)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f18302a.a(new C1793o6(this, B5.t(activity)));
    }
}
