package u;

import O2.O0;
import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class S extends k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13147a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13148b;

    public S(int i6, List list) {
        Object j;
        this.f13147a = i6;
        switch (i6) {
            case 2:
                ArrayList arrayList = new ArrayList();
                this.f13148b = arrayList;
                arrayList.addAll(list);
                return;
            default:
                if (list.isEmpty()) {
                    j = new CameraCaptureSession.StateCallback();
                } else if (list.size() == 1) {
                    j = (CameraCaptureSession.StateCallback) list.get(0);
                } else {
                    j = new J(list);
                }
                this.f13148b = j;
                return;
        }
    }

    @Override // u.k0
    public void a(o0 o0Var) {
        switch (this.f13147a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.f13148b).onActive((CameraCaptureSession) ((io.sentry.util.q) o0Var.q().f7823L).f10417L);
                return;
            case 2:
                Iterator it = ((ArrayList) this.f13148b).iterator();
                while (it.hasNext()) {
                    ((k0) it.next()).a(o0Var);
                }
                return;
            default:
                return;
        }
    }

    @Override // u.k0
    public void b(o0 o0Var) {
        switch (this.f13147a) {
            case 1:
                E2.a.o((CameraCaptureSession.StateCallback) this.f13148b, (CameraCaptureSession) ((io.sentry.util.q) o0Var.q().f7823L).f10417L);
                return;
            case 2:
                Iterator it = ((ArrayList) this.f13148b).iterator();
                while (it.hasNext()) {
                    ((k0) it.next()).b(o0Var);
                }
                return;
            default:
                return;
        }
    }

    @Override // u.k0
    public void c(o0 o0Var) {
        switch (this.f13147a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.f13148b).onClosed((CameraCaptureSession) ((io.sentry.util.q) o0Var.q().f7823L).f10417L);
                return;
            case 2:
                Iterator it = ((ArrayList) this.f13148b).iterator();
                while (it.hasNext()) {
                    ((k0) it.next()).c(o0Var);
                }
                return;
            default:
                return;
        }
    }

    @Override // u.k0
    public final void d(o0 o0Var) {
        switch (this.f13147a) {
            case 0:
                synchronized (((T) this.f13148b).f13149a) {
                    try {
                        switch (((T) this.f13148b).j.ordinal()) {
                            case 0:
                            case 2:
                            case 3:
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + ((T) this.f13148b).j);
                            case 1:
                                E1.x.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                                break;
                            case 4:
                            case 5:
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                ((T) this.f13148b).e();
                                break;
                        }
                        E1.x.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + ((T) this.f13148b).j);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.f13148b).onConfigureFailed((CameraCaptureSession) ((io.sentry.util.q) o0Var.q().f7823L).f10417L);
                return;
            default:
                Iterator it = ((ArrayList) this.f13148b).iterator();
                while (it.hasNext()) {
                    ((k0) it.next()).d(o0Var);
                }
                return;
        }
    }

    @Override // u.k0
    public final void e(o0 o0Var) {
        switch (this.f13147a) {
            case 0:
                synchronized (((T) this.f13148b).f13149a) {
                    try {
                        switch (((T) this.f13148b).j.ordinal()) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                throw new IllegalStateException("onConfigured() should not be possible in state: " + ((T) this.f13148b).j);
                            case 4:
                                o0Var.i();
                                break;
                            case 5:
                                ((T) this.f13148b).f13153e = o0Var;
                                break;
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                ((T) this.f13148b).p(Q.OPENED);
                                ((T) this.f13148b).f13153e = o0Var;
                                E1.x.a("CaptureSession", "Attempting to send capture request onConfigured");
                                T t6 = (T) this.f13148b;
                                t6.l(t6.f13154f);
                                T t7 = (T) this.f13148b;
                                t7.f13163p.c().a(new androidx.lifecycle.G(28, t7), O0.a());
                                break;
                        }
                        E1.x.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + ((T) this.f13148b).j);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.f13148b).onConfigured((CameraCaptureSession) ((io.sentry.util.q) o0Var.q().f7823L).f10417L);
                return;
            default:
                Iterator it = ((ArrayList) this.f13148b).iterator();
                while (it.hasNext()) {
                    ((k0) it.next()).e(o0Var);
                }
                return;
        }
    }

    @Override // u.k0
    public final void f(o0 o0Var) {
        switch (this.f13147a) {
            case 0:
                synchronized (((T) this.f13148b).f13149a) {
                    try {
                        if (((T) this.f13148b).j.ordinal() != 0) {
                            E1.x.a("CaptureSession", "CameraCaptureSession.onReady() " + ((T) this.f13148b).j);
                        } else {
                            throw new IllegalStateException("onReady() should not be possible in state: " + ((T) this.f13148b).j);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.f13148b).onReady((CameraCaptureSession) ((io.sentry.util.q) o0Var.q().f7823L).f10417L);
                return;
            default:
                Iterator it = ((ArrayList) this.f13148b).iterator();
                while (it.hasNext()) {
                    ((k0) it.next()).f(o0Var);
                }
                return;
        }
    }

    @Override // u.k0
    public final void g(o0 o0Var) {
        switch (this.f13147a) {
            case 0:
                synchronized (((T) this.f13148b).f13149a) {
                    try {
                        if (((T) this.f13148b).j != Q.UNINITIALIZED) {
                            E1.x.a("CaptureSession", "onSessionFinished()");
                            ((T) this.f13148b).e();
                        } else {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: " + ((T) this.f13148b).j);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                Iterator it = ((ArrayList) this.f13148b).iterator();
                while (it.hasNext()) {
                    ((k0) it.next()).g(o0Var);
                }
                return;
        }
    }

    @Override // u.k0
    public void h(o0 o0Var, Surface surface) {
        switch (this.f13147a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.f13148b).onSurfacePrepared((CameraCaptureSession) ((io.sentry.util.q) o0Var.q().f7823L).f10417L, surface);
                return;
            case 2:
                Iterator it = ((ArrayList) this.f13148b).iterator();
                while (it.hasNext()) {
                    ((k0) it.next()).h(o0Var, surface);
                }
                return;
            default:
                return;
        }
    }

    public S(T t6) {
        this.f13147a = 0;
        this.f13148b = t6;
    }

    private final void i(o0 o0Var) {
    }
}
