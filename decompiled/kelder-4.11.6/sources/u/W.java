package u;

import android.hardware.camera2.CameraCaptureSession;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class W extends CameraCaptureSession.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11921a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11922b;

    public /* synthetic */ W(int i5, Object obj) {
        this.f11921a = i5;
        this.f11922b = obj;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        switch (this.f11921a) {
            case 0:
                Iterator it = ((ArrayList) this.f11922b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onActive(cameraCaptureSession);
                }
                break;
            case 1:
                w0 w0Var = (w0) this.f11922b;
                w0Var.k(cameraCaptureSession);
                w0Var.a(w0Var);
                break;
            default:
                super.onActive(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        switch (this.f11921a) {
            case 0:
                Iterator it = ((ArrayList) this.f11922b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onCaptureQueueEmpty(cameraCaptureSession);
                }
                break;
            case 1:
                w0 w0Var = (w0) this.f11922b;
                w0Var.k(cameraCaptureSession);
                w0Var.b(w0Var);
                break;
            default:
                super.onCaptureQueueEmpty(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        switch (this.f11921a) {
            case 0:
                Iterator it = ((ArrayList) this.f11922b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onClosed(cameraCaptureSession);
                }
                break;
            case 1:
                w0 w0Var = (w0) this.f11922b;
                w0Var.k(cameraCaptureSession);
                w0Var.c(w0Var);
                break;
            default:
                super.onClosed(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        androidx.concurrent.futures.k kVar;
        switch (this.f11921a) {
            case 0:
                Iterator it = ((ArrayList) this.f11922b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((w0) this.f11922b).k(cameraCaptureSession);
                    w0 w0Var = (w0) this.f11922b;
                    w0Var.d(w0Var);
                    synchronized (((w0) this.f11922b).f12125a) {
                        v0.e.f(((w0) this.f11922b).f12133i, "OpenCaptureSession completer should not null");
                        w0 w0Var2 = (w0) this.f11922b;
                        kVar = w0Var2.f12133i;
                        w0Var2.f12133i = null;
                    }
                    kVar.d(new IllegalStateException("onConfigureFailed"));
                    return;
                } catch (Throwable th) {
                    synchronized (((w0) this.f11922b).f12125a) {
                        v0.e.f(((w0) this.f11922b).f12133i, "OpenCaptureSession completer should not null");
                        w0 w0Var3 = (w0) this.f11922b;
                        androidx.concurrent.futures.k kVar2 = w0Var3.f12133i;
                        w0Var3.f12133i = null;
                        kVar2.d(new IllegalStateException("onConfigureFailed"));
                        throw th;
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        androidx.concurrent.futures.k kVar;
        switch (this.f11921a) {
            case 0:
                Iterator it = ((ArrayList) this.f11922b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigured(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((w0) this.f11922b).k(cameraCaptureSession);
                    w0 w0Var = (w0) this.f11922b;
                    w0Var.e(w0Var);
                    synchronized (((w0) this.f11922b).f12125a) {
                        v0.e.f(((w0) this.f11922b).f12133i, "OpenCaptureSession completer should not null");
                        w0 w0Var2 = (w0) this.f11922b;
                        kVar = w0Var2.f12133i;
                        w0Var2.f12133i = null;
                    }
                    kVar.b(null);
                    return;
                } catch (Throwable th) {
                    synchronized (((w0) this.f11922b).f12125a) {
                        v0.e.f(((w0) this.f11922b).f12133i, "OpenCaptureSession completer should not null");
                        w0 w0Var3 = (w0) this.f11922b;
                        androidx.concurrent.futures.k kVar2 = w0Var3.f12133i;
                        w0Var3.f12133i = null;
                        kVar2.b(null);
                        throw th;
                    }
                }
            default:
                Surface inputSurface = cameraCaptureSession.getInputSurface();
                if (inputSurface != null) {
                    ((D0) this.f11922b).j = ImageWriter.newInstance(inputSurface, 1);
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        switch (this.f11921a) {
            case 0:
                Iterator it = ((ArrayList) this.f11922b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onReady(cameraCaptureSession);
                }
                break;
            case 1:
                w0 w0Var = (w0) this.f11922b;
                w0Var.k(cameraCaptureSession);
                w0Var.f(w0Var);
                break;
            default:
                super.onReady(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        switch (this.f11921a) {
            case 0:
                Iterator it = ((ArrayList) this.f11922b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onSurfacePrepared(cameraCaptureSession, surface);
                }
                break;
            case 1:
                w0 w0Var = (w0) this.f11922b;
                w0Var.k(cameraCaptureSession);
                w0Var.h(w0Var, surface);
                break;
            default:
                super.onSurfacePrepared(cameraCaptureSession, surface);
                break;
        }
    }

    public W(List list) {
        this.f11921a = 0;
        this.f11922b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it.next();
            if (!(stateCallback instanceof X)) {
                ((ArrayList) this.f11922b).add(stateCallback);
            }
        }
    }

    private final void a(CameraCaptureSession cameraCaptureSession) {
    }
}
