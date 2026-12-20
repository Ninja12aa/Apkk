package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$awaitSurfaceSetup$$inlined$runOnSequentialSuspend$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {224}, m = "invokeSuspend", v = 1)
public final class C1305b0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1307c0 f12042b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1305b0(C1307c0 c1307c0, p045cd.b bVar) {
        super(2, bVar);
        this.f12042b = c1307c0;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1305b0(this.f12042b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Boolean> bVar) {
        return ((C1305b0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12041a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            W0 w0N = C1307c0.n(this.f12042b);
            this.f12041a = 1;
            obj = w0N.m(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return obj;
    }
}
