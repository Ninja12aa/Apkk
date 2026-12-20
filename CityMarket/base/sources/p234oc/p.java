package p234oc;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import android.util.SizeF;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileScannerCameraLensSelector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007J\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0007J\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0007J%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070!2\u0006\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010%J\u0015\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020#¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020)2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Ldev/steenbakker/mobile_scanner/MobileScannerCameraLensSelector;", "", "<init>", "()V", "TAG", "", "LENS_TYPE_NORMAL", "", "LENS_TYPE_WIDE", "LENS_TYPE_ZOOM", "LENS_TYPE_ANY", "FULL_FRAME_DIAGONAL_MM", "", "EQUIVALENT_35MM_WIDE_THRESHOLD", "EQUIVALENT_35MM_ZOOM_THRESHOLD", "calculate35mmEquivalent", "focalLengthMm", "sensorWidthMm", "sensorHeightMm", "sensorSize", "Landroid/util/SizeF;", "classifyLensType", "equivalent35mm", "(FLandroid/util/SizeF;)Ljava/lang/Integer;", "matchesLensType", "", "lensType", "getLensTypeFromCharacteristics", "characteristics", "Landroid/hardware/camera2/CameraCharacteristics;", "(Landroid/hardware/camera2/CameraCharacteristics;)Ljava/lang/Integer;", "getLensTypeName", "getSupportedLenses", "", "cameraManager", "Landroid/hardware/camera2/CameraManager;", "facing", "(Landroid/hardware/camera2/CameraManager;Ljava/lang/Integer;)Ljava/util/Set;", "getBestCloseRangeScanningLens", "(Landroid/hardware/camera2/CameraManager;)Ljava/lang/Integer;", "selectCamera", "Landroidx/camera/core/CameraSelector;", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p f34078a = new p();

    private p() {
    }

    public static int a(float f10, @NotNull SizeF sensorSize) {
        Intrinsics.checkNotNullParameter(sensorSize, "sensorSize");
        float width = sensorSize.getWidth();
        float height = sensorSize.getHeight();
        if (width <= 0.0f || height <= 0.0f || f10 < 0.0f) {
            return -1;
        }
        return (int) ((43.27f / ((float) Math.sqrt((height * height) + (width * width)))) * f10);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005c A[Catch: Exception -> 0x005a, TryCatch #0 {Exception -> 0x005a, blocks: (B:14:0x002a, B:16:0x0037, B:18:0x0044, B:21:0x0053, B:26:0x005c, B:28:0x0073, B:33:0x007a, B:43:0x0095, B:46:0x009d), top: B:50:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d A[Catch: Exception -> 0x005a, TRY_LEAVE, TryCatch #0 {Exception -> 0x005a, blocks: (B:14:0x002a, B:16:0x0037, B:18:0x0044, B:21:0x0053, B:26:0x005c, B:28:0x0073, B:33:0x007a, B:43:0x0095, B:46:0x009d), top: B:50:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0 A[SYNTHETIC] */
    @NotNull
    public static LinkedHashSet b(@NotNull CameraManager cameraManager, @Nullable Integer num) {
        float[] fArr;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Integer num2 = (num != null && num.intValue() == 0) ? 0 : (num != null && num.intValue() == 1) ? 1 : null;
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
            for (String str : cameraIdList) {
                CameraCharacteristics characteristics = cameraManager.getCameraCharacteristics(str);
                Intrinsics.checkNotNullExpressionValue(characteristics, "getCameraCharacteristics(...)");
                if (num2 != null) {
                    Integer num3 = (Integer) characteristics.get(CameraCharacteristics.LENS_FACING);
                    int iIntValue = num2.intValue();
                    if (num3 != null && num3.intValue() == iIntValue) {
                        Intrinsics.checkNotNullParameter(characteristics, "characteristics");
                        fArr = (float[]) characteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
                        SizeF sensorSize = (SizeF) characteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
                        if (fArr != null || fArr.length == 0 || sensorSize == null) {
                            numValueOf = null;
                        } else {
                            float f10 = fArr[0];
                            Intrinsics.checkNotNullParameter(sensorSize, "sensorSize");
                            int iA = a(f10, sensorSize);
                            if (iA < 0) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf(iA < 20 ? 1 : iA <= 35 ? 0 : 2);
                            }
                        }
                        if (numValueOf != null) {
                            linkedHashSet.add(numValueOf);
                        }
                    }
                } else {
                    Intrinsics.checkNotNullParameter(characteristics, "characteristics");
                    fArr = (float[]) characteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
                    SizeF sensorSize2 = (SizeF) characteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
                    if (fArr != null) {
                        numValueOf = null;
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        linkedHashSet.add(numValueOf);
                    }
                }
            }
        } catch (Exception e10) {
            Log.e("MobileScannerLensSelector", "Failed to enumerate cameras", e10);
        }
        return linkedHashSet;
    }
}
