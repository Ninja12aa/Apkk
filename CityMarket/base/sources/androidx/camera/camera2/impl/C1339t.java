package androidx.camera.camera2.impl;

import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3273d;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl$aePreCaptureApplyCapture$$inlined$invoke$1", f = "CapturePipeline.kt", l = {312, 885, 892}, m = "invokeSuspend", v = 1)
public final class C1339t extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f12339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f12340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AutoCloseable f12342e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1339t(List list, p045cd.b bVar, CapturePipelineImpl capturePipelineImpl, int i10) {
        super(2, bVar);
        this.f12339b = list;
        this.f12340c = capturePipelineImpl;
        this.f12341d = i10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1339t(this.f12339b, bVar, this.f12340c, this.f12341d);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1339t) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0084 A[Catch: all -> 0x008c, TryCatch #1 {all -> 0x008c, blocks: (B:32:0x0079, B:34:0x0084, B:37:0x0091, B:41:0x0097), top: B:57:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ab A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:45:0x00a3, B:47:0x00ab, B:48:0x00b2), top: B:55:0x0013 }] */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Exception {
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        Throwable th;
        CameraGraph.e eVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12338a;
        boolean z10 = true;
        try {
            if (i10 == 0) {
                kotlin.q.b(obj);
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: Waiting for POST_CAPTURE signal");
                }
                List list = this.f12339b;
                this.f12338a = 1;
                if (C3273d.b(list, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        autoCloseable2 = this.f12342e;
                        try {
                            kotlin.q.b(obj);
                            String str2 = C1306c.f12063a;
                            if (androidx.camera.core.h0.e(3, "CXCP")) {
                                Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Unlocking 3A done");
                            }
                            Unit unit = Unit.f31176a;
                            p172kd.a.a(autoCloseable2, null);
                            return Unit.f31176a;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                p172kd.a.a(autoCloseable2, th);
                                throw th3;
                            }
                        }
                    }
                    kotlin.q.b(obj);
                    autoCloseable = (AutoCloseable) obj;
                    eVar = (CameraGraph.e) autoCloseable;
                    String str3 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Unlocking 3A");
                    }
                    if (this.f12341d == 0) {
                        z10 = false;
                    }
                    this.f12342e = autoCloseable;
                    this.f12338a = 3;
                    if (eVar.U(z10) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    autoCloseable2 = autoCloseable;
                    String str4 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Unlocking 3A done");
                    }
                    Unit unit2 = Unit.f31176a;
                    p172kd.a.a(autoCloseable2, null);
                    return Unit.f31176a;
                }
                kotlin.q.b(obj);
            }
            eVar = (CameraGraph.e) autoCloseable;
            String str5 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Unlocking 3A");
            }
            if (this.f12341d == 0) {
                z10 = false;
            }
            this.f12342e = autoCloseable;
            this.f12338a = 3;
            if (eVar.U(z10) == coroutineSingletons) {
                return coroutineSingletons;
            }
            autoCloseable2 = autoCloseable;
            String str6 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Unlocking 3A done");
            }
            Unit unit3 = Unit.f31176a;
            p172kd.a.a(autoCloseable2, null);
            return Unit.f31176a;
        } catch (Throwable th4) {
            autoCloseable2 = autoCloseable;
            th = th4;
            throw th;
        }
        String str7 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: Waiting for POST_CAPTURE signal done");
        }
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Acquiring session for unlocking 3A");
        }
        CameraGraph cameraGraphA = this.f12340c.f11718i.a();
        this.f12338a = 2;
        obj = cameraGraphA.X0(this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        autoCloseable = (AutoCloseable) obj;
    }
}
