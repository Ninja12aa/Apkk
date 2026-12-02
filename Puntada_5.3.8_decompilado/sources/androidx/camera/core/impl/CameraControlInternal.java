package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.imagecapture.CameraCapturePipeline;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public interface CameraControlInternal extends CameraControl {

    @NonNull
    public static final CameraControlInternal DEFAULT_EMPTY_INSTANCE = new CameraControlInternal() { // from class: androidx.camera.core.impl.CameraControlInternal.2
        @Override // androidx.camera.core.impl.CameraControlInternal
        public void addInteropConfig(Config config) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void addZslConfig(SessionConfig.Builder builder) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void clearInteropConfig() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ void decrementVideoUsage() {
            CC.$default$decrementVideoUsage(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ ListenableFuture getCameraCapturePipelineAsync(int i, int i2) {
            return CC.$default$getCameraCapturePipelineAsync(this, i, i2);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public int getFlashMode() {
            return 2;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ CameraControlInternal getImplementation() {
            return CC.$default$getImplementation(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public Config getInteropConfig() {
            return null;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ void incrementVideoUsage() {
            CC.$default$incrementVideoUsage(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ boolean isInVideoUsage() {
            return CC.$default$isInVideoUsage(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public boolean isZslDisabledByByUserCaseConfig() {
            return false;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void setFlashMode(int i) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ void setScreenFlash(ImageCapture.ScreenFlash screenFlash) {
            CC.$default$setScreenFlash(this, screenFlash);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void setZslDisabledByUserCaseConfig(boolean z) {
        }

        AnonymousClass2() {
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture enableTorch(boolean z) {
            return Futures.immediateFuture(null);
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture setExposureCompensationIndex(int i) {
            return Futures.immediateFuture(0);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public ListenableFuture submitStillCaptureRequests(List list, int i, int i2) {
            return Futures.immediateFuture(Collections.emptyList());
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public SessionConfig getSessionConfig() {
            return SessionConfig.defaultEmptySessionConfig();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public Rect getSensorRect() {
            return new Rect();
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture startFocusAndMetering(FocusMeteringAction focusMeteringAction) {
            return Futures.immediateFuture(FocusMeteringResult.emptyInstance());
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture cancelFocusAndMetering() {
            return Futures.immediateFuture(null);
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture setZoomRatio(float f) {
            return Futures.immediateFuture(null);
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture setLinearZoom(float f) {
            return Futures.immediateFuture(null);
        }
    };

    /* loaded from: classes.dex */
    public interface ControlUpdateCallback {
        void onCameraControlCaptureRequests(List list);

        void onCameraControlUpdateSessionConfig();
    }

    void addInteropConfig(@NonNull Config config);

    void addZslConfig(@NonNull SessionConfig.Builder builder);

    void clearInteropConfig();

    void decrementVideoUsage();

    @NonNull
    ListenableFuture<CameraCapturePipeline> getCameraCapturePipelineAsync(int i, int i2);

    int getFlashMode();

    @NonNull
    CameraControlInternal getImplementation();

    @NonNull
    Config getInteropConfig();

    @NonNull
    Rect getSensorRect();

    @NonNull
    SessionConfig getSessionConfig();

    void incrementVideoUsage();

    @VisibleForTesting
    boolean isInVideoUsage();

    boolean isZslDisabledByByUserCaseConfig();

    void setFlashMode(int i);

    void setScreenFlash(@Nullable ImageCapture.ScreenFlash screenFlash);

    void setZslDisabledByUserCaseConfig(boolean z);

    @NonNull
    ListenableFuture<List<Void>> submitStillCaptureRequests(@NonNull List<CaptureConfig> list, int i, int i2);

    /* renamed from: androidx.camera.core.impl.CameraControlInternal$-CC */
    /* loaded from: classes.dex */
    public abstract /* synthetic */ class CC {
        public static void $default$setScreenFlash(CameraControlInternal cameraControlInternal, ImageCapture.ScreenFlash screenFlash) {
        }

        public static ListenableFuture $default$getCameraCapturePipelineAsync(CameraControlInternal cameraControlInternal, int i, int i2) {
            return Futures.immediateFuture(new CameraCapturePipeline() { // from class: androidx.camera.core.impl.CameraControlInternal.1
                AnonymousClass1() {
                }

                @Override // androidx.camera.core.imagecapture.CameraCapturePipeline
                public ListenableFuture invokePreCapture() {
                    return Futures.immediateFuture(null);
                }

                @Override // androidx.camera.core.imagecapture.CameraCapturePipeline
                public ListenableFuture invokePostCapture() {
                    return Futures.immediateFuture(null);
                }
            });
        }

        public static CameraControlInternal $default$getImplementation(CameraControlInternal cameraControlInternal) {
            return cameraControlInternal;
        }

        public static void $default$incrementVideoUsage(CameraControlInternal cameraControlInternal) {
        }

        public static void $default$decrementVideoUsage(CameraControlInternal cameraControlInternal) {
        }

        public static boolean $default$isInVideoUsage(CameraControlInternal cameraControlInternal) {
            return false;
        }
    }

    /* renamed from: androidx.camera.core.impl.CameraControlInternal$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements CameraCapturePipeline {
        AnonymousClass1() {
        }

        @Override // androidx.camera.core.imagecapture.CameraCapturePipeline
        public ListenableFuture invokePreCapture() {
            return Futures.immediateFuture(null);
        }

        @Override // androidx.camera.core.imagecapture.CameraCapturePipeline
        public ListenableFuture invokePostCapture() {
            return Futures.immediateFuture(null);
        }
    }

    /* renamed from: androidx.camera.core.impl.CameraControlInternal$2 */
    /* loaded from: classes.dex */
    class AnonymousClass2 implements CameraControlInternal {
        @Override // androidx.camera.core.impl.CameraControlInternal
        public void addInteropConfig(Config config) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void addZslConfig(SessionConfig.Builder builder) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void clearInteropConfig() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ void decrementVideoUsage() {
            CC.$default$decrementVideoUsage(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ ListenableFuture getCameraCapturePipelineAsync(int i, int i2) {
            return CC.$default$getCameraCapturePipelineAsync(this, i, i2);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public int getFlashMode() {
            return 2;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ CameraControlInternal getImplementation() {
            return CC.$default$getImplementation(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public Config getInteropConfig() {
            return null;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ void incrementVideoUsage() {
            CC.$default$incrementVideoUsage(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ boolean isInVideoUsage() {
            return CC.$default$isInVideoUsage(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public boolean isZslDisabledByByUserCaseConfig() {
            return false;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void setFlashMode(int i) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public /* synthetic */ void setScreenFlash(ImageCapture.ScreenFlash screenFlash) {
            CC.$default$setScreenFlash(this, screenFlash);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void setZslDisabledByUserCaseConfig(boolean z) {
        }

        AnonymousClass2() {
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture enableTorch(boolean z) {
            return Futures.immediateFuture(null);
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture setExposureCompensationIndex(int i) {
            return Futures.immediateFuture(0);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public ListenableFuture submitStillCaptureRequests(List list, int i, int i2) {
            return Futures.immediateFuture(Collections.emptyList());
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public SessionConfig getSessionConfig() {
            return SessionConfig.defaultEmptySessionConfig();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public Rect getSensorRect() {
            return new Rect();
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture startFocusAndMetering(FocusMeteringAction focusMeteringAction) {
            return Futures.immediateFuture(FocusMeteringResult.emptyInstance());
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture cancelFocusAndMetering() {
            return Futures.immediateFuture(null);
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture setZoomRatio(float f) {
            return Futures.immediateFuture(null);
        }

        @Override // androidx.camera.core.CameraControl
        public ListenableFuture setLinearZoom(float f) {
            return Futures.immediateFuture(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class CameraControlException extends Exception {
        private CameraCaptureFailure mCameraCaptureFailure;

        public CameraControlException(CameraCaptureFailure cameraCaptureFailure) {
            this.mCameraCaptureFailure = cameraCaptureFailure;
        }
    }
}
