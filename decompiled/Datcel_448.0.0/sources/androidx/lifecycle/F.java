package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* loaded from: classes.dex */
public final class F extends AbstractC0396g {
    final /* synthetic */ H this$0;

    public static final class a extends AbstractC0396g {
        final /* synthetic */ H this$0;

        public a(H h9) {
            this.this$0 = h9;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            this.this$0.c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            H h9 = this.this$0;
            int i9 = h9.f9050a + 1;
            h9.f9050a = i9;
            if (i9 == 1 && h9.f9053d) {
                h9.f9055f.e(EnumC0402m.ON_START);
                h9.f9053d = false;
            }
        }
    }

    public F(H h9) {
        this.this$0 = h9;
    }

    @Override // androidx.lifecycle.AbstractC0396g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.k.f(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i9 = K.f9058b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            kotlin.jvm.internal.k.d(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((K) findFragmentByTag).f9059a = this.this$0.f9057u;
        }
    }

    @Override // androidx.lifecycle.AbstractC0396g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        H h9 = this.this$0;
        int i9 = h9.f9051b - 1;
        h9.f9051b = i9;
        if (i9 == 0) {
            Handler handler = h9.f9054e;
            kotlin.jvm.internal.k.c(handler);
            handler.postDelayed(h9.f9056t, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.k.f(activity, "activity");
        E.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0396g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        H h9 = this.this$0;
        int i9 = h9.f9050a - 1;
        h9.f9050a = i9;
        if (i9 == 0 && h9.f9052c) {
            h9.f9055f.e(EnumC0402m.ON_STOP);
            h9.f9053d = true;
        }
    }
}
