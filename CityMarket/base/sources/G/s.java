package G;

import J5.w5;
import com.google.mlkit.common.MlKitException;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;
import p316te.M0;

/* JADX INFO: compiled from: PruningProcessingQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.core.PruningProcessingQueue$Companion$processIn$job$1", f = "PruningProcessingQueue.kt", l = {MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED}, m = "invokeSuspend", v = 1)
public final class s extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t<Object> f2368b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t<Object> tVar, p045cd.b<? super s> bVar) {
        super(2, bVar);
        this.f2368b = tVar;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new s(this.f2368b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((s) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2367a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            this.f2367a = 1;
            t.a aVar = t.f2369g;
            t<Object> tVar = this.f2368b;
            tVar.getClass();
            u uVar = new u(tVar, null);
            M0 m1 = new M0(getF37585b(), this);
            Object objF = w5.f(m1, true, m1, uVar);
            if (objF == coroutineSingletons) {
                Intrinsics.checkNotNullParameter(this, "frame");
            }
            if (objF == coroutineSingletons) {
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
