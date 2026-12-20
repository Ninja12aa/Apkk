package androidx.lifecycle;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 0, 0})
@p077ed.e(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1489l extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1490m f15308b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1489l(C1490m c1490m, p045cd.b<? super C1489l> bVar) {
        super(2, bVar);
        this.f15308b = c1490m;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        C1489l c1489l = new C1489l(this.f15308b, bVar);
        c1489l.f15307a = obj;
        return c1489l;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1489l) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        p316te.G g10 = (p316te.G) this.f15307a;
        C1490m c1490m = this.f15308b;
        if (c1490m.f15309a.getF15315d().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
            c1490m.f15309a.a(c1490m);
        } else {
            p316te.J.b(g10.getF15310b(), null);
        }
        return Unit.f31176a;
    }
}
