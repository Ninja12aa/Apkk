package p364x;

import kotlin.q;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p316te.M;

/* JADX INFO: compiled from: CoroutineAdapters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@e(c = "androidx.camera.camera2.adapter.CoroutineAdaptersKt$awaitUntil$2", f = "CoroutineAdapters.kt", l = {199}, m = "invokeSuspend", v = 1)
public final class s extends i implements Function2<G, b<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M<Object> f37278b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(M<Object> m10, b<? super s> bVar) {
        super(2, bVar);
        this.f37278b = m10;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        return new s(this.f37278b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<Object> bVar) {
        return ((s) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f37277a;
        if (i10 == 0) {
            q.b(obj);
            this.f37277a = 1;
            obj = this.f37278b.E(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return obj;
    }
}
