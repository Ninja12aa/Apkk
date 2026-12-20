package G;

import A.C0520e;
import A.C0521f;
import android.os.Handler;
import android.util.Log;
import java.util.concurrent.Executor;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.G;
import p316te.M;
import p316te.V0;

/* JADX INFO: compiled from: Threads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LG/y;", "", "Lte/G;", "cameraPipeScope", "cameraPipeDispatchScope", "Ljava/util/concurrent/Executor;", "blockingExecutor", "Lte/C;", "blockingDispatcher", "backgroundExecutor", "backgroundDispatcher", "lightweightExecutor", "lightweightDispatcher", "Lkotlin/Function0;", "Landroid/os/Handler;", "camera2Handler", "camera2Executor", "<init>", "(Lte/G;Lte/G;Ljava/util/concurrent/Executor;Lte/C;Ljava/util/concurrent/Executor;Lte/C;Ljava/util/concurrent/Executor;Lte/C;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G f2390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G f2391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Executor f2392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p316te.C f2393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Executor f2394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p316te.C f2395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Executor f2396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p316te.C f2397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f2398i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f2399j;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Threads.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.core.Threads$runBlockingCheckedOrNull$1", f = "Threads.kt", l = {85}, m = "invokeSuspend", v = 1)
    public static final class a<T> extends p077ed.i implements Function2<G, p045cd.b<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2400a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function1<p045cd.b<? super T>, Object> f2402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f2403d;

        /* JADX INFO: renamed from: G.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Threads.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @p077ed.e(c = "androidx.camera.camera2.pipe.core.Threads$runBlockingCheckedOrNull$1$1", f = "Threads.kt", l = {85}, m = "invokeSuspend", v = 1)
        public static final class C0031a extends p077ed.i implements Function2<G, p045cd.b<? super T>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2404a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M<T> f2405b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0031a(M<? extends T> m10, p045cd.b<? super C0031a> bVar) {
                super(2, bVar);
                this.f2405b = m10;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                return new C0031a(this.f2405b, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(G g10, Object obj) {
                return ((C0031a) create(g10, (p045cd.b) obj)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f2404a;
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    this.f2404a = 1;
                    obj = this.f2405b.E(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super p045cd.b<? super T>, ? extends Object> function1, long j10, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f2402c = function1;
            this.f2403d = j10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return y.this.new a(this.f2402c, this.f2403d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, Object obj) {
            return ((a) create(g10, (p045cd.b) obj)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2400a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                y yVar = y.this;
                C0031a c0031a = new C0031a(C3279g.d(yVar.f2391b, yVar.f2395f, null, new x(this.f2402c, null), 2), null);
                this.f2400a = 1;
                obj = V0.c(this.f2403d, c0031a, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return obj;
        }
    }

    public y(@NotNull G cameraPipeScope, @NotNull G cameraPipeDispatchScope, @NotNull Executor blockingExecutor, @NotNull p316te.C blockingDispatcher, @NotNull Executor backgroundExecutor, @NotNull p316te.C backgroundDispatcher, @NotNull Executor lightweightExecutor, @NotNull p316te.C lightweightDispatcher, @NotNull Function0<? extends Handler> camera2Handler, @NotNull Function0<? extends Executor> camera2Executor) {
        Intrinsics.checkNotNullParameter(cameraPipeScope, "cameraPipeScope");
        Intrinsics.checkNotNullParameter(cameraPipeDispatchScope, "cameraPipeDispatchScope");
        Intrinsics.checkNotNullParameter(blockingExecutor, "blockingExecutor");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(lightweightExecutor, "lightweightExecutor");
        Intrinsics.checkNotNullParameter(lightweightDispatcher, "lightweightDispatcher");
        Intrinsics.checkNotNullParameter(camera2Handler, "camera2Handler");
        Intrinsics.checkNotNullParameter(camera2Executor, "camera2Executor");
        this.f2390a = cameraPipeScope;
        this.f2391b = cameraPipeDispatchScope;
        this.f2392c = blockingExecutor;
        this.f2393d = blockingDispatcher;
        this.f2394e = backgroundExecutor;
        this.f2395f = backgroundDispatcher;
        this.f2396g = lightweightExecutor;
        this.f2397h = lightweightDispatcher;
        int i10 = 3;
        this.f2398i = kotlin.m.b(new C0520e(camera2Handler, i10));
        this.f2399j = kotlin.m.b(new C0521f(camera2Executor, i10));
    }

    @NotNull
    public final Handler a() {
        return (Handler) this.f2398i.getValue();
    }

    @Nullable
    public final <T> T b(long j10, @NotNull Function1<? super p045cd.b<? super T>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return (T) C3279g.g(this.f2393d, new a(block, j10, null));
        } catch (InterruptedException e10) {
            i.f2339a.getClass();
            if (i.f2341c) {
                Log.i("CXCP", "runBlockingCheckedOrNull cancelled by thread interruption", e10);
            }
            return null;
        }
    }
}
