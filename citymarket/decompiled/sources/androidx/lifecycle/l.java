package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f3926a = new l();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f3927b = new AtomicBoolean(false);

    public static final class a extends e {
        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            aa.k.f(activity, "activity");
            y.f3958b.c(activity);
        }
    }

    private l() {
    }

    public static final void a(Context context) {
        aa.k.f(context, "context");
        if (f3927b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        aa.k.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
