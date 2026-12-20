package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3304t;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$waitForResult$resultListener$1$1", f = "CapturePipeline.kt", l = {788}, m = "invokeSuspend", v = 1)
public final class T extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D0 f11892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11893c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(D0 d10, CapturePipelineImpl capturePipelineImpl, p045cd.b<? super T> bVar) {
        super(2, bVar);
        this.f11892b = d10;
        this.f11893c = capturePipelineImpl;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new T(this.f11892b, this.f11893c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((T) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f11891a;
        D0 d10 = this.f11892b;
        if (i10 == 0) {
            kotlin.q.b(obj);
            C3304t c3304t = d10.f11735c;
            this.f11891a = 1;
            if (c3304t.n(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        this.f11893c.f11715f.c(d10);
        return Unit.f31176a;
    }
}
