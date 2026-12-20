package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Landroidx/camera/camera2/pipe/compat/t0;", "<anonymous>", "(Lte/G;)Landroidx/camera/camera2/pipe/compat/t0;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2DeviceCache$getOrInitializeDeviceSetupWrapper$deferred$1$1$1", f = "Camera2DeviceCache.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1387n0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super C1398t0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1389o0 f13004b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1387n0(String str, C1389o0 c1389o0, p045cd.b<? super C1387n0> bVar) {
        super(2, bVar);
        this.f13003a = str;
        this.f13004b = c1389o0;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1387n0(this.f13003a, this.f13004b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super C1398t0> bVar) {
        return ((C1387n0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Boolean boolValueOf;
        CameraDevice.CameraDeviceSetup cameraDeviceSetup;
        String str = this.f13003a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        C1389o0 c1389o0 = this.f13004b;
        androidx.camera.camera2.pipe.internal.c cVar = c1389o0.f13016c;
        androidx.camera.camera2.pipe.internal.c cVar2 = c1389o0.f13016c;
        Yc.a<CameraManager> aVar = c1389o0.f13014a;
        try {
            boolValueOf = Boolean.valueOf(aVar.get().isCameraDeviceSetupSupported(str));
        } catch (Exception e10) {
            if (e10 instanceof CameraAccessException) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.a.a((CameraAccessException) e10), str, true);
            } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.f1435k, str, false);
            } else {
                if (!(e10 instanceof IllegalStateException)) {
                    throw e10;
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
            boolValueOf = null;
        }
        if (!Intrinsics.a(boolValueOf, Boolean.TRUE)) {
            return null;
        }
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Initializing CameraDeviceSetup for " + ((Object) C0575p.c(str)));
        }
        try {
            cameraDeviceSetup = aVar.get().getCameraDeviceSetup(str);
        } catch (Exception e11) {
            if (e11 instanceof CameraAccessException) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e11.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar2.a(C0573n.a.a((CameraAccessException) e11), str, true);
            } else if ((e11 instanceof IllegalArgumentException) || (e11 instanceof SecurityException) || (e11 instanceof UnsupportedOperationException) || (e11 instanceof NullPointerException)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e11.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar2.a(C0573n.f1435k, str, false);
            } else {
                if (!(e11 instanceof IllegalStateException)) {
                    throw e11;
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
            cameraDeviceSetup = null;
        }
        if (cameraDeviceSetup != null) {
            return new C1398t0(cameraDeviceSetup, str, cVar2, null);
        }
        return null;
    }
}
