package p380y;

import C.k;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.UseCaseCameraRequestControl;
import androidx.camera.core.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.M;

/* JADX INFO: compiled from: ZoomCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ly/g;", "Ly/s;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "<init>", "(Landroidx/camera/camera2/impl/q;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f37602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Rect f37603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Rect f37604c;

    public g(@NotNull InterfaceC1334q cameraProperties) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        this.f37602a = cameraProperties;
        androidx.camera.camera2.pipe.g f12302c = cameraProperties.getF12302c();
        CameraCharacteristics.Key SENSOR_INFO_ACTIVE_ARRAY_SIZE = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_ACTIVE_ARRAY_SIZE, "SENSOR_INFO_ACTIVE_ARRAY_SIZE");
        Object objL0 = f12302c.l0(SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        Intrinsics.c(objL0);
        this.f37604c = (Rect) objL0;
    }

    @Override // p380y.s
    public final float a() {
        androidx.camera.camera2.pipe.g f12302c = this.f37602a.getF12302c();
        CameraCharacteristics.Key SCALER_AVAILABLE_MAX_DIGITAL_ZOOM = CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM;
        Intrinsics.checkNotNullExpressionValue(SCALER_AVAILABLE_MAX_DIGITAL_ZOOM, "SCALER_AVAILABLE_MAX_DIGITAL_ZOOM");
        Float f10 = (Float) f12302c.B0(SCALER_AVAILABLE_MAX_DIGITAL_ZOOM, Float.valueOf(1.0f));
        k kVar = k.f909a;
        Intrinsics.c(f10);
        float fFloatValue = f10.floatValue();
        kVar.getClass();
        if (!k.a(fFloatValue)) {
            return f10.floatValue();
        }
        String str = C1306c.f12063a;
        if (h0.e(5, "CXCP")) {
            Log.w(C1306c.f12063a, "Invalid max zoom ratio of " + f10 + " detected, defaulting to 1.0f");
        }
        return 1.0f;
    }

    @Override // p380y.s
    public final float b() {
        return 1.0f;
    }

    @Override // p380y.s
    @NotNull
    public final M<Unit> c(float f10, @NotNull UseCaseCameraRequestControl requestControl) {
        Intrinsics.checkNotNullParameter(requestControl, "requestControl");
        k.f909a.getClass();
        if (k.a(f10)) {
            String str = C1306c.f12063a;
            if (h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "ZoomCompat: Invalid zoom ratio of 0.0f passed in, defaulting to 1.0f");
            }
            f10 = 1.0f;
        }
        Rect rect = this.f37604c;
        float fWidth = rect.width() / f10;
        float fHeight = rect.height() / f10;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        Rect rect2 = new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
        this.f37603b = rect2;
        return UseCaseCameraRequestControl.i(requestControl, H.d(new Pair(CaptureRequest.SCALER_CROP_REGION, rect2)));
    }

    @Override // p380y.s
    @NotNull
    public final Rect d() {
        Rect rect = this.f37603b;
        return rect == null ? this.f37604c : rect;
    }

    @Override // p380y.s
    @NotNull
    public final M<Unit> e(@NotNull UseCaseCameraRequestControl requestControl) {
        Intrinsics.checkNotNullParameter(requestControl, "requestControl");
        return requestControl.e(C2979o.c(CaptureRequest.SCALER_CROP_REGION), UseCaseCameraRequestControl.Type.DEFAULT);
    }
}
