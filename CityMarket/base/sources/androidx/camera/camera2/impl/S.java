package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3304t;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "LE/x;", "<anonymous>", "(Lte/G;)LE/x;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$waitForResult$3", f = "CapturePipeline.kt", l = {796}, m = "invokeSuspend", v = 1)
public final class S extends p077ed.i implements Function2<p316te.G, p045cd.b<? super E.x>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D0 f11888b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(D0 d10, p045cd.b<? super S> bVar) {
        super(2, bVar);
        this.f11888b = d10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new S(this.f11888b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super E.x> bVar) {
        return ((S) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f11887a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            C3304t c3304t = this.f11888b.f11735c;
            this.f11887a = 1;
            obj = c3304t.y(this);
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
