package N;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.DngCreator;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.U;

/* JADX INFO: compiled from: DngImage2Disk.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DngCreator f4827a;

    /* JADX INFO: compiled from: DngImage2Disk.java */
    public static abstract class a {
        public abstract InterfaceC1414b0 a();

        public abstract U.h b();

        public abstract int c();
    }

    public t(CameraCharacteristics cameraCharacteristics, CaptureResult captureResult) {
        this(new DngCreator(cameraCharacteristics, captureResult));
    }

    public t(DngCreator dngCreator) {
        this.f4827a = dngCreator;
    }
}
