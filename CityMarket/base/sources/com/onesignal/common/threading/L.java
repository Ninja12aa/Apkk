package com.onesignal.common.threading;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.common.threading.ThreadUtilsKt$suspendifyWithErrorHandling$1", f = "ThreadUtils.kt", l = {150}, m = "invokeSuspend")
public final class L extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1<p045cd.b<? super Unit>, Object> f25661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1<Exception, Unit> f25662c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public L(Function1<? super p045cd.b<? super Unit>, ? extends Object> function1, Function1<? super Exception, Unit> function2, p045cd.b<? super L> bVar) {
        super(1, bVar);
        this.f25661b = function1;
        this.f25662c = function2;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new L(this.f25661b, this.f25662c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((L) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f25660a;
        Function1<Exception, Unit> function1 = this.f25662c;
        try {
            if (i10 == 0) {
                kotlin.q.b(obj);
                Function1<p045cd.b<? super Unit>, Object> function2 = this.f25661b;
                this.f25660a = 1;
                if (function2.invoke(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
        } catch (Exception e10) {
            S9.a.c("Exception in suspendifyWithErrorHandling", e10);
            if (function1 != null) {
                function1.invoke(e10);
            }
        } catch (LinkageError e11) {
            S9.a.c("LinkageError in suspendifyWithErrorHandling", e11);
            if (function1 != null) {
                function1.invoke(new Exception(e11));
            }
        }
        return Unit.f31176a;
    }
}
