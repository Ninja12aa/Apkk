package u;

import B.C0016g;
import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: u.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1784y extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final G.k f12151a;

    /* renamed from: b, reason: collision with root package name */
    public final G.e f12152b;

    /* renamed from: c, reason: collision with root package name */
    public RunnableC1783x f12153c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f12154d;

    /* renamed from: e, reason: collision with root package name */
    public final C1782w f12155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1785z f12156f;

    public C1784y(C1785z c1785z, G.k kVar, G.e eVar, long j) {
        this.f12156f = c1785z;
        this.f12151a = kVar;
        this.f12152b = eVar;
        this.f12155e = new C1782w(this, j);
    }

    public final boolean a() {
        if (this.f12154d == null) {
            return false;
        }
        this.f12156f.t("Cancelling scheduled re-open: " + this.f12153c, null);
        this.f12153c.f12148T = true;
        this.f12153c = null;
        this.f12154d.cancel(false);
        this.f12154d = null;
        return true;
    }

    public final void b() {
        v0.e.g(this.f12153c == null, null);
        v0.e.g(this.f12154d == null, null);
        C1782w c1782w = this.f12155e;
        c1782w.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        if (c1782w.f12123b == -1) {
            c1782w.f12123b = uptimeMillis;
        }
        long j = uptimeMillis - c1782w.f12123b;
        long b2 = c1782w.b();
        C1785z c1785z = this.f12156f;
        if (j >= b2) {
            c1782w.f12123b = -1L;
            B5.a.c("Camera2CameraImpl", "Camera reopening attempted for " + c1782w.b() + "ms without success.");
            c1785z.F(4, null, false);
            return;
        }
        this.f12153c = new RunnableC1783x(this, this.f12151a);
        c1785z.t("Attempting camera re-open in " + c1782w.a() + "ms: " + this.f12153c + " activeResuming = " + c1785z.f12189u0, null);
        this.f12154d = this.f12152b.schedule(this.f12153c, (long) c1782w.a(), TimeUnit.MILLISECONDS);
    }

    public final boolean c() {
        C1785z c1785z = this.f12156f;
        if (!c1785z.f12189u0) {
            return false;
        }
        int i5 = c1785z.f12174c0;
        return i5 == 1 || i5 == 2;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.f12156f.t("CameraDevice.onClosed()", null);
        v0.e.g(this.f12156f.f12173b0 == null, "Unexpected onClose callback on camera device: " + cameraDevice);
        int j = AbstractC1781v.j(this.f12156f.f12194z0);
        if (j == 1 || j == 4) {
            v0.e.g(this.f12156f.f12176e0.isEmpty(), null);
            this.f12156f.r();
        } else {
            if (j != 5 && j != 6) {
                throw new IllegalStateException("Camera closed while in state: ".concat(AbstractC1781v.k(this.f12156f.f12194z0)));
            }
            C1785z c1785z = this.f12156f;
            int i5 = c1785z.f12174c0;
            if (i5 == 0) {
                c1785z.J(false);
            } else {
                c1785z.t("Camera closed due to error: ".concat(C1785z.v(i5)), null);
                b();
            }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f12156f.t("CameraDevice.onDisconnected()", null);
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i5) {
        C1785z c1785z = this.f12156f;
        c1785z.f12173b0 = cameraDevice;
        c1785z.f12174c0 = i5;
        n2.g gVar = c1785z.f12193y0;
        ((C1785z) gVar.f11325U).t("Camera receive onErrorCallback", null);
        gVar.d();
        int j = AbstractC1781v.j(this.f12156f.f12194z0);
        if (j != 1) {
            switch (j) {
                case 4:
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    B5.a.b("Camera2CameraImpl", "CameraDevice.onError(): " + cameraDevice.getId() + " failed with " + C1785z.v(i5) + " while in " + AbstractC1781v.i(this.f12156f.f12194z0) + " state. Will attempt recovering from error.");
                    v0.e.g(this.f12156f.f12194z0 == 8 || this.f12156f.f12194z0 == 9 || this.f12156f.f12194z0 == 10 || this.f12156f.f12194z0 == 7 || this.f12156f.f12194z0 == 6, "Attempt to handle open error from non open state: ".concat(AbstractC1781v.k(this.f12156f.f12194z0)));
                    int i6 = 3;
                    if (i5 != 1 && i5 != 2 && i5 != 4) {
                        B5.a.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + C1785z.v(i5) + " closing camera.");
                        this.f12156f.F(5, new C0016g(i5 == 3 ? 5 : 6, null), true);
                        this.f12156f.q();
                        return;
                    }
                    B5.a.b("Camera2CameraImpl", AbstractC1781v.e("Attempt to reopen camera[", cameraDevice.getId(), "] after error[", C1785z.v(i5), "]"));
                    C1785z c1785z2 = this.f12156f;
                    v0.e.g(c1785z2.f12174c0 != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
                    if (i5 == 1) {
                        i6 = 2;
                    } else if (i5 == 2) {
                        i6 = 1;
                    }
                    c1785z2.F(7, new C0016g(i6, null), true);
                    c1785z2.q();
                    return;
                default:
                    throw new IllegalStateException("onError() should not be possible from state: ".concat(AbstractC1781v.k(this.f12156f.f12194z0)));
            }
        }
        B5.a.c("Camera2CameraImpl", "CameraDevice.onError(): " + cameraDevice.getId() + " failed with " + C1785z.v(i5) + " while in " + AbstractC1781v.i(this.f12156f.f12194z0) + " state. Will finish closing camera.");
        this.f12156f.q();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f12156f.t("CameraDevice.onOpened()", null);
        C1785z c1785z = this.f12156f;
        c1785z.f12173b0 = cameraDevice;
        c1785z.f12174c0 = 0;
        this.f12155e.f12123b = -1L;
        int j = AbstractC1781v.j(c1785z.f12194z0);
        if (j == 1 || j == 4) {
            v0.e.g(this.f12156f.f12176e0.isEmpty(), null);
            this.f12156f.f12173b0.close();
            this.f12156f.f12173b0 = null;
        } else {
            if (j != 5 && j != 6 && j != 7) {
                throw new IllegalStateException("onOpened() should not be possible from state: ".concat(AbstractC1781v.k(this.f12156f.f12194z0)));
            }
            this.f12156f.E(9);
            D.K k6 = this.f12156f.f12180i0;
            String id = cameraDevice.getId();
            C1785z c1785z2 = this.f12156f;
            if (k6.e(id, c1785z2.f12179h0.r(c1785z2.f12173b0.getId()))) {
                this.f12156f.B();
            }
        }
    }
}
