package androidx.camera.core;

import android.util.Range;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.core.internal.compat.MediaActionSoundCompat;
import androidx.lifecycle.LiveData;
import java.util.Set;

/* loaded from: classes.dex */
public interface CameraInfo {

    @NonNull
    @RestrictTo
    public static final String IMPLEMENTATION_TYPE_CAMERA2 = "androidx.camera.camera2";

    @NonNull
    @RestrictTo
    public static final String IMPLEMENTATION_TYPE_CAMERA2_LEGACY = "androidx.camera.camera2.legacy";

    @NonNull
    @RestrictTo
    public static final String IMPLEMENTATION_TYPE_FAKE = "androidx.camera.fake";

    @NonNull
    @RestrictTo
    public static final String IMPLEMENTATION_TYPE_UNKNOWN = "<unknown>";

    @RestrictTo
    public static final float INTRINSIC_ZOOM_RATIO_UNKNOWN = 1.0f;

    @NonNull
    CameraSelector getCameraSelector();

    @NonNull
    LiveData<CameraState> getCameraState();

    @NonNull
    ExposureState getExposureState();

    @NonNull
    @RestrictTo
    String getImplementationType();

    @FloatRange
    float getIntrinsicZoomRatio();

    int getLensFacing();

    @NonNull
    Set<CameraInfo> getPhysicalCameraInfos();

    int getSensorRotationDegrees();

    int getSensorRotationDegrees(int i);

    @NonNull
    Set<Range<Integer>> getSupportedFrameRateRanges();

    @NonNull
    LiveData<Integer> getTorchState();

    @NonNull
    LiveData<ZoomState> getZoomState();

    boolean hasFlashUnit();

    boolean isFocusMeteringSupported(@NonNull FocusMeteringAction focusMeteringAction);

    boolean isLogicalMultiCameraSupported();

    @RestrictTo
    boolean isPrivateReprocessingSupported();

    boolean isZslSupported();

    @NonNull
    Set<DynamicRange> querySupportedDynamicRanges(@NonNull Set<DynamicRange> set);

    /* renamed from: androidx.camera.core.CameraInfo$-CC, reason: invalid class name */
    /* loaded from: classes.dex */
    public abstract /* synthetic */ class CC {
        public static boolean mustPlayShutterSound() {
            return MediaActionSoundCompat.mustPlayShutterSound();
        }

        public static int $default$getLensFacing(CameraInfo cameraInfo) {
            return -1;
        }

        public static float $default$getIntrinsicZoomRatio(CameraInfo cameraInfo) {
            return 1.0f;
        }

        public static boolean $default$isFocusMeteringSupported(CameraInfo cameraInfo, FocusMeteringAction focusMeteringAction) {
            return false;
        }

        public static boolean $default$isZslSupported(CameraInfo cameraInfo) {
            return false;
        }

        public static boolean $default$isLogicalMultiCameraSupported(CameraInfo cameraInfo) {
            return false;
        }

        public static boolean $default$isPrivateReprocessingSupported(CameraInfo cameraInfo) {
            return false;
        }
    }
}
