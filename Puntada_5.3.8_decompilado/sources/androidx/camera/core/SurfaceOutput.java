package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.CameraInternal;
import androidx.core.util.Consumer;
import com.google.auto.value.AutoValue;
import java.io.Closeable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface SurfaceOutput extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @RestrictTo
    int getFormat();

    @NonNull
    Matrix getSensorToBufferTransform();

    @NonNull
    Size getSize();

    @NonNull
    Surface getSurface(@NonNull Executor executor, @NonNull Consumer<Event> consumer);

    int getTargets();

    void updateTransformMatrix(@NonNull float[] fArr, @NonNull float[] fArr2);

    @RestrictTo
    void updateTransformMatrix(@NonNull float[] fArr, @NonNull float[] fArr2, boolean z);

    /* renamed from: androidx.camera.core.SurfaceOutput$-CC, reason: invalid class name */
    /* loaded from: classes.dex */
    public abstract /* synthetic */ class CC {
        public static int $default$getFormat(SurfaceOutput surfaceOutput) {
            return 34;
        }

        public static void $default$updateTransformMatrix(SurfaceOutput surfaceOutput, float[] fArr, float[] fArr2, boolean z) {
        }

        public static Matrix $default$getSensorToBufferTransform(SurfaceOutput surfaceOutput) {
            return new Matrix();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Event {
        public abstract int getEventCode();

        public abstract SurfaceOutput getSurfaceOutput();

        public static Event of(int i, SurfaceOutput surfaceOutput) {
            return new AutoValue_SurfaceOutput_Event(i, surfaceOutput);
        }
    }

    @AutoValue
    @RestrictTo
    /* loaded from: classes.dex */
    public static abstract class CameraInputInfo {
        @Nullable
        public abstract CameraInternal getCameraInternal();

        @NonNull
        public abstract Rect getInputCropRect();

        @NonNull
        public abstract Size getInputSize();

        public abstract boolean getMirroring();

        public abstract int getRotationDegrees();

        @NonNull
        public static CameraInputInfo of(@NonNull Size size, @NonNull Rect rect, @Nullable CameraInternal cameraInternal, int i, boolean z) {
            return new AutoValue_SurfaceOutput_CameraInputInfo(size, rect, cameraInternal, i, z);
        }
    }
}
