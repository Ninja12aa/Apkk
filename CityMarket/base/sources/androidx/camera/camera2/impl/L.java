package androidx.camera.camera2.impl;

import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3273d;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$torchApplyCapture$$inlined$invoke$1", f = "CapturePipeline.kt", l = {312, 898, 900, 907}, m = "invokeSuspend", v = 1)
public final class L extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f11820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f11821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f11823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f11824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCloseable f11826h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(List list, p045cd.b bVar, boolean z10, CapturePipelineImpl capturePipelineImpl, boolean z11, boolean z12, int i10) {
        super(2, bVar);
        this.f11820b = list;
        this.f11821c = z10;
        this.f11822d = capturePipelineImpl;
        this.f11823e = z11;
        this.f11824f = z12;
        this.f11825g = i10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new L(this.f11820b, bVar, this.f11821c, this.f11822d, this.f11823e, this.f11824f, this.f11825g);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((L) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb  */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Exception {
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        Throwable th;
        CameraGraph.e eVar;
        boolean z10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f11819a;
        int i11 = this.f11825g;
        if (i10 == 0) {
            kotlin.q.b(obj);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: Waiting for POST_CAPTURE signal");
            }
            List list = this.f11820b;
            this.f11819a = 1;
            if (C3273d.b(list, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    kotlin.q.b(obj);
                    autoCloseable = (AutoCloseable) obj;
                    try {
                        eVar = (CameraGraph.e) autoCloseable;
                        z10 = i11 == 0;
                        this.f11826h = autoCloseable;
                        this.f11819a = 3;
                        if (eVar.U(z10) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        autoCloseable2 = autoCloseable;
                        Unit unit = Unit.f31176a;
                        p172kd.a.a(autoCloseable2, null);
                        return Unit.f31176a;
                    } catch (Throwable th2) {
                        autoCloseable2 = autoCloseable;
                        th = th2;
                        throw th;
                    }
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                    String str2 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Unlocking 3A done");
                    }
                    return Unit.f31176a;
                }
                autoCloseable2 = this.f11826h;
                try {
                    kotlin.q.b(obj);
                    Unit unit2 = Unit.f31176a;
                    p172kd.a.a(autoCloseable2, null);
                    return Unit.f31176a;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        p172kd.a.a(autoCloseable2, th);
                        throw th4;
                    }
                }
            }
            kotlin.q.b(obj);
        }
        String str3 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: Waiting for POST_CAPTURE signal done");
        }
        boolean z11 = this.f11821c;
        CapturePipelineImpl capturePipelineImpl = this.f11822d;
        if (z11) {
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Unsetting torch");
            }
            P0 p10 = capturePipelineImpl.f11712c;
            P0.a.f11879b.getClass();
            P0.e(p10, 0, false, 6);
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Unsetting torch done");
            }
        }
        if (this.f11823e) {
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Unlocking 3A for capture");
            }
            CameraGraph cameraGraphA = capturePipelineImpl.f11718i.a();
            this.f11819a = 2;
            obj = cameraGraphA.X0(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            autoCloseable = (AutoCloseable) obj;
            eVar = (CameraGraph.e) autoCloseable;
            if (i11 == 0) {
            }
            this.f11826h = autoCloseable;
            this.f11819a = 3;
            if (eVar.U(z10) == coroutineSingletons) {
                return coroutineSingletons;
            }
            autoCloseable2 = autoCloseable;
            Unit unit3 = Unit.f31176a;
            p172kd.a.a(autoCloseable2, null);
        } else if (this.f11824f && i11 == 0) {
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Unlocking 3A");
            }
            long j10 = U.f11911b;
            this.f11819a = 4;
            if (CapturePipelineImpl.e(capturePipelineImpl, j10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            String str4 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Unlocking 3A done");
            }
        }
        return Unit.f31176a;
    }
}
