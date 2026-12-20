package D7;

import kotlin.q;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p363we.C3327g;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: JavaDataStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "com.google.firebase.datastorage.JavaDataStorage$getSync$1", f = "JavaDataStorage.kt", l = {104}, m = "invokeSuspend", v = 1)
public final class e extends i implements Function2<G, p045cd.b<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f1163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T0.f.a<Object> f1164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, T0.f.a<Object> aVar, Object obj, p045cd.b<? super e> bVar) {
        super(2, bVar);
        this.f1163b = gVar;
        this.f1164c = aVar;
        this.f1165d = obj;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new e(this.f1163b, this.f1164c, this.f1165d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<Object> bVar) {
        return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f1162a;
        if (i10 == 0) {
            q.b(obj);
            InterfaceC3325e<T0.f> data = this.f1163b.f1176c.getData();
            this.f1162a = 1;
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
        return (fVar == null || (objB = fVar.b(this.f1164c)) == null) ? this.f1165d : objB;
    }
}
