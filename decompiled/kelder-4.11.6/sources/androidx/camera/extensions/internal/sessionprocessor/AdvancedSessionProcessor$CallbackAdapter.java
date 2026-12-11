package androidx.camera.extensions.internal.sessionprocessor;

import D.G0;
import D.H0;
import D.InterfaceC0110v;
import D.r;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.extensions.impl.advanced.RequestProcessorImpl;
import java.util.Objects;
import v0.e;

/* loaded from: classes.dex */
class AdvancedSessionProcessor$CallbackAdapter implements G0 {
    private final RequestProcessorImpl.Callback mCallback;

    public AdvancedSessionProcessor$CallbackAdapter(RequestProcessorImpl.Callback callback) {
        this.mCallback = callback;
    }

    private RequestProcessorImpl.Request getImplRequest(H0 h02) {
        e.a(h02 instanceof AdvancedSessionProcessor$RequestAdapter);
        return ((AdvancedSessionProcessor$RequestAdapter) h02).getImplRequest();
    }

    public void onCaptureBufferLost(H0 h02, long j, int i5) {
        this.mCallback.onCaptureBufferLost(getImplRequest(h02), j, i5);
    }

    public void onCaptureCompleted(H0 h02, InterfaceC0110v interfaceC0110v) {
        CaptureResult o6 = interfaceC0110v.o();
        e.b(o6 instanceof TotalCaptureResult, "CaptureResult in cameraCaptureResult is not a TotalCaptureResult");
        this.mCallback.onCaptureCompleted(getImplRequest(h02), (TotalCaptureResult) o6);
    }

    public void onCaptureFailed(H0 h02, r rVar) {
        rVar.getClass();
        e.b(Objects.nonNull(null), "CameraCaptureFailure does not contain CaptureFailure.");
        this.mCallback.onCaptureFailed(getImplRequest(h02), (CaptureFailure) null);
    }

    public void onCaptureProgressed(H0 h02, InterfaceC0110v interfaceC0110v) {
        CaptureResult o6 = interfaceC0110v.o();
        e.b(o6 != null, "Cannot get CaptureResult from the cameraCaptureResult ");
        this.mCallback.onCaptureProgressed(getImplRequest(h02), o6);
    }

    public void onCaptureSequenceAborted(int i5) {
        this.mCallback.onCaptureSequenceAborted(i5);
    }

    public void onCaptureSequenceCompleted(int i5, long j) {
        this.mCallback.onCaptureSequenceCompleted(i5, j);
    }

    public void onCaptureStarted(H0 h02, long j, long j6) {
        this.mCallback.onCaptureStarted(getImplRequest(h02), j, j6);
    }
}
