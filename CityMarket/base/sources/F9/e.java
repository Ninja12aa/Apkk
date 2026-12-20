package F9;

import com.onesignal.common.threading.O;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo$enqueueAndAwaitResult$2", f = "OperationRepo.kt", l = {}, m = "invokeSuspend")
public final class e extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f2153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E9.e f2154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O<E9.g> f2155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, E9.e eVar, O<E9.g> o10, boolean z10, p045cd.b<? super e> bVar2) {
        super(2, bVar2);
        this.f2153a = bVar;
        this.f2154b = eVar;
        this.f2155c = o10;
        this.f2156d = z10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new e(this.f2153a, this.f2154b, this.f2155c, this.f2156d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        b bVar = this.f2153a;
        int i10 = bVar.f2125p;
        bVar.k(new b.c(this.f2154b, this.f2155c, i10, 0, 8, null), this.f2156d, true, null);
        return Unit.f31176a;
    }
}
