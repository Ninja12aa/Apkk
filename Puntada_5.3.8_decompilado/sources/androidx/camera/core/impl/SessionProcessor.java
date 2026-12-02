package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraInfo;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public interface SessionProcessor {
    void abortCapture(int i);

    void deInitSession();

    @Nullable
    Pair<Long, Long> getRealtimeCaptureLatency();

    @NonNull
    Set<Integer> getSupportedCameraOperations();

    @NonNull
    Map<Integer, List<Size>> getSupportedPostviewSize(@NonNull Size size);

    @NonNull
    SessionConfig initSession(@NonNull CameraInfo cameraInfo, @NonNull OutputSurfaceConfiguration outputSurfaceConfiguration);

    void onCaptureSessionEnd();

    void onCaptureSessionStart(@NonNull RequestProcessor requestProcessor);

    void setParameters(@NonNull Config config);

    int startCapture(boolean z, @NonNull TagBundle tagBundle, @NonNull CaptureCallback captureCallback);

    int startRepeating(@NonNull TagBundle tagBundle, @NonNull CaptureCallback captureCallback);

    int startTrigger(@NonNull Config config, @NonNull TagBundle tagBundle, @NonNull CaptureCallback captureCallback);

    void stopRepeating();

    /* renamed from: androidx.camera.core.impl.SessionProcessor$-CC, reason: invalid class name */
    /* loaded from: classes.dex */
    public abstract /* synthetic */ class CC {
        public static int $default$startTrigger(SessionProcessor sessionProcessor, Config config, TagBundle tagBundle, CaptureCallback captureCallback) {
            return -1;
        }

        public static Pair $default$getRealtimeCaptureLatency(SessionProcessor sessionProcessor) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public interface CaptureCallback {
        void onCaptureCompleted(long j, int i, @NonNull CameraCaptureResult cameraCaptureResult);

        void onCaptureFailed(int i);

        void onCaptureProcessProgressed(int i);

        void onCaptureProcessStarted(int i);

        void onCaptureSequenceAborted(int i);

        void onCaptureSequenceCompleted(int i);

        void onCaptureStarted(int i, long j);

        /* renamed from: androidx.camera.core.impl.SessionProcessor$CaptureCallback$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            public static void $default$onCaptureStarted(CaptureCallback captureCallback, int i, long j) {
            }

            public static void $default$onCaptureProcessStarted(CaptureCallback captureCallback, int i) {
            }

            public static void $default$onCaptureFailed(CaptureCallback captureCallback, int i) {
            }

            public static void $default$onCaptureSequenceCompleted(CaptureCallback captureCallback, int i) {
            }

            public static void $default$onCaptureSequenceAborted(CaptureCallback captureCallback, int i) {
            }

            public static void $default$onCaptureCompleted(CaptureCallback captureCallback, long j, int i, CameraCaptureResult cameraCaptureResult) {
            }

            public static void $default$onCaptureProcessProgressed(CaptureCallback captureCallback, int i) {
            }
        }
    }
}
