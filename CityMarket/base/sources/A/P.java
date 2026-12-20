package A;

import E.C0575p;
import E.InterfaceC0572m;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.util.Log;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseTorchAsFlash.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LA/P;", "LA/M;", "Landroidx/camera/camera2/compat/quirk/a;", "cameraQuirks", "LE/m;", "cameraDevices", "LC/h;", "intrinsicZoomCalculator", "<init>", "(Landroidx/camera/camera2/compat/quirk/a;LE/m;LC/h;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.compat.quirk.a f19a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC0572m f20b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C.h f21c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f22d;

    public P(@NotNull androidx.camera.camera2.compat.quirk.a cameraQuirks, @NotNull InterfaceC0572m cameraDevices, @NotNull C.h intrinsicZoomCalculator) {
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        Intrinsics.checkNotNullParameter(cameraDevices, "cameraDevices");
        Intrinsics.checkNotNullParameter(intrinsicZoomCalculator, "intrinsicZoomCalculator");
        this.f19a = cameraQuirks;
        this.f20b = cameraDevices;
        this.f21c = intrinsicZoomCalculator;
        this.f22d = kotlin.m.b(new C0520e(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // A.M
    @Nullable
    public final Object a(@NotNull androidx.camera.camera2.impl.E e10, @NotNull p045cd.b bVar) {
        O o10;
        if (bVar instanceof O) {
            o10 = (O) bVar;
            int i10 = o10.f18c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o10.f18c = i10 - Integer.MIN_VALUE;
            } else {
                o10 = new O(this, bVar);
            }
        } else {
            o10 = new O(this, bVar);
        }
        Object objInvoke = o10.f16a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = o10.f18c;
        if (i11 == 0) {
            kotlin.q.b(objInvoke);
            G.i.f2339a.getClass();
            boolean z10 = G.i.f2340b;
            SynchronizedLazyImpl synchronizedLazyImpl = this.f22d;
            if (z10) {
                Log.d("CXCP", "shouldUseTorchAsFlash: hasUwCameraUnderexposedFlashCaptureQuirk = " + ((Boolean) synchronizedLazyImpl.getValue()).booleanValue());
            }
            if (!((Boolean) synchronizedLazyImpl.getValue()).booleanValue()) {
                return Boolean.TRUE;
            }
            if (Build.VERSION.SDK_INT < 29) {
                if (G.i.f2342d) {
                    Log.w("CXCP", "shouldUseTorchAsFlash: API level is too low to know if it's ultra wide camera, defaulting to workaround for safety.");
                }
                return Boolean.TRUE;
            }
            o10.f18c = 1;
            objInvoke = e10.invoke(o10);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(objInvoke);
        }
        E.y yVar = (E.y) objInvoke;
        if (yVar == null) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "shouldUseTorchAsFlash: frameMetadata is null, defaulting to workaround for safety.");
            }
            return Boolean.TRUE;
        }
        CaptureResult.Key LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID = CaptureResult.LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID;
        Intrinsics.checkNotNullExpressionValue(LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID, "LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID");
        String str = (String) yVar.f0(LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID);
        Boolean boolValueOf = null;
        if (str == null) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "isUltraWideCamera: could not get active physical camera ID to identify if it's ultra wide camera.");
            }
        } else {
            C0575p.b(str);
            androidx.camera.camera2.pipe.g gVarC = this.f20b.c(str, null);
            if (gVarC == null) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "isUltraWideCamera: failed to get CameraMetadata for ".concat(str));
                }
            } else {
                Float fA = this.f21c.a(gVarC);
                if (fA != null) {
                    float fFloatValue = fA.floatValue();
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "isUltraWideCamera: cameraId = " + str + ", intrinsicZoomRatio = " + fFloatValue);
                    }
                    boolValueOf = Boolean.valueOf(fFloatValue < 1.0f);
                } else {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "isUltraWideCamera: could not calculate intrinsic zoom ratio.");
                    }
                }
            }
        }
        return Boolean.valueOf(boolValueOf != null ? boolValueOf.booleanValue() : true);
    }

    @Override // A.M
    public final boolean b() {
        return !((Boolean) this.f22d.getValue()).booleanValue();
    }
}
