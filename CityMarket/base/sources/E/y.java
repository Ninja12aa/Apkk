package E;

import android.hardware.camera2.CaptureResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Frames.kt */
/* JADX INFO: loaded from: classes.dex */
public interface y extends androidx.camera.camera2.pipe.q, U {
    long M0();

    Object Q(@NotNull CaptureResult.Key key);

    @Nullable
    <T> T f0(@NotNull CaptureResult.Key<T> key);
}
