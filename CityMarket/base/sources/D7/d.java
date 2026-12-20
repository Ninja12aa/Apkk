package D7;

import java.util.Map;
import kotlin.q;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p363we.C3327g;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: JavaDataStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lte/G;", "", "LT0/f$a;", "", "<anonymous>", "(Lte/G;)Ljava/util/Map;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "com.google.firebase.datastorage.JavaDataStorage$getAllSync$1", f = "JavaDataStorage.kt", l = {170}, m = "invokeSuspend", v = 1)
public final class d extends i implements Function2<G, p045cd.b<? super Map<T0.f.a<?>, ? extends Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f1161b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, p045cd.b<? super d> bVar) {
        super(2, bVar);
        this.f1161b = gVar;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new d(this.f1161b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Map<T0.f.a<?>, ? extends Object>> bVar) {
        return ((d) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        Map<T0.f.a<?>, Object> mapA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f1160a;
        if (i10 == 0) {
            q.b(obj);
            InterfaceC3325e<T0.f> data = this.f1161b.f1176c.getData();
            this.f1160a = 1;
            obj = C3327g.f(data, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        T0.f fVar = (T0.f) obj;
        return (fVar == null || (mapA = fVar.a()) == null) ? I.f() : mapA;
    }
}
