package androidx.camera.camera2.impl;

import android.util.Log;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: StillCaptureRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.StillCaptureRequestControl$issueCaptureRequests$1", f = "StillCaptureRequestControl.kt", l = {99, 100, 222}, m = "invokeSuspend", v = 1)
public final class J0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I0.a f11800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I0 f11802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<androidx.camera.core.impl.i> f11804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3302s<List<Void>> f11807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ I0 f11808i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(List<androidx.camera.core.impl.i> list, int i10, int i11, InterfaceC3302s<List<Void>> interfaceC3302s, I0 i12, p045cd.b<? super J0> bVar) {
        super(2, bVar);
        this.f11804e = list;
        this.f11805f = i10;
        this.f11806g = i11;
        this.f11807h = interfaceC3302s;
        this.f11808i = i12;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new J0(this.f11804e, this.f11805f, this.f11806g, this.f11807h, this.f11808i, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((J0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00c1, please report this as an issue */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        UseCaseCameraRequestControl useCaseCameraRequestControl;
        I0.a aVar;
        I0.a aVar2;
        Ce.d dVar;
        Ce.a aVar3;
        UseCaseCameraRequestControl useCaseCameraRequestControl2;
        I0.a aVar4;
        p316te.M m10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f11803d;
        I0 i11 = this.f11808i;
        if (i10 == 0) {
            kotlin.q.b(obj);
            I0.a aVar5 = new I0.a(this.f11804e, this.f11805f, this.f11806g, this.f11807h);
            useCaseCameraRequestControl = i11.f11789d;
            if (useCaseCameraRequestControl != null) {
                this.f11800a = aVar5;
                this.f11801b = useCaseCameraRequestControl;
                this.f11803d = 1;
                Object objM = useCaseCameraRequestControl.m(this);
                if (objM == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar2 = aVar5;
                obj = objM;
            } else {
                aVar = aVar5;
            }
            dVar = i11.f11788c;
            this.f11800a = aVar;
            this.f11801b = dVar;
            this.f11802c = i11;
            this.f11803d = 3;
            if (dVar.a(this, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar3 = dVar;
            i11.f11790e.add(aVar);
            aVar3.b(null);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "StillCaptureRequestControl: useCaseCamera is null, " + aVar + " will be retried with a future UseCaseCamera");
            }
            return Unit.f31176a;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                i11 = this.f11802c;
                useCaseCameraRequestControl2 = (UseCaseCameraRequestControl) this.f11801b;
                aVar4 = this.f11800a;
                kotlin.q.b(obj);
                m10 = (p316te.M) obj;
                if (useCaseCameraRequestControl2 != null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                i11.getClass();
                m10.L(new H0(i11, m10, aVar4, useCaseCameraRequestControl2));
                return Unit.f31176a;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = this.f11802c;
            aVar3 = (Ce.a) this.f11801b;
            aVar = this.f11800a;
            kotlin.q.b(obj);
            try {
                i11.f11790e.add(aVar);
                aVar3.b(null);
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "StillCaptureRequestControl: useCaseCamera is null, " + aVar + " will be retried with a future UseCaseCamera");
                }
                return Unit.f31176a;
            } catch (Throwable th) {
                aVar3.b(null);
                throw th;
            }
        }
        useCaseCameraRequestControl = (UseCaseCameraRequestControl) this.f11801b;
        aVar2 = this.f11800a;
        kotlin.q.b(obj);
        if (((Boolean) obj).booleanValue()) {
            if (useCaseCameraRequestControl == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            this.f11800a = aVar2;
            this.f11801b = useCaseCameraRequestControl;
            this.f11802c = i11;
            this.f11803d = 2;
            obj = I0.b(i11, aVar2, useCaseCameraRequestControl, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            useCaseCameraRequestControl2 = useCaseCameraRequestControl;
            aVar4 = aVar2;
            m10 = (p316te.M) obj;
            if (useCaseCameraRequestControl2 != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            i11.getClass();
            m10.L(new H0(i11, m10, aVar4, useCaseCameraRequestControl2));
            return Unit.f31176a;
        }
        aVar = aVar2;
        dVar = i11.f11788c;
        this.f11800a = aVar;
        this.f11801b = dVar;
        this.f11802c = i11;
        this.f11803d = 3;
        if (dVar.a(this, null) == coroutineSingletons) {
            return coroutineSingletons;
        }
        aVar3 = dVar;
        i11.f11790e.add(aVar);
        aVar3.b(null);
        String str3 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "StillCaptureRequestControl: useCaseCamera is null, " + aVar + " will be retried with a future UseCaseCamera");
        }
        return Unit.f31176a;
    }
}
