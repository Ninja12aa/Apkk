package androidx.camera.camera2.impl;

import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: UseCaseThreads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl$runOnSequentialList$$inlined$confineDeferredListSuspend$1", f = "UseCaseCameraRequestControl.kt", l = {179}, m = "invokeSuspend", v = 1)
public final class Y0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f12018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f12019c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(Function1 function1, List list, p045cd.b bVar) {
        super(2, bVar);
        this.f12018b = function1;
        this.f12019c = list;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new Y0(this.f12018b, this.f12019c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((Y0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12017a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            this.f12017a = 1;
            obj = this.f12018b.invoke(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        int i11 = 0;
        for (Object obj2 : (Iterable) obj) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                p174kotlin.collections.p.l();
                throw null;
            }
            p364x.t.c((p316te.M) obj2, (InterfaceC3302s) this.f12019c.get(i11));
            i11 = i12;
        }
        return Unit.f31176a;
    }
}
