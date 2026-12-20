package G;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p316te.H;
import p316te.J;

/* JADX INFO: compiled from: Mutexes.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.core.MutexesKt$withLockLaunch$1", f = "Mutexes.kt", l = {177, 90}, m = "invokeSuspend", v = 1)
public final class l extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function2 f2347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0627e f2350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2<G, p045cd.b<? super Unit>, Object> f2351e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l(C0627e c0627e, Function2<? super G, ? super p045cd.b<? super Unit>, ? extends Object> function2, p045cd.b<? super l> bVar) {
        super(2, bVar);
        this.f2350d = c0627e;
        this.f2351e = function2;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        l lVar = new l(this.f2350d, this.f2351e, bVar);
        lVar.f2349c = obj;
        return lVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((l) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ce.d dVar;
        Function2<G, p045cd.b<? super Unit>, Object> function2;
        Ce.a aVar;
        Ce.a aVar2;
        Throwable th;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2348b;
        try {
            if (i10 == 0) {
                kotlin.q.b(obj);
                J.c(((G) this.f2349c).getF15310b());
                dVar = this.f2350d.f2333a;
                this.f2349c = dVar;
                function2 = this.f2351e;
                this.f2347a = function2;
                this.f2348b = 1;
                if (m.a(dVar, this) == coroutineSingletons) {
                    aVar = dVar;
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (Ce.a) this.f2349c;
                    try {
                        kotlin.q.b(obj);
                        aVar2 = aVar2;
                        Unit unit = Unit.f31176a;
                        aVar2.b(null);
                        return Unit.f31176a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.b(null);
                        throw th;
                    }
                }
                function2 = this.f2347a;
                Ce.a aVar3 = (Ce.a) this.f2349c;
                kotlin.q.b(obj);
                aVar = aVar3;
            }
            aVar = dVar;
            this.f2349c = aVar;
            this.f2347a = null;
            this.f2348b = 2;
            if (H.c(function2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar;
            Unit unit2 = Unit.f31176a;
            aVar2.b(null);
            return Unit.f31176a;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            aVar2.b(null);
            throw th;
        }
    }
}
