package w;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface r {
    Object a();

    int b();

    CameraCaptureSession.StateCallback c();

    List d();

    g e();

    Executor f();

    void g(g gVar);

    void h(CaptureRequest captureRequest);
}
