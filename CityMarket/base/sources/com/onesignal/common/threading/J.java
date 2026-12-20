package com.onesignal.common.threading;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.common.threading.ThreadUtilsKt$suspendifyOnIngress$1", f = "ThreadUtils.kt", l = {65}, m = "invokeSuspend")
public final class J extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1<p045cd.b<? super Unit>, Object> f25654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f25655c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public J(Function1<? super p045cd.b<? super Unit>, ? extends Object> function1, Function0<Unit> function0, p045cd.b<? super J> bVar) {
        super(1, bVar);
        this.f25654b = function1;
        this.f25655c = function0;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new J(this.f25654b, this.f25655c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((J) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f25653a;
        try {
            if (i10 == 0) {
                kotlin.q.b(obj);
                Function1<p045cd.b<? super Unit>, Object> function1 = this.f25654b;
                this.f25653a = 1;
                if (function1.invoke(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            try {
                this.f25655c.invoke();
            } catch (Exception e10) {
                S9.a.c("Exception in suspendifyOnIngress onSuccess", e10);
            } catch (LinkageError e11) {
                S9.a.c("LinkageError in suspendifyOnIngress onSuccess", e11);
            }
            return Unit.f31176a;
        } catch (CancellationException e12) {
            throw e12;
        } catch (Exception e13) {
            S9.a.c("Exception in suspendifyOnIngress", e13);
            return Unit.f31176a;
        } catch (LinkageError e14) {
            S9.a.c("LinkageError in suspendifyOnIngress", e14);
            return Unit.f31176a;
        }
    }
}
