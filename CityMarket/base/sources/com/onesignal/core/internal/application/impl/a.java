package com.onesignal.core.internal.application.impl;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.N;
import com.onesignal.core.internal.application.AppEntryAction;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p231o9.h;

/* JADX INFO: compiled from: ApplicationService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/onesignal/core/internal/application/impl/a;", "Ln9/e;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "<init>", "()V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p215n9.e, Application.ActivityLifecycleCallbacks, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final C0298a f25769m = new C0298a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public static volatile a f25770n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p215n9.c> f25771a = new p104g9.b<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p215n9.d> f25772b = new p104g9.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p104g9.b<h> f25773c = new p104g9.b<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public AppEntryAction f25774d = AppEntryAction.APP_CLOSE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Context f25775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Activity f25776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Set<Activity> f25780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final b f25782l;

    /* JADX INFO: renamed from: com.onesignal.core.internal.application.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApplicationService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onesignal/core/internal/application/impl/a$a;", "", "<init>", "()V", "Lcom/onesignal/core/internal/application/impl/a;", "sharedInstance", "Lcom/onesignal/core/internal/application/impl/a;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0298a {
        private C0298a() {
        }

        public /* synthetic */ C0298a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ApplicationService.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/onesignal/core/internal/application/impl/a$b", "Landroid/content/ComponentCallbacks;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b implements ComponentCallbacks {
        public b() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(@NotNull Configuration newConfig) {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            a aVar = a.this;
            Activity activity = aVar.f25776f;
            if (activity != null) {
                AndroidUtils.f25600a.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).configChanges & 128) != 0) {
                        int i10 = newConfig.orientation;
                        Activity activity2 = aVar.f25776f;
                        Intrinsics.c(activity2);
                        if (i10 == 1) {
                            S9.a.b("ApplicationService.onOrientationChanged: Configuration Orientation Change: PORTRAIT (" + i10 + ") on activity: " + activity2);
                        } else if (i10 == 2) {
                            S9.a.b("ApplicationService.onOrientationChanged: Configuration Orientation Change: LANDSCAPE (" + i10 + ") on activity: " + activity2);
                        }
                        aVar.m();
                        p104g9.b<p215n9.c> bVar = aVar.f25771a;
                        bVar.a(new p231o9.b(activity2));
                        bVar.a(new p231o9.c(activity2));
                        activity2.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(aVar);
                        aVar.l();
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    e10.printStackTrace();
                }
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }

    /* JADX INFO: compiled from: ApplicationService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln9/c;", "it", "", "invoke", "(Ln9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<p215n9.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f25784a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Activity activity) {
            super(1);
            this.f25784a = activity;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p215n9.c cVar) {
            p215n9.c it = cVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.a(this.f25784a);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ApplicationService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln9/d;", "it", "", "invoke", "(Ln9/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<p215n9.d, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f25785a = new d();

        public d() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p215n9.d dVar) {
            p215n9.d it = dVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.L(false);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ApplicationService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln9/d;", "it", "", "invoke", "(Ln9/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<p215n9.d, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f25786a = new e();

        public e() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p215n9.d dVar) {
            p215n9.d it = dVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.u();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ApplicationService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln9/c;", "it", "", "invoke", "(Ln9/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<p215n9.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f25787a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Activity activity) {
            super(1);
            this.f25787a = activity;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p215n9.c cVar) {
            p215n9.c it = cVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.onActivityStopped(this.f25787a);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ApplicationService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo9/h;", "it", "", "invoke", "(Lo9/h;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<h, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f25788a = new g();

        public g() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(h hVar) {
            h it = hVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.a();
            return Unit.f31176a;
        }
    }

    public a() {
        Set<Activity> setSynchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.f25780j = setSynchronizedSet;
        this.f25782l = new b();
    }

    @Override // p215n9.e
    public final boolean a() {
        return this.f25774d.isAppOpen() || this.f25774d.isNotificationClick();
    }

    @Override // p215n9.e
    public final void b(@NotNull AppEntryAction appEntryAction) {
        Intrinsics.checkNotNullParameter(appEntryAction, "<set-?>");
        this.f25774d = appEntryAction;
    }

    @Override // p215n9.e
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final AppEntryAction getF25774d() {
        return this.f25774d;
    }

    @Override // p215n9.e
    public final void d(@NotNull p215n9.d handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f25772b.q(handler);
        if (this.f25776f != null) {
            handler.L(true);
        }
    }

    @Override // p215n9.e
    public final void e(@NotNull p215n9.c handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f25771a.t(handler);
    }

    @Override // p215n9.e
    @NotNull
    public final Context f() {
        Context context = this.f25775e;
        Intrinsics.c(context);
        return context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p215n9.e
    @Nullable
    public final Object g(@NotNull p077ed.c cVar) {
        p231o9.d dVar;
        if (cVar instanceof p231o9.d) {
            dVar = (p231o9.d) cVar;
            int i10 = dVar.f33975c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f33975c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new p231o9.d(this, cVar);
            }
        } else {
            dVar = new p231o9.d(this, cVar);
        }
        Object obj = dVar.f33973a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f33975c;
        if (i11 == 0) {
            q.b(obj);
            Activity activity = this.f25776f;
            if (activity == null) {
                return Boolean.FALSE;
            }
            N n10 = new N();
            p163k4.b runnable = new p163k4.b(n10, 8);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            Objects.toString(runnable);
            activity.getWindow().getDecorView().post(new K3.b(12, this, runnable, this));
            dVar.f33975c = 1;
            if (n10.f25664a.B(dVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Boolean.TRUE;
    }

    @Override // p215n9.e
    public final void h(@NotNull p215n9.d handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f25772b.t(handler);
    }

    @Override // p215n9.e
    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Activity getF25776f() {
        return this.f25776f;
    }

    @Override // p215n9.e
    public final void j(@NotNull p215n9.c handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f25771a.q(handler);
        Activity activity = this.f25776f;
        if (activity != null) {
            handler.a(activity);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[Catch: NoClassDefFoundError -> 0x00ed, TryCatch #0 {NoClassDefFoundError -> 0x00ed, blocks: (B:37:0x008d, B:39:0x0091, B:41:0x00b0, B:43:0x00b6, B:45:0x00ba), top: B:64:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0 A[Catch: NoClassDefFoundError -> 0x00ed, TryCatch #0 {NoClassDefFoundError -> 0x00ed, blocks: (B:37:0x008d, B:39:0x0091, B:41:0x00b0, B:43:0x00b6, B:45:0x00ba), top: B:64:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:64:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0087 -> B:22:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p215n9.e
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object k(@org.jetbrains.annotations.NotNull p077ed.c r13) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.application.impl.a.k(ed.c):java.lang.Object");
    }

    public final void l() {
        if (!(!a() || this.f25777g)) {
            S9.a.b("ApplicationService.handleFocus: application never lost focus");
            return;
        }
        S9.a.b("ApplicationService.handleFocus: application is now in focus, nextResumeIsFirstActivity=" + this.f25777g);
        this.f25777g = false;
        if (this.f25774d != AppEntryAction.NOTIFICATION_CLICK) {
            b(AppEntryAction.APP_OPEN);
        }
        this.f25772b.a(d.f25785a);
    }

    public final void m() {
        if (!a()) {
            S9.a.b("ApplicationService.handleLostFocus: application already out of focus");
            return;
        }
        S9.a.b("ApplicationService.handleLostFocus: application is now out of focus");
        b(AppEntryAction.APP_CLOSE);
        this.f25772b.a(e.f25786a);
    }

    public final void n(@Nullable Activity activity) {
        this.f25776f = activity;
        S9.a.b("ApplicationService: current activity=" + this.f25776f);
        if (activity != null) {
            this.f25771a.a(new c(activity));
            try {
                activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this);
            } catch (RuntimeException e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void o(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z10 = this.f25781k;
        this.f25775e = context;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        Intrinsics.checkNotNullParameter(application, "application");
        if (!this.f25781k) {
            this.f25781k = true;
            if (this.f25775e == null) {
                this.f25775e = application;
            }
            application.registerActivityLifecycleCallbacks(this);
            application.registerComponentCallbacks(this.f25782l);
        }
        if (!z10) {
            boolean z11 = context instanceof Activity;
            boolean z12 = this.f25776f == null;
            if (!z12 || z11) {
                b(AppEntryAction.APP_OPEN);
                if (z12 && z11) {
                    Activity activity = (Activity) context;
                    n(activity);
                    this.f25780j.add(activity);
                    this.f25778h = 1;
                    this.f25777g = false;
                }
            } else {
                this.f25777g = true;
                b(AppEntryAction.APP_CLOSE);
            }
        }
        S9.a.b("ApplicationService.init: entryState=" + this.f25774d);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        S9.a.b("ApplicationService.onActivityCreated(" + this.f25778h + ',' + this.f25774d + "): " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        S9.a.b("ApplicationService.onActivityDestroyed(" + this.f25778h + ',' + this.f25774d + "): " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        S9.a.b("ApplicationService.onActivityPaused(" + this.f25778h + ',' + this.f25774d + "): " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        S9.a.b("ApplicationService.onActivityResumed(" + this.f25778h + ',' + this.f25774d + "): " + activity);
        if (activity instanceof p215n9.f) {
            return;
        }
        if (!Intrinsics.a(this.f25776f, activity)) {
            n(activity);
        }
        if ((!a() || this.f25777g) && !this.f25779i) {
            Set<Activity> set = this.f25780j;
            set.clear();
            set.add(activity);
            this.f25778h = 1;
            l();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity p10, @NotNull Bundle p11) {
        Intrinsics.checkNotNullParameter(p10, "p0");
        Intrinsics.checkNotNullParameter(p11, "p1");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        S9.a.b("ApplicationService.onActivityStarted(" + this.f25778h + ',' + this.f25774d + "): " + activity);
        boolean zA = Intrinsics.a(this.f25776f, activity);
        Set<Activity> set = this.f25780j;
        if (zA && set.contains(activity)) {
            return;
        }
        boolean z10 = activity instanceof p215n9.f;
        boolean z11 = this.f25779i;
        if (!z10 && this.f25776f == null && !z11) {
            this.f25777g = true;
        }
        if (!z10 && !Intrinsics.a(this.f25776f, activity)) {
            n(activity);
        }
        boolean zAdd = set.add(activity);
        if (!z10 && ((!a() || this.f25777g) && !this.f25779i)) {
            set.clear();
            set.add(activity);
            this.f25778h = 1;
            l();
            return;
        }
        if (!z10 && z11) {
            this.f25779i = false;
        } else if (zAdd) {
            this.f25778h++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Activity activity2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        S9.a.b("ApplicationService.onActivityStopped(" + this.f25778h + ',' + this.f25774d + "): " + activity);
        boolean z10 = activity instanceof p215n9.f;
        if (!z10) {
            this.f25779i = activity.isChangingConfigurations();
        }
        if (z10 || !this.f25779i) {
            if (this.f25780j.remove(activity)) {
                int i10 = this.f25778h - 1;
                this.f25778h = i10;
                if (i10 <= 0) {
                    this.f25778h = 0;
                    if (!z10 || (activity2 = this.f25776f) != null) {
                        n(null);
                        m();
                    } else if (z10 && activity2 == null && this.f25774d == AppEntryAction.NOTIFICATION_CLICK) {
                        b(AppEntryAction.APP_CLOSE);
                    }
                } else if (z10 && this.f25776f == null && this.f25774d == AppEntryAction.NOTIFICATION_CLICK) {
                    b(AppEntryAction.APP_CLOSE);
                }
            } else if (z10) {
                b(AppEntryAction.APP_CLOSE);
            }
        }
        this.f25771a.a(new f(activity));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f25773c.a(g.f25788a);
    }
}
