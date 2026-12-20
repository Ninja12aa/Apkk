package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "LP0/u0;", "<anonymous>", "(Lte/G;)LP0/u0;"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {218, 226}, m = "invokeSuspend")
public final class D extends p077ed.i implements Function2<p316te.G, p045cd.b<? super u0<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5589c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C0994n<Object> c0994n, boolean z10, p045cd.b<? super D> bVar) {
        super(2, bVar);
        this.f5588b = c0994n;
        this.f5589c = z10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new D(this.f5588b, this.f5589c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super u0<Object>> bVar) {
        return ((D) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5587a;
        C0994n<Object> c0994n = this.f5588b;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return (u0) obj;
            }
            kotlin.q.b(obj);
            if (c0994n.f5745h.a() instanceof T) {
                return c0994n.f5745h.a();
            }
            this.f5587a = 1;
            if (c0994n.h(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            this.f5587a = 2;
            obj = C0994n.e(c0994n, this.f5589c, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            return (u0) obj;
        } catch (Throwable th) {
            return new j0(th, -1);
        }
    }
}
