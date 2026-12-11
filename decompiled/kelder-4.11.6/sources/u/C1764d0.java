package u;

import X2.AbstractC0329u;
import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: u.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1764d0 extends s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11944a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11945b;

    public C1764d0(List list, int i5) {
        this.f11944a = i5;
        switch (i5) {
            case 2:
                ArrayList arrayList = new ArrayList();
                this.f11945b = arrayList;
                arrayList.addAll(list);
                break;
            default:
                this.f11945b = list.isEmpty() ? new X() : list.size() == 1 ? (CameraCaptureSession.StateCallback) list.get(0) : new W(list);
                break;
        }
    }

    @Override // u.s0
    public void a(w0 w0Var) {
        switch (this.f11944a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.f11945b).onActive((CameraCaptureSession) ((n2.g) w0Var.s().f9994T).f11324T);
                break;
            case 2:
                Iterator it = ((ArrayList) this.f11945b).iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).a(w0Var);
                }
                break;
        }
    }

    @Override // u.s0
    public void b(w0 w0Var) {
        switch (this.f11944a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.f11945b).onCaptureQueueEmpty((CameraCaptureSession) ((n2.g) w0Var.s().f9994T).f11324T);
                break;
            case 2:
                Iterator it = ((ArrayList) this.f11945b).iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).b(w0Var);
                }
                break;
        }
    }

    @Override // u.s0
    public void c(w0 w0Var) {
        switch (this.f11944a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.f11945b).onClosed((CameraCaptureSession) ((n2.g) w0Var.s().f9994T).f11324T);
                break;
            case 2:
                Iterator it = ((ArrayList) this.f11945b).iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).c(w0Var);
                }
                break;
        }
    }

    @Override // u.s0
    public final void d(w0 w0Var) {
        switch (this.f11944a) {
            case 0:
                synchronized (((e0) this.f11945b).f11946a) {
                    try {
                        switch (AbstractC1781v.j(((e0) this.f11945b).f11954i)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: ".concat(AbstractC1781v.l(((e0) this.f11945b).f11954i)));
                            case 3:
                            case 5:
                            case 6:
                                ((e0) this.f11945b).d();
                                break;
                            case 7:
                                B5.a.b("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                                break;
                        }
                        B5.a.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() ".concat(AbstractC1781v.l(((e0) this.f11945b).f11954i)));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.f11945b).onConfigureFailed((CameraCaptureSession) ((n2.g) w0Var.s().f9994T).f11324T);
                return;
            default:
                Iterator it = ((ArrayList) this.f11945b).iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).d(w0Var);
                }
                return;
        }
    }

    @Override // u.s0
    public final void e(w0 w0Var) {
        switch (this.f11944a) {
            case 0:
                synchronized (((e0) this.f11945b).f11946a) {
                    try {
                        switch (AbstractC1781v.j(((e0) this.f11945b).f11954i)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                                throw new IllegalStateException("onConfigured() should not be possible in state: ".concat(AbstractC1781v.l(((e0) this.f11945b).f11954i)));
                            case 3:
                                e0 e0Var = (e0) this.f11945b;
                                e0Var.f11954i = 5;
                                e0Var.f11950e = w0Var;
                                B5.a.b("CaptureSession", "Attempting to send capture request onConfigured");
                                e0 e0Var2 = (e0) this.f11945b;
                                e0Var2.k(e0Var2.f11951f);
                                e0 e0Var3 = (e0) this.f11945b;
                                e0Var3.f11959o.b().addListener(new com.facebook.appevents.b(17, e0Var3), AbstractC0329u.a());
                                break;
                            case 5:
                                ((e0) this.f11945b).f11950e = w0Var;
                                break;
                            case 6:
                                w0Var.j();
                                break;
                        }
                        B5.a.b("CaptureSession", "CameraCaptureSession.onConfigured() mState=".concat(AbstractC1781v.l(((e0) this.f11945b).f11954i)));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.f11945b).onConfigured((CameraCaptureSession) ((n2.g) w0Var.s().f9994T).f11324T);
                return;
            default:
                Iterator it = ((ArrayList) this.f11945b).iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).e(w0Var);
                }
                return;
        }
    }

    @Override // u.s0
    public final void f(w0 w0Var) {
        switch (this.f11944a) {
            case 0:
                synchronized (((e0) this.f11945b).f11946a) {
                    try {
                        if (AbstractC1781v.j(((e0) this.f11945b).f11954i) == 0) {
                            throw new IllegalStateException("onReady() should not be possible in state: ".concat(AbstractC1781v.l(((e0) this.f11945b).f11954i)));
                        }
                        B5.a.b("CaptureSession", "CameraCaptureSession.onReady() ".concat(AbstractC1781v.l(((e0) this.f11945b).f11954i)));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.f11945b).onReady((CameraCaptureSession) ((n2.g) w0Var.s().f9994T).f11324T);
                return;
            default:
                Iterator it = ((ArrayList) this.f11945b).iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).f(w0Var);
                }
                return;
        }
    }

    @Override // u.s0
    public final void g(w0 w0Var) {
        switch (this.f11944a) {
            case 0:
                synchronized (((e0) this.f11945b).f11946a) {
                    try {
                        if (((e0) this.f11945b).f11954i == 1) {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: ".concat(AbstractC1781v.l(((e0) this.f11945b).f11954i)));
                        }
                        B5.a.b("CaptureSession", "onSessionFinished()");
                        ((e0) this.f11945b).d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                Iterator it = ((ArrayList) this.f11945b).iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).g(w0Var);
                }
                return;
        }
    }

    @Override // u.s0
    public void h(w0 w0Var, Surface surface) {
        switch (this.f11944a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.f11945b).onSurfacePrepared((CameraCaptureSession) ((n2.g) w0Var.s().f9994T).f11324T, surface);
                break;
            case 2:
                Iterator it = ((ArrayList) this.f11945b).iterator();
                while (it.hasNext()) {
                    ((s0) it.next()).h(w0Var, surface);
                }
                break;
        }
    }

    public C1764d0(e0 e0Var) {
        this.f11944a = 0;
        this.f11945b = e0Var;
    }

    private final void i(w0 w0Var) {
    }
}
