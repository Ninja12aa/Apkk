package I;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* renamed from: I.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0055d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public Object f2932a;

    /* renamed from: b, reason: collision with root package name */
    public Activity f2933b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2934c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2935d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2936e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2937f = false;

    public C0055d(Activity activity) {
        this.f2933b = activity;
        this.f2934c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f2933b == activity) {
            this.f2933b = null;
            this.f2936e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f2936e || this.f2937f || this.f2935d) {
            return;
        }
        Object obj = this.f2932a;
        try {
            Object obj2 = AbstractC0056e.f2940c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f2934c) {
                AbstractC0056e.f2944g.postAtFrontOfQueue(new RunnableC0054c(2, AbstractC0056e.f2939b.get(activity), obj2, false));
                this.f2937f = true;
                this.f2932a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f2933b == activity) {
            this.f2935d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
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
