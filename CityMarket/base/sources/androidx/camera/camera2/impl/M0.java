package androidx.camera.camera2.impl;

import android.util.Log;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3273d;

/* JADX INFO: compiled from: StillCaptureRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lte/G;", "", "Ljava/lang/Void;", "<anonymous>", "(Lte/G;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.StillCaptureRequestControl$submitRequest$4", f = "StillCaptureRequestControl.kt", l = {160}, m = "invokeSuspend", v = 1)
public final class M0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super List<? extends Void>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<p316te.M<Void>> f11845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0.a f11846c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public M0(List<? extends p316te.M<Void>> list, I0.a aVar, p045cd.b<? super M0> bVar) {
        super(2, bVar);
        this.f11845b = list;
        this.f11846c = aVar;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new M0(this.f11845b, this.f11846c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super List<? extends Void>> bVar) {
        return ((M0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f11844a;
        I0.a aVar = this.f11846c;
        if (i10 == 0) {
            kotlin.q.b(obj);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "StillCaptureRequestControl: Waiting for deferred list from " + aVar);
            }
            List<p316te.M<Void>> list = this.f11845b;
            this.f11844a = 1;
            obj = C3273d.a(list, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        String str2 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "StillCaptureRequestControl: Waiting for deferred list from " + aVar + " done");
        }
        return obj;
    }
}
