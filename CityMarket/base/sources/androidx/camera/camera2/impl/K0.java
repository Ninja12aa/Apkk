package androidx.camera.camera2.impl;

import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StillCaptureRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.StillCaptureRequestControl$propagateResultOrEnqueueRequest$1$1", f = "StillCaptureRequestControl.kt", l = {183, 222}, m = "invokeSuspend", v = 1)
public final class K0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I0 f11814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I0 f11816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ UseCaseCameraRequestControl f11817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ I0.a f11818h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(I0 i10, UseCaseCameraRequestControl useCaseCameraRequestControl, I0.a aVar, p045cd.b<? super K0> bVar) {
        super(2, bVar);
        this.f11816f = i10;
        this.f11817g = useCaseCameraRequestControl;
        this.f11818h = aVar;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new K0(this.f11816f, this.f11817g, this.f11818h, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((K0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x00a3, please report this as an issue */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        p174kotlin.jvm.internal.F f10;
        UseCaseCameraRequestControl useCaseCameraRequestControl;
        I0 i10;
        I0.a aVar;
        Ce.a aVar2;
        I0.a aVar3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.f11815e;
        I0 i12 = this.f11816f;
        I0.a aVar4 = this.f11818h;
        if (i11 != 0) {
            if (i11 == 1) {
                i10 = this.f11814d;
                useCaseCameraRequestControl = (UseCaseCameraRequestControl) this.f11813c;
                aVar = (I0.a) this.f11812b;
                f10 = (p174kotlin.jvm.internal.F) this.f11811a;
                kotlin.q.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar3 = (I0.a) this.f11813c;
                i12 = (I0) this.f11812b;
                aVar2 = (Ce.a) this.f11811a;
                kotlin.q.b(obj);
            }
            try {
                i12.f11790e.add(aVar3);
                aVar2.b(null);
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "StillCaptureRequestControl: failed to submit " + aVar4 + ", will be retried with a future UseCaseCamera");
                }
                return Unit.f31176a;
            } catch (Throwable th) {
                aVar2.b(null);
                throw th;
            }
        }
        kotlin.q.b(obj);
        f10 = new p174kotlin.jvm.internal.F();
        f10.f31217a = true;
        UseCaseCameraRequestControl useCaseCameraRequestControl2 = i12.f11789d;
        if (useCaseCameraRequestControl2 != null && !Intrinsics.a(this.f11817g, useCaseCameraRequestControl2)) {
            this.f11811a = f10;
            this.f11812b = aVar4;
            this.f11813c = useCaseCameraRequestControl2;
            this.f11814d = i12;
            this.f11815e = 1;
            Object objB = I0.b(i12, aVar4, useCaseCameraRequestControl2, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            useCaseCameraRequestControl = useCaseCameraRequestControl2;
            obj = objB;
            i10 = i12;
            aVar = aVar4;
        } else if (f10.f31217a) {
            aVar2 = i12.f11788c;
            this.f11811a = aVar2;
            this.f11812b = i12;
            this.f11813c = aVar4;
            this.f11814d = null;
            this.f11815e = 2;
            if (aVar2.a(this, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar3 = aVar4;
            i12.f11790e.add(aVar3);
            aVar2.b(null);
            String str2 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "StillCaptureRequestControl: failed to submit " + aVar4 + ", will be retried with a future UseCaseCamera");
            }
        }
        return Unit.f31176a;
        p316te.M m10 = (p316te.M) obj;
        i10.getClass();
        m10.L(new H0(i10, m10, aVar, useCaseCameraRequestControl));
        f10.f31217a = false;
        if (f10.f31217a) {
            aVar2 = i12.f11788c;
            this.f11811a = aVar2;
            this.f11812b = i12;
            this.f11813c = aVar4;
            this.f11814d = null;
            this.f11815e = 2;
            if (aVar2.a(this, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar3 = aVar4;
            i12.f11790e.add(aVar3);
            aVar2.b(null);
            String str3 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "StillCaptureRequestControl: failed to submit " + aVar4 + ", will be retried with a future UseCaseCamera");
            }
        }
        return Unit.f31176a;
    }
}
