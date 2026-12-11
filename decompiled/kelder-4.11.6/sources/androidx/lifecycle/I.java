package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* loaded from: classes.dex */
public final class I extends AbstractC0683h {
    final /* synthetic */ K this$0;

    public static final class a extends AbstractC0683h {
        final /* synthetic */ K this$0;

        public a(K k6) {
            this.this$0 = k6;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            kotlin.jvm.internal.l.f(activity, "activity");
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            kotlin.jvm.internal.l.f(activity, "activity");
            K k6 = this.this$0;
            int i5 = k6.f6125S + 1;
            k6.f6125S = i5;
            if (i5 == 1 && k6.f6128V) {
                k6.f6130X.e(EnumC0689n.ON_START);
                k6.f6128V = false;
            }
        }
    }

    public I(K k6) {
        this.this$0 = k6;
    }

    @Override // androidx.lifecycle.AbstractC0683h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.l.f(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i5 = N.f6133T;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            kotlin.jvm.internal.l.d(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((N) findFragmentByTag).f6134S = this.this$0.f6132Z;
        }
    }

    @Override // androidx.lifecycle.AbstractC0683h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.l.f(activity, "activity");
        K k6 = this.this$0;
        int i5 = k6.f6126T - 1;
        k6.f6126T = i5;
        if (i5 == 0) {
            Handler handler = k6.f6129W;
            kotlin.jvm.internal.l.c(handler);
            handler.postDelayed(k6.f6131Y, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.l.f(activity, "activity");
        H.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0683h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.l.f(activity, "activity");
        K k6 = this.this$0;
        int i5 = k6.f6125S - 1;
        k6.f6125S = i5;
        if (i5 == 0 && k6.f6127U) {
            k6.f6130X.e(EnumC0689n.ON_STOP);
            k6.f6128V = true;
        }
    }
}
