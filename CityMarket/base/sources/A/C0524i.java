package A;

import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.P0;
import androidx.camera.core.h0;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3273d;
import p316te.C3304t;

/* JADX INFO: renamed from: A.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipelineTorchCorrection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.compat.workaround.CapturePipelineTorchCorrection$submitStillCaptures$2", f = "CapturePipelineTorchCorrection.kt", l = {86, 88, 89}, m = "invokeSuspend", v = 1)
public final class C0524i extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<p316te.M<Void>> f45b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0522g f46c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0524i(List<? extends p316te.M<Void>> list, C0522g c0522g, p045cd.b<? super C0524i> bVar) {
        super(2, bVar);
        this.f45b = list;
        this.f46c = c0522g;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C0524i(this.f45b, this.f46c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C0524i) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        C3304t c3304tE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f44a;
        C0522g c0522g = this.f46c;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.q.b(obj);
            } else if (i10 == 2) {
                kotlin.q.b(obj);
                P0 p10 = c0522g.f37c;
                P0.a.f11879b.getClass();
                c3304tE = P0.e(p10, P0.a.f11881d, false, 6);
                this.f44a = 3;
                if (c3304tE.n(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            String str = C1306c.f12063a;
            if (h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Re-enable Torch to correct the Torch state, done");
            }
            return Unit.f31176a;
        }
        kotlin.q.b(obj);
        List<p316te.M<Void>> list = this.f45b;
        this.f44a = 1;
        if (C3273d.b(list, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        String str2 = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Re-enable Torch to correct the Torch state");
        }
        P0 p11 = c0522g.f37c;
        P0.a.f11879b.getClass();
        C3304t c3304tE2 = P0.e(p11, 0, false, 6);
        this.f44a = 2;
        if (c3304tE2.n(this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        P0 p12 = c0522g.f37c;
        P0.a.f11879b.getClass();
        c3304tE = P0.e(p12, P0.a.f11881d, false, 6);
        this.f44a = 3;
        if (c3304tE.n(this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        String str3 = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Re-enable Torch to correct the Torch state, done");
        }
        return Unit.f31176a;
    }
}
