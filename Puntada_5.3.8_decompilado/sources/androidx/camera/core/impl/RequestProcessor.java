package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes.dex */
public interface RequestProcessor {

    /* loaded from: classes.dex */
    public interface Request {
        @NonNull
        Config getParameters();

        @NonNull
        List<Integer> getTargetOutputConfigIds();

        int getTemplateId();
    }

    void abortCaptures();

    int setRepeating(@NonNull Request request, @NonNull Callback callback);

    void stopRepeating();

    int submit(@NonNull Request request, @NonNull Callback callback);

    int submit(@NonNull List<Request> list, @NonNull Callback callback);

    /* loaded from: classes.dex */
    public interface Callback {
        void onCaptureBufferLost(@NonNull Request request, long j, int i);

        void onCaptureCompleted(@NonNull Request request, @NonNull CameraCaptureResult cameraCaptureResult);

        void onCaptureFailed(@NonNull Request request, @NonNull CameraCaptureFailure cameraCaptureFailure);

        void onCaptureProgressed(@NonNull Request request, @NonNull CameraCaptureResult cameraCaptureResult);

        void onCaptureSequenceAborted(int i);

        void onCaptureSequenceCompleted(int i, long j);

        void onCaptureStarted(@NonNull Request request, long j, long j2);

        /* renamed from: androidx.camera.core.impl.RequestProcessor$Callback$-CC, reason: invalid class name */
        /* loaded from: classes.dex */
        public abstract /* synthetic */ class CC {
            public static void $default$onCaptureStarted(Callback callback, Request request, long j, long j2) {
            }

            public static void $default$onCaptureProgressed(Callback callback, Request request, CameraCaptureResult cameraCaptureResult) {
            }

            public static void $default$onCaptureCompleted(Callback callback, Request request, CameraCaptureResult cameraCaptureResult) {
            }

            public static void $default$onCaptureFailed(Callback callback, Request request, CameraCaptureFailure cameraCaptureFailure) {
            }

            public static void $default$onCaptureBufferLost(Callback callback, Request request, long j, int i) {
            }

            public static void $default$onCaptureSequenceCompleted(Callback callback, int i, long j) {
            }

            public static void $default$onCaptureSequenceAborted(Callback callback, int i) {
            }
        }
    }
}
