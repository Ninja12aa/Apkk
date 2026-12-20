package com.onesignal.notifications.internal.ingress;

import N1.o;
import androidx.work.DirectExecutor;
import androidx.work.n;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3289l;
import p316te.G;
import p316te.InterfaceC3285j;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Landroidx/work/n$b$c;", "<anonymous>", "(Lte/G;)Landroidx/work/n$b$c;"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.notifications.internal.ingress.NotificationIngress$scheduleDrainDurably$2", f = "NotificationIngress.kt", l = {471}, m = "invokeSuspend")
public final class h extends p077ed.i implements Function2<G, p045cd.b<? super n.b.c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f25950b;

    /* JADX INFO: compiled from: ListenableFuture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"R", "", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3285j f25951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f25952b;

        public a(InterfaceC3285j interfaceC3285j, ListenableFuture listenableFuture) {
            this.f25951a = interfaceC3285j;
            this.f25952b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC3285j interfaceC3285j = this.f25951a;
            try {
                Result.a aVar = Result.f10350b;
                interfaceC3285j.resumeWith(this.f25952b.get());
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    cause = th;
                }
                if (th instanceof CancellationException) {
                    interfaceC3285j.s(cause);
                } else {
                    Result.a aVar2 = Result.f10350b;
                    interfaceC3285j.resumeWith(q.a(cause));
                }
            }
        }
    }

    /* JADX INFO: compiled from: ListenableFuture.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "", "it", "", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f25953a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ListenableFuture listenableFuture) {
            super(1);
            this.f25953a = listenableFuture;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th) {
            this.f25953a.cancel(false);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar, p045cd.b<? super h> bVar) {
        super(2, bVar);
        this.f25950b = nVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new h(this.f25950b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super n.b.c> bVar) {
        return ((h) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f25949a;
        if (i10 == 0) {
            q.b(obj);
            androidx.work.impl.utils.futures.b<n.b.c> result = ((o) this.f25950b).f4937d;
            Intrinsics.checkNotNullExpressionValue(result, "result");
            if (result.isDone()) {
                try {
                    obj = result.get();
                } catch (ExecutionException e10) {
                    Throwable cause = e10.getCause();
                    if (cause == null) {
                        throw e10;
                    }
                    throw cause;
                }
            } else {
                this.f25949a = 1;
                C3289l c3289l = new C3289l(p061dd.a.b(this), 1);
                c3289l.t();
                result.c(new a(c3289l, result), DirectExecutor.INSTANCE);
                c3289l.w(new b(result));
                obj = c3289l.r();
                if (obj == coroutineSingletons) {
                    Intrinsics.checkNotNullParameter(this, "frame");
                }
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        Intrinsics.checkNotNullExpressionValue(obj, "result.await()");
        return obj;
    }
}
