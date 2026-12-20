package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.i;
import androidx.lifecycle.y;

/* loaded from: classes.dex */
public final class x implements o {

    /* renamed from: i, reason: collision with root package name */
    public static final b f3946i = new b(null);

    /* renamed from: j, reason: collision with root package name */
    private static final x f3947j = new x();

    /* renamed from: a, reason: collision with root package name */
    private int f3948a;

    /* renamed from: b, reason: collision with root package name */
    private int f3949b;

    /* renamed from: e, reason: collision with root package name */
    private Handler f3952e;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3950c = true;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3951d = true;

    /* renamed from: f, reason: collision with root package name */
    private final p f3953f = new p(this);

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f3954g = new Runnable() { // from class: androidx.lifecycle.w
        @Override // java.lang.Runnable
        public final void run() {
            x.i(x.this);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final y.a f3955h = new d();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3956a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            aa.k.f(activity, "activity");
            aa.k.f(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final o a() {
            return x.f3947j;
        }

        public final void b(Context context) {
            aa.k.f(context, "context");
            x.f3947j.h(context);
        }
    }

    public static final class c extends e {

        public static final class a extends e {
            final /* synthetic */ x this$0;

            a(x xVar) {
                this.this$0 = xVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                aa.k.f(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                aa.k.f(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            aa.k.f(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                y.f3958b.b(activity).f(x.this.f3955h);
            }
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            aa.k.f(activity, "activity");
            x.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            aa.k.f(activity, "activity");
            a.a(activity, new a(x.this));
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            aa.k.f(activity, "activity");
            x.this.g();
        }
    }

    public static final class d implements y.a {
        d() {
        }

        @Override // androidx.lifecycle.y.a
        public void a() {
        }

        @Override // androidx.lifecycle.y.a
        public void onResume() {
            x.this.e();
        }

        @Override // androidx.lifecycle.y.a
        public void onStart() {
            x.this.f();
        }
    }

    private x() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(x xVar) {
        aa.k.f(xVar, "this$0");
        xVar.j();
        xVar.k();
    }

    public static final o l() {
        return f3946i.a();
    }

    public final void d() {
        int i10 = this.f3949b - 1;
        this.f3949b = i10;
        if (i10 == 0) {
            Handler handler = this.f3952e;
            aa.k.c(handler);
            handler.postDelayed(this.f3954g, 700L);
        }
    }

    public final void e() {
        int i10 = this.f3949b + 1;
        this.f3949b = i10;
        if (i10 == 1) {
            if (this.f3950c) {
                this.f3953f.h(i.a.ON_RESUME);
                this.f3950c = false;
            } else {
                Handler handler = this.f3952e;
                aa.k.c(handler);
                handler.removeCallbacks(this.f3954g);
            }
        }
    }

    public final void f() {
        int i10 = this.f3948a + 1;
        this.f3948a = i10;
        if (i10 == 1 && this.f3951d) {
            this.f3953f.h(i.a.ON_START);
            this.f3951d = false;
        }
    }

    public final void g() {
        this.f3948a--;
        k();
    }

    @Override // androidx.lifecycle.o
    public i getLifecycle() {
        return this.f3953f;
    }

    public final void h(Context context) {
        aa.k.f(context, "context");
        this.f3952e = new Handler();
        this.f3953f.h(i.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        aa.k.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f3949b == 0) {
            this.f3950c = true;
            this.f3953f.h(i.a.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f3948a == 0 && this.f3950c) {
            this.f3953f.h(i.a.ON_STOP);
            this.f3951d = true;
        }
    }
}
