package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I extends AbstractC0709g {
    final /* synthetic */ ProcessLifecycleOwner this$0;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class a extends AbstractC0709g {
        final /* synthetic */ ProcessLifecycleOwner this$0;

        public a(ProcessLifecycleOwner processLifecycleOwner) {
            this.this$0 = processLifecycleOwner;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            G5.i.f("activity", activity);
            this.this$0.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            G5.i.f("activity", activity);
            ProcessLifecycleOwner processLifecycleOwner = this.this$0;
            int i6 = processLifecycleOwner.f6009H + 1;
            processLifecycleOwner.f6009H = i6;
            if (i6 == 1 && processLifecycleOwner.f6012Q) {
                processLifecycleOwner.f6014Y.e(EnumC0716n.ON_START);
                processLifecycleOwner.f6012Q = false;
            }
        }
    }

    public I(ProcessLifecycleOwner processLifecycleOwner) {
        this.this$0 = processLifecycleOwner;
    }

    @Override // androidx.lifecycle.AbstractC0709g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        G5.i.f("activity", activity);
        if (Build.VERSION.SDK_INT < 29) {
            int i6 = L.f5994L;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            G5.i.d("null cannot be cast to non-null type androidx.lifecycle.ReportFragment", findFragmentByTag);
            ((L) findFragmentByTag).f5995H = this.this$0.f6016a0;
        }
    }

    @Override // androidx.lifecycle.AbstractC0709g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        G5.i.f("activity", activity);
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i6 = processLifecycleOwner.f6010L - 1;
        processLifecycleOwner.f6010L = i6;
        if (i6 == 0) {
            Handler handler = processLifecycleOwner.f6013X;
            G5.i.c(handler);
            handler.postDelayed(processLifecycleOwner.f6015Z, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        G5.i.f("activity", activity);
        H.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0709g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        G5.i.f("activity", activity);
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i6 = processLifecycleOwner.f6009H - 1;
        processLifecycleOwner.f6009H = i6;
        if (i6 == 0 && processLifecycleOwner.f6011M) {
            processLifecycleOwner.f6014Y.e(EnumC0716n.ON_STOP);
            processLifecycleOwner.f6012Q = true;
        }
    }
}
