package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: H, reason: collision with root package name */
    public final WeakReference f8880H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ E0 f8881L;

    public D0(E0 e02, WeakReference weakReference) {
        this.f8881L = e02;
        this.f8880H = weakReference;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity == this.f8880H.get()) {
            E0 e02 = this.f8881L;
            A0 a02 = e02.f8887Y;
            if (a02 != null) {
                a02.a();
                e02.f8887Y = null;
            }
            if (e02.f8888Z != null) {
                Activity a6 = E0.a(e02.getContext());
                if (a6 != null) {
                    a6.getApplication().unregisterActivityLifecycleCallbacks(e02.f8888Z);
                }
                e02.f8888Z = null;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        A0 a02;
        if (activity == this.f8880H.get() && (a02 = this.f8881L.f8887Y) != null) {
            a02.d();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        E0 e02;
        A0 a02;
        WeakReference weakReference = this.f8880H;
        if (activity == weakReference.get() && (a02 = (e02 = this.f8881L).f8887Y) != null) {
            a02.c(activity, new A.h(e02, 22, weakReference));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
