package com.emarsys.core.activity;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.datastore.preferences.protobuf.C1443e;
import io.flutter.Build;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p083f3.d;
import p098g3.k;
import p161k2.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.G;
import p316te.H;
import p316te.N0;
import p316te.X;

/* JADX INFO: renamed from: com.emarsys.core.activity.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ActivityLifecycleWatchdog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/emarsys/core/activity/ActivityLifecycleWatchdog;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "activityLifecycleActionRegistry", "Lcom/emarsys/core/activity/ActivityLifecycleActionRegistry;", "<init>", "(Lcom/emarsys/core/activity/ActivityLifecycleActionRegistry;)V", "getActivityLifecycleActionRegistry", "()Lcom/emarsys/core/activity/ActivityLifecycleActionRegistry;", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ActivityLifecycleWatchdog implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ActivityLifecycleActionRegistry f16965a;

    /* JADX INFO: renamed from: com.emarsys.core.activity.b$a */
    /* JADX INFO: compiled from: ActivityLifecycleWatchdog.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.emarsys.core.activity.ActivityLifecycleWatchdog$1", f = "ActivityLifecycleWatchdog.kt", l = {Build.API_LEVELS.API_23}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16967b;

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = ActivityLifecycleWatchdog.this.new a(bVar);
            aVar.f16967b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            G g10 = (G) this.f16967b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16966a;
            if (i10 == 0) {
                q.b(obj);
                this.f16967b = g10;
                this.f16966a = 1;
                obj = h.a(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            Activity activity = (Activity) obj;
            if (activity != null) {
                ActivityLifecycleWatchdog activityLifecycleWatchdog = ActivityLifecycleWatchdog.this;
                activityLifecycleWatchdog.onActivityCreated(activity, null);
                activityLifecycleWatchdog.onActivityResumed(activity);
            } else {
                d.a aVar = d.f27256h;
                k kVar = new k(g10.getClass(), "ActivityLifecycleWatchdog#init", C1443e.r("activity", "null"), null, 8, null);
                aVar.getClass();
                d.a.b(kVar);
            }
            return Unit.f31176a;
        }
    }

    public ActivityLifecycleWatchdog(@NotNull ActivityLifecycleActionRegistry activityLifecycleActionRegistry) {
        Intrinsics.checkNotNullParameter(activityLifecycleActionRegistry, "activityLifecycleActionRegistry");
        this.f16965a = activityLifecycleActionRegistry;
        Ae.b bVar = X.f36277a;
        N0 n0C = C3279g.c();
        bVar.getClass();
        C3279g.e(H.a(CoroutineContext.Element.a.c(n0C, bVar)), null, null, new a(null), 3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f16965a.a(activity, C2979o.c(ActivityLifecycleAction.ActivityLifecycle.CREATE));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f16965a.a(activity, C2979o.c(ActivityLifecycleAction.ActivityLifecycle.RESUME));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
