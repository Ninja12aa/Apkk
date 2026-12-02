package u;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import io.sentry.SentryBaseEvent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g0 extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final CaptureRequest f13248a;

    /* renamed from: b, reason: collision with root package name */
    public final C1750j f13249b;

    public g0(CaptureRequest captureRequest, C1750j c1750j) {
        G5.i.f("forwardedRequest", captureRequest);
        this.f13248a = captureRequest;
        this.f13249b = c1750j;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
        G5.i.f("session", cameraCaptureSession);
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, captureRequest);
        G5.i.f("target", surface);
        this.f13249b.onCaptureBufferLost(cameraCaptureSession, this.f13248a, surface, j);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        G5.i.f("session", cameraCaptureSession);
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, captureRequest);
        G5.i.f("result", totalCaptureResult);
        this.f13249b.onCaptureCompleted(cameraCaptureSession, this.f13248a, totalCaptureResult);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        G5.i.f("session", cameraCaptureSession);
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, captureRequest);
        G5.i.f("failure", captureFailure);
        this.f13249b.onCaptureFailed(cameraCaptureSession, this.f13248a, captureFailure);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        G5.i.f("session", cameraCaptureSession);
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, captureRequest);
        G5.i.f("partialResult", captureResult);
        this.f13249b.onCaptureProgressed(cameraCaptureSession, this.f13248a, captureResult);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i6) {
        G5.i.f("session", cameraCaptureSession);
        this.f13249b.onCaptureSequenceAborted(cameraCaptureSession, i6);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i6, long j) {
        G5.i.f("session", cameraCaptureSession);
        this.f13249b.onCaptureSequenceCompleted(cameraCaptureSession, i6, j);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j6) {
        G5.i.f("session", cameraCaptureSession);
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, captureRequest);
        this.f13249b.onCaptureStarted(cameraCaptureSession, this.f13248a, j, j6);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onReadoutStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j6) {
        G5.i.f("session", cameraCaptureSession);
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, captureRequest);
        this.f13249b.onReadoutStarted(cameraCaptureSession, this.f13248a, j, j6);
    }
}
