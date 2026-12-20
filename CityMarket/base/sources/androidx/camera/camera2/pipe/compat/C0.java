package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CaptureSessionWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
public interface C0 extends E.U, AutoCloseable {

    /* JADX INFO: compiled from: CaptureSessionWrapper.kt */
    public interface a extends A1 {
        void d(@NotNull C0 c10);

        void e(@NotNull C0 c10);

        void g(@NotNull C0 c10);

        void h(@NotNull C0 c10);

        void i(@NotNull C0 c10);

        void k(@NotNull C0 c10);
    }

    boolean D0(@NotNull List<? extends InterfaceC1370f1> list);

    @Nullable
    Integer H(@NotNull CaptureRequest captureRequest, @NotNull C1360c0 c1360c0);

    @Nullable
    Integer H0(@NotNull CaptureRequest captureRequest, @NotNull C1360c0 c1360c0);

    @Nullable
    Integer Q0(@NotNull List list, @NotNull C1360c0 c1360c0);

    @NotNull
    E0 e0();

    @Nullable
    Surface getInputSurface();

    boolean i();

    boolean stopRepeating();

    @Nullable
    Integer x0(@NotNull List list, @NotNull C1360c0 c1360c0);
}
