package u;

import D.AbstractC0097o;
import D.Q0;
import D.V0;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: u.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1752D extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11861a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11862b;

    public C1752D(AbstractC0097o abstractC0097o) {
        this.f11861a = 1;
        if (abstractC0097o == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.f11862b = abstractC0097o;
    }

    public static int a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof V0) && (num = (Integer) ((V0) captureRequest.getTag()).f1006a.get("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
        switch (this.f11861a) {
            case 0:
                Iterator it = ((ArrayList) this.f11862b).iterator();
                while (it.hasNext()) {
                    CaptureRequest captureRequest2 = captureRequest;
                    Surface surface2 = surface;
                    long j6 = j;
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureBufferLost(cameraCaptureSession, captureRequest2, surface2, j6);
                    captureRequest = captureRequest2;
                    surface = surface2;
                    j = j6;
                }
                break;
            default:
                super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        V0 v02;
        switch (this.f11861a) {
            case 0:
                Iterator it = ((ArrayList) this.f11862b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
                return;
            case 1:
                super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                Object tag = captureRequest.getTag();
                if (tag != null) {
                    v0.e.b(tag instanceof V0, "The tagBundle object from the CaptureResult is not a TagBundle object.");
                    v02 = (V0) tag;
                } else {
                    v02 = V0.f1005b;
                }
                ((AbstractC0097o) this.f11862b).b(a(captureRequest), new n2.g(7, v02, totalCaptureResult));
                return;
            default:
                synchronized (((e0) this.f11862b).f11946a) {
                    try {
                        Q0 q0 = ((e0) this.f11862b).f11951f;
                        if (q0 == null) {
                            return;
                        }
                        D.O o6 = q0.f976g;
                        B5.a.b("CaptureSession", "Submit FLASH_MODE_OFF request");
                        e0 e0Var = (e0) this.f11862b;
                        e0Var.f11958n.getClass();
                        e0Var.j(Collections.singletonList(K.b.b(o6)));
                        return;
                    } finally {
                    }
                }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        switch (this.f11861a) {
            case 0:
                Iterator it = ((ArrayList) this.f11862b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                }
                break;
            case 1:
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                ((AbstractC0097o) this.f11862b).c(a(captureRequest), new D.r());
                break;
            default:
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        switch (this.f11861a) {
            case 0:
                Iterator it = ((ArrayList) this.f11862b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                }
                break;
            default:
                super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i5) {
        switch (this.f11861a) {
            case 0:
                Iterator it = ((ArrayList) this.f11862b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureSequenceAborted(cameraCaptureSession, i5);
                }
                break;
            default:
                super.onCaptureSequenceAborted(cameraCaptureSession, i5);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i5, long j) {
        switch (this.f11861a) {
            case 0:
                Iterator it = ((ArrayList) this.f11862b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureSequenceCompleted(cameraCaptureSession, i5, j);
                }
                break;
            default:
                super.onCaptureSequenceCompleted(cameraCaptureSession, i5, j);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j6) {
        switch (this.f11861a) {
            case 0:
                Iterator it = ((ArrayList) this.f11862b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureStarted(cameraCaptureSession, captureRequest, j, j6);
                }
                break;
            case 1:
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j6);
                ((AbstractC0097o) this.f11862b).d(a(captureRequest));
                break;
            default:
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j6);
                break;
        }
    }

    public C1752D(List list) {
        this.f11861a = 0;
        this.f11862b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.CaptureCallback captureCallback = (CameraCaptureSession.CaptureCallback) it.next();
            if (!(captureCallback instanceof C1753E)) {
                ((ArrayList) this.f11862b).add(captureCallback);
            }
        }
    }

    public C1752D(e0 e0Var) {
        this.f11861a = 2;
        this.f11862b = e0Var;
    }
}
