package p240p2;

import M2.a;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p155jc.i;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p207n1.m;
import p316te.C3279g;
import p316te.H;
import p316te.X;

/* JADX INFO: compiled from: TransitionSafeCurrentActivityWatchdog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0014H\u0016J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u001c\u0010\u001c\u001a\u00020\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fH\u0016J\u001c\u0010\u001d\u001a\u00020\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/emarsys/core/activity/TransitionSafeCurrentActivityWatchdog;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lcom/emarsys/core/observer/Observer;", "Landroid/app/Activity;", "handler", "Lcom/emarsys/core/handler/SdkHandler;", "currentActivityProvider", "Lcom/emarsys/core/provider/Property;", "<init>", "(Lcom/emarsys/core/handler/SdkHandler;Lcom/emarsys/core/provider/Property;)V", "activityCallbacks", "", "Lkotlin/Function1;", "", "mCurrentActivity", "callback", "Ljava/lang/Runnable;", "onActivityCreated", "activity", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "register", "unregister", "notify", "value", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J2.b f34382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a<Activity> f34383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f34384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Activity f34385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final m f34386e;

    public b(@NotNull J2.b handler, @NotNull a<Activity> currentActivityProvider) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(currentActivityProvider, "currentActivityProvider");
        this.f34382a = handler;
        this.f34383b = currentActivityProvider;
        this.f34384c = new ArrayList();
        this.f34386e = new m(this, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Activity a() throws InterruptedException {
        Activity activity = this.f34385d;
        if (activity != null) {
            return activity;
        }
        I i10 = new I();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        i callback = new i(1, i10, countDownLatch);
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = this.f34384c;
        arrayList.add(callback);
        C3279g.e(H.a(X.f36277a), null, null, new a(this, callback, null), 3);
        countDownLatch.await();
        Intrinsics.checkNotNullParameter(callback, "callback");
        arrayList.remove(callback);
        T t10 = i10.f31220a;
        if (t10 != 0) {
            return (Activity) t10;
        }
        Intrinsics.l("result");
        throw null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34385d = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.a(activity, this.f34385d)) {
            this.f34385d = null;
            J2.b bVar = this.f34382a;
            bVar.getClass();
            m runnable = this.f34386e;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            bVar.f3395a.removeCallbacks(runnable);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.a(activity, this.f34385d)) {
            this.f34385d = null;
            J2.b bVar = this.f34382a;
            bVar.getClass();
            m runnable = this.f34386e;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            bVar.f3395a.removeCallbacks(runnable);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34385d = activity;
        J2.b bVar = this.f34382a;
        bVar.getClass();
        m runnable = this.f34386e;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        bVar.f3395a.postDelayed(runnable, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (Intrinsics.a(activity, this.f34385d)) {
            this.f34385d = null;
            J2.b bVar = this.f34382a;
            bVar.getClass();
            m runnable = this.f34386e;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            bVar.f3395a.removeCallbacks(runnable);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34385d = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.a(activity, this.f34385d)) {
            this.f34385d = null;
            J2.b bVar = this.f34382a;
            bVar.getClass();
            m runnable = this.f34386e;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            bVar.f3395a.removeCallbacks(runnable);
        }
    }
}
