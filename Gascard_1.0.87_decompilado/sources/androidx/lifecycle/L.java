package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class L extends Fragment {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f5994L = 0;

    /* renamed from: H, reason: collision with root package name */
    public A2.f f5995H;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final K Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            K.a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            G5.i.f("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            G5.i.f("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            G5.i.f("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            G5.i.f("activity", activity);
            int i6 = L.f5994L;
            J.a(activity, EnumC0716n.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            G5.i.f("activity", activity);
            int i6 = L.f5994L;
            J.a(activity, EnumC0716n.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            G5.i.f("activity", activity);
            int i6 = L.f5994L;
            J.a(activity, EnumC0716n.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            G5.i.f("activity", activity);
            int i6 = L.f5994L;
            J.a(activity, EnumC0716n.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            G5.i.f("activity", activity);
            int i6 = L.f5994L;
            J.a(activity, EnumC0716n.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            G5.i.f("activity", activity);
            int i6 = L.f5994L;
            J.a(activity, EnumC0716n.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            G5.i.f("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            G5.i.f("activity", activity);
            G5.i.f("bundle", bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            G5.i.f("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            G5.i.f("activity", activity);
        }
    }

    public final void a(EnumC0716n enumC0716n) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            G5.i.e("activity", activity);
            J.a(activity, enumC0716n);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC0716n.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC0716n.ON_DESTROY);
        this.f5995H = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC0716n.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        A2.f fVar = this.f5995H;
        if (fVar != null) {
            ((ProcessLifecycleOwner) fVar.f35L).d();
        }
        a(EnumC0716n.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        A2.f fVar = this.f5995H;
        if (fVar != null) {
            ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) fVar.f35L;
            int i6 = processLifecycleOwner.f6009H + 1;
            processLifecycleOwner.f6009H = i6;
            if (i6 == 1 && processLifecycleOwner.f6012Q) {
                processLifecycleOwner.f6014Y.e(EnumC0716n.ON_START);
                processLifecycleOwner.f6012Q = false;
            }
        }
        a(EnumC0716n.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC0716n.ON_STOP);
    }
}
