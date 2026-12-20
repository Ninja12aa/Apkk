package G;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p316te.P;

/* JADX INFO: compiled from: WakeLock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.core.WakeLock$startTimeout$1", f = "WakeLock.kt", l = {116}, m = "invokeSuspend", v = 1)
public final class F extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f2322b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(D d10, p045cd.b<? super F> bVar) {
        super(2, bVar);
        this.f2322b = d10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new F(this.f2322b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((F) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2321a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            long j10 = this.f2322b.f2312b;
            this.f2321a = 1;
            if (P.a(j10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        D d10 = this.f2322b;
        synchronized (d10.f2314d) {
            if (!d10.f2317g && d10.f2315e == 0) {
                d10.f2316f = null;
                d10.f2317g = true;
                Unit unit = Unit.f31176a;
                this.f2322b.f2313c.invoke();
                return Unit.f31176a;
            }
            return Unit.f31176a;
        }
    }
}
