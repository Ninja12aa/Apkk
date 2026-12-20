package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CaptureCallback.kt */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1357b0 {
    void b(int i10, long j10);

    void c(@NotNull CaptureRequest captureRequest, @NotNull TotalCaptureResult totalCaptureResult, long j10);

    void d(@NotNull CaptureRequest captureRequest, int i10);

    void f(@NotNull CaptureRequest captureRequest, long j10);

    void g(int i10);

    void h(@NotNull CaptureRequest captureRequest, long j10, long j11);
}
