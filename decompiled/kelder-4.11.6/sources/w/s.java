package w;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface s {
    Executor a();

    Object b();

    int c();

    CameraCaptureSession.StateCallback d();

    List e();

    h f();

    void g(h hVar);

    void h(CaptureRequest captureRequest);
}
