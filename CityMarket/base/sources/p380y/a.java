package p380y;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Range;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.UseCaseCameraRequestControl;
import androidx.camera.camera2.pipe.compat.C;
import androidx.camera.camera2.pipe.g;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.I;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.M;

/* JADX INFO: compiled from: ZoomCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ly/a;", "Ly/s;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "Landroid/util/Range;", "", "range", "<init>", "(Landroidx/camera/camera2/impl/q;Landroid/util/Range;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f37592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Range<Float> f37593b;

    public a(@NotNull InterfaceC1334q cameraProperties, @NotNull Range<Float> range) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(range, "range");
        this.f37592a = cameraProperties;
        this.f37593b = range;
    }

    @Override // p380y.s
    public final float a() {
        Object upper = this.f37593b.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
        return ((Number) upper).floatValue();
    }

    @Override // p380y.s
    public final float b() {
        Object lower = this.f37593b.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        return ((Number) lower).floatValue();
    }

    @Override // p380y.s
    @NotNull
    public final M<Unit> c(float f10, @NotNull UseCaseCameraRequestControl requestControl) {
        Intrinsics.checkNotNullParameter(requestControl, "requestControl");
        float fB = b();
        if (f10 > a() || fB > f10) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        LinkedHashMap parameters = I.i(new Pair(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(f10)));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            g.a aVar = g.f13131T2;
            g cameraMetadata = this.f37592a.getF12302c();
            aVar.getClass();
            Intrinsics.checkNotNullParameter(cameraMetadata, "<this>");
            if (i10 >= 34) {
                int i11 = C.f12497a;
                Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
                CameraCharacteristics.Key CONTROL_AVAILABLE_SETTINGS_OVERRIDES = CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES;
                Intrinsics.checkNotNullExpressionValue(CONTROL_AVAILABLE_SETTINGS_OVERRIDES, "CONTROL_AVAILABLE_SETTINGS_OVERRIDES");
                int[] iArr = (int[]) cameraMetadata.l0(CONTROL_AVAILABLE_SETTINGS_OVERRIDES);
                if (iArr != null && C2978n.o(iArr, 1)) {
                    int i12 = c.f37595a;
                    Intrinsics.checkNotNullParameter(parameters, "parameters");
                    parameters.put(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
                }
            }
        }
        return UseCaseCameraRequestControl.i(requestControl, parameters);
    }

    @Override // p380y.s
    @NotNull
    public final Rect d() {
        g f12302c = this.f37592a.getF12302c();
        CameraCharacteristics.Key SENSOR_INFO_ACTIVE_ARRAY_SIZE = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_ACTIVE_ARRAY_SIZE, "SENSOR_INFO_ACTIVE_ARRAY_SIZE");
        Object objL0 = f12302c.l0(SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        Intrinsics.c(objL0);
        return (Rect) objL0;
    }

    @Override // p380y.s
    @NotNull
    public final M<Unit> e(@NotNull UseCaseCameraRequestControl requestControl) {
        Intrinsics.checkNotNullParameter(requestControl, "requestControl");
        CaptureRequest.Key CONTROL_ZOOM_RATIO = CaptureRequest.CONTROL_ZOOM_RATIO;
        Intrinsics.checkNotNullExpressionValue(CONTROL_ZOOM_RATIO, "CONTROL_ZOOM_RATIO");
        ArrayList arrayListI = p.i(CONTROL_ZOOM_RATIO);
        if (Build.VERSION.SDK_INT >= 34) {
            CaptureRequest.Key CONTROL_SETTINGS_OVERRIDE = CaptureRequest.CONTROL_SETTINGS_OVERRIDE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_SETTINGS_OVERRIDE, "CONTROL_SETTINGS_OVERRIDE");
            arrayListI.add(CONTROL_SETTINGS_OVERRIDE);
        }
        return requestControl.e(arrayListI, UseCaseCameraRequestControl.Type.DEFAULT);
    }
}
