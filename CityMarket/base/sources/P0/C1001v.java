package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p363we.C3327g;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: renamed from: P0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", l = {134, 135}, m = "invokeSuspend")
public final class C1001v extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5850b;

    /* JADX INFO: renamed from: P0.v$a */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "", "it", "emit", "(Lkotlin/Unit;Lcd/b;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class a<T> implements InterfaceC3326f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0994n<T> f5851a;

        public a(C0994n<T> c0994n) {
            this.f5851a = c0994n;
        }

        @Override // p363we.InterfaceC3326f
        public final Object emit(Object obj, p045cd.b bVar) {
            Object objE;
            C0994n<T> c0994n = this.f5851a;
            return ((c0994n.f5745h.a() instanceof T) || (objE = C0994n.e(c0994n, true, bVar)) != CoroutineSingletons.COROUTINE_SUSPENDED) ? Unit.f31176a : objE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1001v(C0994n<Object> c0994n, p045cd.b<? super C1001v> bVar) {
        super(2, bVar);
        this.f5850b = c0994n;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new C1001v(this.f5850b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1001v) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5849a;
        C0994n<Object> c0994n = this.f5850b;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.q.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
        kotlin.q.b(obj);
        C0994n<Object>.b bVar = c0994n.f5746i;
        this.f5849a = 1;
        Object objY = bVar.f5736b.y(this);
        if (objY != coroutineSingletons) {
            objY = Unit.f31176a;
        }
        if (objY == coroutineSingletons) {
            return coroutineSingletons;
        }
        int i11 = C0994n.f5737m;
        InterfaceC3325e interfaceC3325eA = C3327g.a(c0994n.g().d(), -1);
        a aVar = new a(c0994n);
        this.f5849a = 2;
        if (interfaceC3325eA.collect(aVar, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }
}
