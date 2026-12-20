package androidx.camera.camera2.pipe.compat;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CaptureSequenceProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CaptureSequenceProcessor$awaitRepeatingRequestStarted$2", f = "Camera2CaptureSequenceProcessor.kt", l = {395}, m = "invokeSuspend", v = 1)
public final class C1366e0 extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1360c0 f12860b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366e0(C1360c0 c1360c0, p045cd.b<? super C1366e0> bVar) {
        super(1, bVar);
        this.f12860b = c1360c0;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
        return new C1366e0(this.f12860b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((C1366e0) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12859a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            this.f12859a = 1;
            Object objY = this.f12860b.f12832l.y(this);
            if (objY != coroutineSingletons) {
                objY = Unit.f31176a;
            }
            if (objY == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return Unit.f31176a;
    }
}
