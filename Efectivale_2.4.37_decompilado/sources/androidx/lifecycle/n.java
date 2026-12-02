package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.e;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n implements LifecycleOwner {

    /* renamed from: l, reason: collision with root package name */
    public static final b f3805l = new b(null);

    /* renamed from: m, reason: collision with root package name */
    private static final n f3806m = new n();

    /* renamed from: b, reason: collision with root package name */
    private int f3807b;

    /* renamed from: e, reason: collision with root package name */
    private int f3808e;

    /* renamed from: h, reason: collision with root package name */
    private Handler f3811h;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3809f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3810g = true;

    /* renamed from: i, reason: collision with root package name */
    private final h f3812i = new h(this);

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f3813j = new Runnable() { // from class: androidx.lifecycle.m
        @Override // java.lang.Runnable
        public final void run() {
            n.i(n.this);
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private final ReportFragment.ActivityInitializationListener f3814k = new d();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3815a = new a();

        private a() {
        }

        @JvmStatic
        @DoNotInline
        public static final void a(@NotNull Activity activity, @NotNull Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            s5.h.f(activity, "activity");
            s5.h.f(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        public final LifecycleOwner a() {
            return n.f3806m;
        }

        public final void b(Context context) {
            s5.h.f(context, "context");
            n.f3806m.h(context);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c extends androidx.lifecycle.d {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a extends androidx.lifecycle.d {
            final /* synthetic */ n this$0;

            a(n nVar) {
                this.this$0 = nVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(@NotNull Activity activity) {
                s5.h.f(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(@NotNull Activity activity) {
                s5.h.f(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            s5.h.f(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                ReportFragment.f3751e.b(activity).f(n.this.f3814k);
            }
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity activity) {
            s5.h.f(activity, "activity");
            n.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        @RequiresApi
        public void onActivityPreCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            s5.h.f(activity, "activity");
            a.a(activity, new a(n.this));
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity activity) {
            s5.h.f(activity, "activity");
            n.this.g();
        }
    }

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(n nVar) {
        s5.h.f(nVar, "this$0");
        nVar.j();
        nVar.k();
    }

    public final void d() {
        int i6 = this.f3808e - 1;
        this.f3808e = i6;
        if (i6 == 0) {
            Handler handler = this.f3811h;
            s5.h.c(handler);
            handler.postDelayed(this.f3813j, 700L);
        }
    }

    public final void e() {
        int i6 = this.f3808e + 1;
        this.f3808e = i6;
        if (i6 == 1) {
            if (this.f3809f) {
                this.f3812i.h(e.a.ON_RESUME);
                this.f3809f = false;
            } else {
                Handler handler = this.f3811h;
                s5.h.c(handler);
                handler.removeCallbacks(this.f3813j);
            }
        }
    }

    public final void f() {
        int i6 = this.f3807b + 1;
        this.f3807b = i6;
        if (i6 == 1 && this.f3810g) {
            this.f3812i.h(e.a.ON_START);
            this.f3810g = false;
        }
    }

    public final void g() {
        this.f3807b--;
        k();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public e getLifecycle() {
        return this.f3812i;
    }

    public final void h(Context context) {
        s5.h.f(context, "context");
        this.f3811h = new Handler();
        this.f3812i.h(e.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        s5.h.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f3808e == 0) {
            this.f3809f = true;
            this.f3812i.h(e.a.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f3807b == 0 && this.f3809f) {
            this.f3812i.h(e.a.ON_STOP);
            this.f3810g = true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d implements ReportFragment.ActivityInitializationListener {
        d() {
        }

        @Override // androidx.lifecycle.ReportFragment.ActivityInitializationListener
        public void a() {
            n.this.e();
        }

        @Override // androidx.lifecycle.ReportFragment.ActivityInitializationListener
        public void b() {
            n.this.f();
        }

        @Override // androidx.lifecycle.ReportFragment.ActivityInitializationListener
        public void c() {
        }
    }
}
