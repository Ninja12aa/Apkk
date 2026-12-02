package u;

import android.hardware.camera2.CameraCaptureSession;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J extends CameraCaptureSession.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13140a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13141b;

    public /* synthetic */ J(int i6, Object obj) {
        this.f13140a = i6;
        this.f13141b = obj;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        switch (this.f13140a) {
            case 0:
                Iterator it = ((ArrayList) this.f13141b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onActive(cameraCaptureSession);
                }
                return;
            case 1:
                o0 o0Var = (o0) this.f13141b;
                o0Var.j(cameraCaptureSession);
                o0Var.a(o0Var);
                return;
            default:
                super.onActive(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        switch (this.f13140a) {
            case 0:
                Iterator it = ((ArrayList) this.f13141b).iterator();
                while (it.hasNext()) {
                    E2.a.o((CameraCaptureSession.StateCallback) it.next(), cameraCaptureSession);
                }
                return;
            case 1:
                o0 o0Var = (o0) this.f13141b;
                o0Var.j(cameraCaptureSession);
                o0Var.b(o0Var);
                return;
            default:
                super.onCaptureQueueEmpty(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        switch (this.f13140a) {
            case 0:
                Iterator it = ((ArrayList) this.f13141b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onClosed(cameraCaptureSession);
                }
                return;
            case 1:
                o0 o0Var = (o0) this.f13141b;
                o0Var.j(cameraCaptureSession);
                o0Var.c(o0Var);
                return;
            default:
                super.onClosed(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        a0.i iVar;
        switch (this.f13140a) {
            case 0:
                Iterator it = ((ArrayList) this.f13141b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((o0) this.f13141b).j(cameraCaptureSession);
                    o0 o0Var = (o0) this.f13141b;
                    o0Var.d(o0Var);
                    synchronized (((o0) this.f13141b).f13340a) {
                        AbstractC1394c.e("OpenCaptureSession completer should not null", ((o0) this.f13141b).f13348i);
                        o0 o0Var2 = (o0) this.f13141b;
                        iVar = o0Var2.f13348i;
                        o0Var2.f13348i = null;
                    }
                    iVar.b(new IllegalStateException("onConfigureFailed"));
                    return;
                } catch (Throwable th) {
                    synchronized (((o0) this.f13141b).f13340a) {
                        AbstractC1394c.e("OpenCaptureSession completer should not null", ((o0) this.f13141b).f13348i);
                        o0 o0Var3 = (o0) this.f13141b;
                        a0.i iVar2 = o0Var3.f13348i;
                        o0Var3.f13348i = null;
                        iVar2.b(new IllegalStateException("onConfigureFailed"));
                        throw th;
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        a0.i iVar;
        switch (this.f13140a) {
            case 0:
                Iterator it = ((ArrayList) this.f13141b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigured(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((o0) this.f13141b).j(cameraCaptureSession);
                    o0 o0Var = (o0) this.f13141b;
                    o0Var.e(o0Var);
                    synchronized (((o0) this.f13141b).f13340a) {
                        AbstractC1394c.e("OpenCaptureSession completer should not null", ((o0) this.f13141b).f13348i);
                        o0 o0Var2 = (o0) this.f13141b;
                        iVar = o0Var2.f13348i;
                        o0Var2.f13348i = null;
                    }
                    iVar.a(null);
                    return;
                } catch (Throwable th) {
                    synchronized (((o0) this.f13141b).f13340a) {
                        AbstractC1394c.e("OpenCaptureSession completer should not null", ((o0) this.f13141b).f13348i);
                        o0 o0Var3 = (o0) this.f13141b;
                        a0.i iVar2 = o0Var3.f13348i;
                        o0Var3.f13348i = null;
                        iVar2.a(null);
                        throw th;
                    }
                }
            default:
                Surface inputSurface = cameraCaptureSession.getInputSurface();
                if (inputSurface != null) {
                    io.sentry.util.q qVar = (io.sentry.util.q) this.f13141b;
                    ImageWriter newInstance = ImageWriter.newInstance(inputSurface, 1);
                    if (((AtomicBoolean) qVar.f10418M).get()) {
                        if (((ImageWriter) qVar.f10417L) != null) {
                            E1.x.m("ZslControlImpl", "ImageWriter already existed in the ImageWriter holder. Closing the previous one.");
                            ((ImageWriter) qVar.f10417L).close();
                        }
                        qVar.f10417L = newInstance;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        switch (this.f13140a) {
            case 0:
                Iterator it = ((ArrayList) this.f13141b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onReady(cameraCaptureSession);
                }
                return;
            case 1:
                o0 o0Var = (o0) this.f13141b;
                o0Var.j(cameraCaptureSession);
                o0Var.f(o0Var);
                return;
            default:
                super.onReady(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        switch (this.f13140a) {
            case 0:
                Iterator it = ((ArrayList) this.f13141b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onSurfacePrepared(cameraCaptureSession, surface);
                }
                return;
            case 1:
                o0 o0Var = (o0) this.f13141b;
                o0Var.j(cameraCaptureSession);
                o0Var.h(o0Var, surface);
                return;
            default:
                super.onSurfacePrepared(cameraCaptureSession, surface);
                return;
        }
    }

    public J(List list) {
        this.f13140a = 0;
        this.f13141b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it.next();
            if (!(stateCallback instanceof K)) {
                ((ArrayList) this.f13141b).add(stateCallback);
            }
        }
    }

    private final void a(CameraCaptureSession cameraCaptureSession) {
    }
}
