package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LE/y;", "<anonymous>", "()LE/y;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$isTorchAsFlash$2", f = "CapturePipeline.kt", l = {808}, m = "invokeSuspend", v = 1)
public final class E extends p077ed.i implements Function1<p045cd.b<? super E.y>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11738b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super E> bVar) {
        super(1, bVar);
        this.f11738b = capturePipelineImpl;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
        return new E(this.f11738b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super E.y> bVar) {
        return ((E) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f11737a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            this.f11737a = 1;
            obj = this.f11738b.i(this);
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
