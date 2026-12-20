package O;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.camera.core.impl.SessionConfig;
import java.util.Collections;

/* JADX INFO: compiled from: SessionProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface l0 {
    static Range a() {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        for (Pair pair : Collections.emptyList()) {
            if (((CameraCharacteristics.Key) pair.first).equals(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE)) {
                return (Range) pair.second;
            }
        }
        return null;
    }

    static Pair c() {
        return Pair.create(0, 0);
    }

    static int[] e() {
        for (Pair pair : Collections.emptyList()) {
            if (((CameraCharacteristics.Key) pair.first).equals(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) {
                return (int[]) pair.second;
            }
        }
        return null;
    }

    void b();

    SessionConfig d();
}
