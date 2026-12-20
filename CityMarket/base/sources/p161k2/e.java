package p161k2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.emarsys.EmarsysSdkInitializer;
import java.lang.ref.WeakReference;
import kotlin.q;
import p045cd.b;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.G;
import p316te.InterfaceC3301r0;
import p316te.L0;
import p316te.P;
import p363we.V;

/* JADX INFO: compiled from: EmarsysSdkInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"com/emarsys/EmarsysSdkInitializer$create$1", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmarsysSdkInitializer f31022a;

    /* JADX INFO: compiled from: EmarsysSdkInitializer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @p077ed.e(c = "com.emarsys.EmarsysSdkInitializer$create$1$onActivityResumed$1", f = "EmarsysSdkInitializer.kt", l = {46}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<G, b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Activity f31024b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity, b<? super a> bVar) {
            super(2, bVar);
            this.f31024b = activity;
        }

        @Override // p077ed.a
        public final b<Unit> create(Object obj, b<?> bVar) {
            return new a(this.f31024b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f31023a;
            if (i10 == 0) {
                q.b(obj);
                this.f31023a = 1;
                if (P.a(500L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            h.f31028a.k(null, new WeakReference(this.f31024b));
            return Unit.f31176a;
        }
    }

    public e(EmarsysSdkInitializer emarsysSdkInitializer) {
        this.f31022a = emarsysSdkInitializer;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        h.f31028a.setValue(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        V v10 = h.f31028a;
        if (Intrinsics.a(activity, v10.getValue())) {
            v10.setValue(null);
            L0 l9 = this.f31022a.f16959b;
            if (l9 != null) {
                InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                l9.b(null);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        V v10 = h.f31028a;
        if (Intrinsics.a(activity, v10.getValue())) {
            v10.setValue(null);
            L0 l9 = this.f31022a.f16959b;
            if (l9 != null) {
                InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                l9.b(null);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        EmarsysSdkInitializer emarsysSdkInitializer = this.f31022a;
        emarsysSdkInitializer.f16959b = C3279g.e(emarsysSdkInitializer.f16958a, null, null, new a(activity, null), 3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        V v10 = h.f31028a;
        if (Intrinsics.a(activity, v10.getValue())) {
            v10.setValue(null);
            L0 l9 = this.f31022a.f16959b;
            if (l9 != null) {
                InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                l9.b(null);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        h.f31028a.setValue(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        V v10 = h.f31028a;
        if (Intrinsics.a(activity, v10.getValue())) {
            v10.setValue(null);
            L0 l9 = this.f31022a.f16959b;
            if (l9 != null) {
                InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                l9.b(null);
            }
        }
    }
}
