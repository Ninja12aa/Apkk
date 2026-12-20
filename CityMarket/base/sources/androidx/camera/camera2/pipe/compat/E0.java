package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CameraDeviceWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
public interface E0 extends E.U, F.a {
    void C0();

    void D();

    boolean F0(@NotNull InputConfiguration inputConfiguration, @NotNull ArrayList arrayList, @NotNull CaptureSessionState captureSessionState);

    boolean L(@NotNull List<? extends Surface> list, @NotNull C0.a aVar);

    @Nullable
    CaptureRequest.Builder M(int i10);

    boolean P0(@NotNull C1361c1 c1361c1, @NotNull List list, @NotNull CaptureSessionState captureSessionState);

    @NotNull
    String b();

    boolean b0(@NotNull C1355a1 c1355a1);

    boolean g0(@NotNull y1 y1Var);

    boolean k(@NotNull List list, @NotNull CaptureSessionState captureSessionState);

    @Nullable
    CaptureRequest.Builder o(@NotNull TotalCaptureResult totalCaptureResult);

    boolean q0(@NotNull ArrayList arrayList, @NotNull CaptureSessionState captureSessionState);
}
