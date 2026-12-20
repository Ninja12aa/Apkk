package androidx.camera.camera2.pipe.compat;

import com.google.mlkit.common.MlKitException;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CaptureSessionState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.CaptureSessionState$cameraDevice$2$1", f = "CaptureSessionState.kt", l = {MlKitException.MODEL_HASH_MISMATCH}, m = "invokeSuspend", v = 1)
public final class T0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CaptureSessionState f12742b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(CaptureSessionState captureSessionState, p045cd.b<? super T0> bVar) {
        super(2, bVar);
        this.f12742b = captureSessionState;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new T0(this.f12742b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((T0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12741a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            this.f12741a = 1;
            if (CaptureSessionState.l(this.f12742b, this) == coroutineSingletons) {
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
