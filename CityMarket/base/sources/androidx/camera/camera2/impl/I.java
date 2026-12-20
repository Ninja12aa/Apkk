package androidx.camera.camera2.impl;

import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3273d;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: UseCaseThreads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$submitRequestInternal$$inlined$confineLaunch$1", f = "CapturePipeline.kt", l = {210, 246, 247}, m = "invokeSuspend", v = 1)
public final class I extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f11783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f11784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p174kotlin.jvm.internal.F f11785e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(p045cd.b bVar, CapturePipelineImpl capturePipelineImpl, List list, List list2) {
        super(2, bVar);
        this.f11782b = capturePipelineImpl;
        this.f11783c = list;
        this.f11784d = list2;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new I(bVar, this.f11782b, this.f11783c, this.f11784d);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((I) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4 A[RETURN] */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Exception {
        p174kotlin.jvm.internal.F f10;
        AutoCloseable autoCloseable;
        Object objA;
        List<androidx.camera.camera2.pipe.t> list = this.f11784d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f11781a;
        List list2 = this.f11783c;
        CapturePipelineImpl capturePipelineImpl = this.f11782b;
        try {
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        f10 = this.f11785e;
                        kotlin.q.b(obj);
                    } else if (i10 == 2) {
                        kotlin.q.b(obj);
                        b1 b1Var = (b1) capturePipelineImpl.f11720k.getValue();
                        this.f11781a = 3;
                        objA = b1Var.a(this);
                        if (objA != coroutineSingletons) {
                            objA = Unit.f31176a;
                        }
                        if (objA == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.q.b(obj);
                    }
                    return Unit.f31176a;
                }
                kotlin.q.b(obj);
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#submitRequestInternal: Acquiring session for submitting requests");
                }
                f10 = new p174kotlin.jvm.internal.F();
                CameraGraph cameraGraphA = capturePipelineImpl.f11718i.a();
                this.f11785e = f10;
                this.f11781a = 1;
                obj = cameraGraphA.X0(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                CameraGraph.e eVar = (CameraGraph.e) autoCloseable;
                boolean zA = A.D.a(list);
                f10.f31217a = zA;
                if (zA) {
                    eVar.stopRepeating();
                }
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#submitRequestInternal: Submitting " + list);
                }
                eVar.q(list);
                Unit unit = Unit.f31176a;
                p172kd.a.a(autoCloseable, null);
                if (f10.f31217a) {
                    this.f11785e = null;
                    this.f11781a = 2;
                    if (C3273d.b(list2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    b1 b1Var2 = (b1) capturePipelineImpl.f11720k.getValue();
                    this.f11781a = 3;
                    objA = b1Var2.a(this);
                    if (objA != coroutineSingletons) {
                        objA = Unit.f31176a;
                    }
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p172kd.a.a(autoCloseable, th);
                    throw th2;
                }
            }
            autoCloseable = (AutoCloseable) obj;
        } catch (CancellationException unused) {
            String str3 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(4, "CXCP")) {
                Log.i(C1306c.f12063a, "CapturePipeline#submitRequestInternal: CameraGraph.Session could not be acquired, requests may need re-submission");
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((InterfaceC3302s) it.next()).S(new androidx.camera.core.V(3, "Capture request is cancelled because camera is closed", null));
            }
        }
        return Unit.f31176a;
    }
}
