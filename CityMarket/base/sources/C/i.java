package C;

import E.C0575p;
import E.InterfaceC0572m;
import Q.r;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntrinsicZoomCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LC/i;", "LC/h;", "LE/m;", "cameraDevices", "<init>", "(LE/m;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC0572m f903a;

    public i(@NotNull InterfaceC0572m cameraDevices) {
        Intrinsics.checkNotNullParameter(cameraDevices, "cameraDevices");
        this.f903a = cameraDevices;
    }

    public static int b(float f10, float f11) {
        D0.f.a("Focal length should be positive.", f10 > 0.0f);
        D0.f.a("Sensor length should be positive.", f11 > 0.0f);
        int degrees = (int) Math.toDegrees(Math.atan(f11 / (2 * f10)) * ((double) 2));
        D0.f.c(degrees, 0, 360, "The provided focal length and sensor length result in an invalid view angle degrees.");
        return degrees;
    }

    public static float d(androidx.camera.camera2.pipe.g gVar) {
        CameraCharacteristics.Key LENS_INFO_AVAILABLE_FOCAL_LENGTHS = CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS;
        Intrinsics.checkNotNullExpressionValue(LENS_INFO_AVAILABLE_FOCAL_LENGTHS, "LENS_INFO_AVAILABLE_FOCAL_LENGTHS");
        Object objL0 = gVar.l0(LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        D0.f.f(objL0, "The focal lengths can not be empty.");
        Intrinsics.checkNotNullExpressionValue(objL0, "checkNotNull(...)");
        float[] fArr = (float[]) objL0;
        D0.f.g("The focal lengths can not be empty.", !(fArr.length == 0));
        return fArr[0];
    }

    public static float e(androidx.camera.camera2.pipe.g gVar) {
        CameraCharacteristics.Key SENSOR_INFO_PHYSICAL_SIZE = CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_PHYSICAL_SIZE, "SENSOR_INFO_PHYSICAL_SIZE");
        Object objL0 = gVar.l0(SENSOR_INFO_PHYSICAL_SIZE);
        D0.f.f(objL0, "The sensor size can't be null.");
        Intrinsics.checkNotNullExpressionValue(objL0, "checkNotNull(...)");
        SizeF sizeF = (SizeF) objL0;
        CameraCharacteristics.Key SENSOR_INFO_ACTIVE_ARRAY_SIZE = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_ACTIVE_ARRAY_SIZE, "SENSOR_INFO_ACTIVE_ARRAY_SIZE");
        Object objL1 = gVar.l0(SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        D0.f.f(objL1, "The sensor orientation can't be null.");
        Intrinsics.checkNotNullExpressionValue(objL1, "checkNotNull(...)");
        CameraCharacteristics.Key SENSOR_INFO_PIXEL_ARRAY_SIZE = CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_PIXEL_ARRAY_SIZE, "SENSOR_INFO_PIXEL_ARRAY_SIZE");
        Object objL2 = gVar.l0(SENSOR_INFO_PIXEL_ARRAY_SIZE);
        D0.f.f(objL2, "The active array size can't be null.");
        Intrinsics.checkNotNullExpressionValue(objL2, "checkNotNull(...)");
        Size size = (Size) objL2;
        CameraCharacteristics.Key SENSOR_ORIENTATION = CameraCharacteristics.SENSOR_ORIENTATION;
        Intrinsics.checkNotNullExpressionValue(SENSOR_ORIENTATION, "SENSOR_ORIENTATION");
        Object objL3 = gVar.l0(SENSOR_ORIENTATION);
        D0.f.f(objL3, "The pixel array size can't be null.");
        Intrinsics.checkNotNullExpressionValue(objL3, "checkNotNull(...)");
        int iIntValue = ((Number) objL3).intValue();
        Size sizeG = r.g((Rect) objL1);
        Intrinsics.checkNotNullExpressionValue(sizeG, "rectToSize(...)");
        if (r.d(iIntValue)) {
            SizeF sizeF2 = new SizeF(sizeF.getHeight(), sizeF.getWidth());
            Intrinsics.checkNotNullExpressionValue(sizeF2, "reverseSizeF(...)");
            Size size2 = new Size(sizeG.getHeight(), sizeG.getWidth());
            Intrinsics.checkNotNullExpressionValue(size2, "reverseSize(...)");
            Size size3 = new Size(size.getHeight(), size.getWidth());
            Intrinsics.checkNotNullExpressionValue(size3, "reverseSize(...)");
            sizeG = size2;
            size = size3;
            sizeF = sizeF2;
        }
        return (sizeF.getWidth() * sizeG.getWidth()) / size.getWidth();
    }

    @Override // C.h
    @Nullable
    public final Float a(@NotNull androidx.camera.camera2.pipe.g cameraMetadata) {
        Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
        try {
            try {
                return Float.valueOf(c(cameraMetadata) / b(d(cameraMetadata), e(cameraMetadata)));
            } catch (Exception e10) {
                throw new IllegalStateException("Failed to get a valid view angle", e10);
            }
        } catch (Exception e11) {
            G.i.f2339a.getClass();
            if (G.i.f2343e) {
                Log.e("CXCP", "Failed to get the intrinsic zoom ratio", e11);
            }
            return null;
        }
    }

    public final int c(androidx.camera.camera2.pipe.g gVar) {
        InterfaceC0572m interfaceC0572m = this.f903a;
        try {
            List<C0575p> listB = interfaceC0572m.b(null);
            D0.f.f(listB, "Failed to get available camera IDs");
            Intrinsics.checkNotNullExpressionValue(listB, "checkNotNull(...)");
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                String str = ((C0575p) it.next()).f1442a;
                androidx.camera.camera2.pipe.g gVarC = interfaceC0572m.c(str, null);
                D0.f.f(gVarC, "Failed to get CameraMetadata for " + ((Object) C0575p.c(str)));
                Intrinsics.checkNotNullExpressionValue(gVarC, "checkNotNull(...)");
                CameraCharacteristics.Key LENS_FACING = CameraCharacteristics.LENS_FACING;
                Intrinsics.checkNotNullExpressionValue(LENS_FACING, "LENS_FACING");
                Object objL0 = gVarC.l0(LENS_FACING);
                D0.f.f(objL0, "Failed to get CameraCharacteristics.LENS_FACING for " + ((Object) C0575p.c(str)));
                Intrinsics.checkNotNullExpressionValue(objL0, "checkNotNull(...)");
                int iIntValue = ((Number) objL0).intValue();
                Intrinsics.checkNotNullExpressionValue(LENS_FACING, "LENS_FACING");
                Object objL1 = gVar.l0(LENS_FACING);
                D0.f.f(objL1, "Failed to get the required LENS_FACING for " + ((Object) C0575p.c(gVar.c())));
                Intrinsics.checkNotNullExpressionValue(objL1, "checkNotNull(...)");
                if (iIntValue == ((Number) objL1).intValue()) {
                    return b(d(gVarC), e(gVarC));
                }
            }
            throw new IllegalStateException("Could not find the default camera for " + ((Object) C0575p.c(gVar.c())));
        } catch (Exception e10) {
            throw new IllegalStateException("Failed to get a valid view angle", e10);
        }
    }
}
