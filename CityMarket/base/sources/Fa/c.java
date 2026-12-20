package Fa;

import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p316te.M;

/* JADX INFO: compiled from: LogExportRetry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.logger.internal.ExportRetrier$execute$aborted$1", f = "LogExportRetry.kt", l = {132}, m = "invokeSuspend")
public final class c extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M<Unit> f2204b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(M<Unit> m10, p045cd.b<? super c> bVar) {
        super(2, bVar);
        this.f2204b = m10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new c(this.f2204b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2203a;
        if (i10 == 0) {
            q.b(obj);
            this.f2203a = 1;
            if (this.f2204b.E(this) == coroutineSingletons) {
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
