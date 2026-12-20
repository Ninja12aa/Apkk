package com.onesignal.core.activities;

import H9.g;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.S;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.r;
import com.citymarket.nuevaapp.R;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.NotImplementedError;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.i;
import p079f.j;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.Lambda;
import p238p0.C3144a;
import p316te.C3279g;
import p316te.G;
import p316te.X;
import p363we.C3327g;
import p363we.C3340u;
import p363we.C3341v;
import p363we.H;
import p379xe.l;
import p395ye.s;

/* JADX INFO: compiled from: PermissionsActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/core/activities/PermissionsActivity;", "Lf/j;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PermissionsActivity extends j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f25754v = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final T f25755u = new T(J.f31221a.b(g.class), new e(this), new d(this), new f(null, this));

    /* JADX INFO: compiled from: PermissionsActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.core.activities.PermissionsActivity$onCreate$1", f = "PermissionsActivity.kt", l = {37}, m = "invokeSuspend")
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25756a;

        /* JADX INFO: renamed from: com.onesignal.core.activities.PermissionsActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PermissionsActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "shouldFinish", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @p077ed.e(c = "com.onesignal.core.activities.PermissionsActivity$onCreate$1$1", f = "PermissionsActivity.kt", l = {}, m = "invokeSuspend")
        public static final class C0297a extends i implements Function2<Boolean, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f25758a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PermissionsActivity f25759b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0297a(PermissionsActivity permissionsActivity, p045cd.b<? super C0297a> bVar) {
                super(2, bVar);
                this.f25759b = permissionsActivity;
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
                C0297a c0297a = new C0297a(this.f25759b, bVar);
                c0297a.f25758a = ((Boolean) obj).booleanValue();
                return c0297a;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(Boolean bool, p045cd.b<? super Unit> bVar) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((C0297a) create(bool2, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                q.b(obj);
                if (this.f25758a) {
                    int i10 = PermissionsActivity.f25754v;
                    PermissionsActivity permissionsActivity = this.f25759b;
                    permissionsActivity.finish();
                    permissionsActivity.overridePendingTransition(R.anim.onesignal_fade_in, R.anim.onesignal_fade_out);
                }
                return Unit.f31176a;
            }
        }

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return PermissionsActivity.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25756a;
            if (i10 == 0) {
                q.b(obj);
                int i11 = PermissionsActivity.f25754v;
                PermissionsActivity permissionsActivity = PermissionsActivity.this;
                H h10 = permissionsActivity.s().f2849e;
                C0297a c0297a = new C0297a(permissionsActivity, null);
                this.f25756a = 1;
                int i12 = C3341v.f37107a;
                Object objCollect = C3327g.a(new l(new C3340u(c0297a, null), h10, null, 0, null, 28, null), 0).collect(p379xe.q.f37574a, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = Unit.f31176a;
                }
                if (objCollect != coroutineSingletons) {
                    objCollect = Unit.f31176a;
                }
                if (objCollect == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: PermissionsActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.core.activities.PermissionsActivity$onCreate$2", f = "PermissionsActivity.kt", l = {54}, m = "invokeSuspend")
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25760a;

        public b(p045cd.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return PermissionsActivity.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25760a;
            if (i10 == 0) {
                q.b(obj);
                int i11 = PermissionsActivity.f25754v;
                PermissionsActivity permissionsActivity = PermissionsActivity.this;
                if (permissionsActivity.s().f2851g == null) {
                    Bundle extras = permissionsActivity.getIntent().getExtras();
                    this.f25760a = 1;
                    if (PermissionsActivity.g(permissionsActivity, extras, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: PermissionsActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.core.activities.PermissionsActivity$onNewIntent$1", f = "PermissionsActivity.kt", l = {62}, m = "invokeSuspend")
    public static final class c extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25762a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Intent f25764c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Intent intent, p045cd.b<? super c> bVar) {
            super(2, bVar);
            this.f25764c = intent;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return PermissionsActivity.this.new c(this.f25764c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25762a;
            if (i10 == 0) {
                q.b(obj);
                Bundle extras = this.f25764c.getExtras();
                this.f25762a = 1;
                if (PermissionsActivity.g(PermissionsActivity.this, extras, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/Q;", "VM", "Landroidx/lifecycle/U$c;", "invoke", "()Landroidx/lifecycle/U$c;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function0<U.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f25765a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(j jVar) {
            super(0);
            this.f25765a = jVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final U.c invoke() {
            U.c defaultViewModelProviderFactory = this.f25765a.getDefaultViewModelProviderFactory();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/Q;", "VM", "Landroidx/lifecycle/V;", "invoke", "()Landroidx/lifecycle/V;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class e extends Lambda implements Function0<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f25766a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(j jVar) {
            super(0);
            this.f25766a = jVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final V invoke() {
            V viewModelStore = this.f25766a.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/Q;", "VM", "Ld1/a;", "invoke", "()Ld1/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class f extends Lambda implements Function0<p049d1.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f25767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ j f25768b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, j jVar) {
            super(0);
            this.f25767a = function0;
            this.f25768b = jVar;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p049d1.a invoke() {
            p049d1.a aVar;
            Function0 function0 = this.f25767a;
            if (function0 != null && (aVar = (p049d1.a) function0.invoke()) != null) {
                return aVar;
            }
            p049d1.a defaultViewModelCreationExtras = this.f25768b.getDefaultViewModelCreationExtras();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object g(PermissionsActivity permissionsActivity, Bundle bundle, p077ed.c cVar) {
        p199m9.a aVar;
        PermissionsActivity permissionsActivity2;
        String str;
        permissionsActivity.getClass();
        if (cVar instanceof p199m9.a) {
            aVar = (p199m9.a) cVar;
            int i10 = aVar.f33400e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f33400e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new p199m9.a(permissionsActivity, cVar);
            }
        } else {
            aVar = new p199m9.a(permissionsActivity, cVar);
        }
        Object objD = aVar.f33398c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f33400e;
        if (i11 == 0) {
            q.b(objD);
            if (bundle != null) {
                String string = bundle.getString("INTENT_EXTRA_CALLBACK_CLASS");
                try {
                    Class.forName(string);
                    String string2 = bundle.getString("INTENT_EXTRA_PERMISSION_TYPE");
                    String string3 = bundle.getString("INTENT_EXTRA_ANDROID_PERMISSION_STRING");
                    g gVarS = permissionsActivity.s();
                    aVar.f33396a = permissionsActivity;
                    aVar.f33397b = string3;
                    aVar.f33400e = 1;
                    objD = gVarS.d(permissionsActivity, string2, string3, aVar);
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    permissionsActivity2 = permissionsActivity;
                    str = string3;
                } catch (ClassNotFoundException unused) {
                    throw new RuntimeException(B.l.k("Could not find callback class for PermissionActivity: ", string));
                }
            }
            return Unit.f31176a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = aVar.f33397b;
        permissionsActivity2 = aVar.f33396a;
        q.b(objD);
        if (!((Boolean) objD).booleanValue()) {
            permissionsActivity2.finish();
            permissionsActivity2.overridePendingTransition(R.anim.onesignal_fade_in, R.anim.onesignal_fade_out);
        } else if (str != null) {
            p363we.V v10 = permissionsActivity2.s().f2850f;
            if (!((Boolean) v10.getValue()).booleanValue()) {
                v10.k(null, Boolean.TRUE);
                ((I9.g) permissionsActivity2.s().f2846b.getValue()).f3123d = C3144a.f(permissionsActivity2, str);
                C3144a.e(permissionsActivity2, new String[]{str}, 2);
            }
        }
        return Unit.f31176a;
    }

    @Override // p079f.j, p238p0.ActivityC3155l, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras() == null) {
            finish();
            overridePendingTransition(R.anim.onesignal_fade_in, R.anim.onesignal_fade_out);
        } else {
            C3279g.e(r.a(this), null, null, new a(null), 3);
            C3279g.e(r.a(this), null, null, new b(null), 3);
        }
    }

    @Override // p079f.j, android.app.Activity
    public final void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        C3279g.e(r.a(this), null, null, new c(intent, null), 3);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        s().f2850f.k(null, Boolean.FALSE);
    }

    @Override // p079f.j, android.app.Activity
    public final void onRequestPermissionsResult(int i10, @NotNull String[] permissions, @NotNull int[] grantResults) {
        p065e1.a aVar;
        CoroutineContext coroutineContextD1;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i10, permissions, grantResults);
        if (i10 == 2) {
            boolean zF = permissions.length != 0 ? C3144a.f(this, permissions[0]) : false;
            g gVarS = s();
            gVarS.getClass();
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            gVarS.f2850f.k(null, Boolean.FALSE);
            p065e1.d dVar = S.f15275a;
            Intrinsics.checkNotNullParameter(gVarS, "<this>");
            synchronized (S.f15275a) {
                aVar = (p065e1.a) gVarS.b("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
                if (aVar == null) {
                    try {
                        Ae.b bVar = X.f36277a;
                        coroutineContextD1 = s.f38119a.d1();
                    } catch (NotImplementedError unused) {
                        coroutineContextD1 = EmptyCoroutineContext.f31215a;
                    } catch (IllegalStateException unused2) {
                        coroutineContextD1 = EmptyCoroutineContext.f31215a;
                    }
                    p065e1.a closeable = new p065e1.a(coroutineContextD1.k(C3279g.c()));
                    Intrinsics.checkNotNullParameter("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", Constants.KEY);
                    Intrinsics.checkNotNullParameter(closeable, "closeable");
                    p065e1.e eVar = gVarS.f15274a;
                    if (eVar != null) {
                        eVar.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", closeable);
                    }
                    aVar = closeable;
                }
            }
            C3279g.e(aVar, null, null, new H9.i(grantResults, gVarS, permissions, zF, null), 3);
        }
    }

    public final g s() {
        return (g) this.f25755u.getValue();
    }
}
