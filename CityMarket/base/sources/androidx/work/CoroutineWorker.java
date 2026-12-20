package androidx.work;

import F.E;
import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3305t0;
import p316te.G;
import p316te.H;
import p316te.J;
import p316te.X;
import p395ye.C3391d;

/* JADX INFO: compiled from: CoroutineWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/k;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime-ktx_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class CoroutineWorker extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C3305t0 f16016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final androidx.work.impl.utils.futures.b<k.a> f16017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Ae.b f16018h;

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 7, 1})
    @p077ed.e(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {134}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j f16019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ j<e> f16021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ CoroutineWorker f16022d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j<e> jVar, CoroutineWorker coroutineWorker, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f16021c = jVar;
            this.f16022d = coroutineWorker;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return new a(this.f16021c, this.f16022d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16020b;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f16019a = this.f16021c;
                this.f16020b = 1;
                this.f16022d.getClass();
                throw new IllegalStateException("Not implemented");
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j jVar = this.f16019a;
            kotlin.q.b(obj);
            jVar.f16160b.k((R) obj);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 7, 1})
    @p077ed.e(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
    public static final class b extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16023a;

        public b(p045cd.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return CoroutineWorker.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16023a;
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            try {
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    this.f16023a = 1;
                    obj = coroutineWorker.a(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                coroutineWorker.f16017g.k((k.a) obj);
            } catch (Throwable th) {
                coroutineWorker.f16017g.l(th);
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f16016f = J.a();
        androidx.work.impl.utils.futures.b<k.a> bVarJ = androidx.work.impl.utils.futures.b.j();
        Intrinsics.checkNotNullExpressionValue(bVarJ, "create()");
        this.f16017g = bVarJ;
        bVarJ.c(new E(this, 13), ((X1.b) getTaskExecutor()).f9327a);
        this.f16018h = X.f36277a;
    }

    @Nullable
    public abstract Object a(@NotNull p077ed.c cVar);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.work.k
    @NotNull
    public final ListenableFuture<e> getForegroundInfoAsync() {
        C3305t0 c3305t0A = J.a();
        Ae.b bVar = this.f16018h;
        bVar.getClass();
        C3391d c3391dA = H.a(CoroutineContext.Element.a.c(c3305t0A, bVar));
        j jVar = new j(c3305t0A, null, 2, 0 == true ? 1 : 0);
        C3279g.e(c3391dA, null, null, new a(jVar, this, null), 3);
        return jVar;
    }

    @Override // androidx.work.k
    public final void onStopped() {
        super.onStopped();
        this.f16017g.cancel(false);
    }

    @Override // androidx.work.k
    @NotNull
    public final ListenableFuture<k.a> startWork() {
        C3305t0 c3305t0 = this.f16016f;
        Ae.b bVar = this.f16018h;
        bVar.getClass();
        C3279g.e(H.a(CoroutineContext.Element.a.c(c3305t0, bVar)), null, null, new b(null), 3);
        return this.f16017g;
    }
}
