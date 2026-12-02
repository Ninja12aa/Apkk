package u;

import B.C0012g;
import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import io.sentry.android.core.C1133v;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1765z extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final J.i f13419a;

    /* renamed from: b, reason: collision with root package name */
    public final J.c f13420b;

    /* renamed from: c, reason: collision with root package name */
    public RunnableC1764y f13421c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f13422d;

    /* renamed from: e, reason: collision with root package name */
    public final C1133v f13423e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1737A f13424f;

    public C1765z(C1737A c1737a, J.i iVar, J.c cVar, long j) {
        this.f13424f = c1737a;
        this.f13419a = iVar;
        this.f13420b = cVar;
        this.f13423e = new C1133v(this, j);
    }

    public final boolean a() {
        if (this.f13422d == null) {
            return false;
        }
        this.f13424f.u("Cancelling scheduled re-open: " + this.f13421c, null);
        this.f13421c.f13413L = true;
        this.f13421c = null;
        this.f13422d.cancel(false);
        this.f13422d = null;
        return true;
    }

    public final void b() {
        boolean z3;
        boolean z4 = true;
        if (this.f13421c == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f(null, z3);
        if (this.f13422d != null) {
            z4 = false;
        }
        AbstractC1394c.f(null, z4);
        C1133v c1133v = this.f13423e;
        c1133v.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        if (c1133v.f9423b == -1) {
            c1133v.f9423b = uptimeMillis;
        }
        long j = uptimeMillis - c1133v.f9423b;
        long b6 = c1133v.b();
        C1737A c1737a = this.f13424f;
        if (j >= b6) {
            c1133v.f9423b = -1L;
            E1.x.c("Camera2CameraImpl", "Camera reopening attempted for " + c1133v.b() + "ms without success.");
            c1737a.F(EnumC1763x.PENDING_OPEN, null, false);
            return;
        }
        this.f13421c = new RunnableC1764y(this, this.f13419a);
        c1737a.u("Attempting camera re-open in " + c1133v.a() + "ms: " + this.f13421c + " activeResuming = " + c1737a.f13084A0, null);
        this.f13422d = this.f13420b.schedule(this.f13421c, (long) c1133v.a(), TimeUnit.MILLISECONDS);
    }

    public final boolean c() {
        C1737A c1737a = this.f13424f;
        if (c1737a.f13084A0) {
            int i6 = c1737a.f13100e0;
            if (i6 == 1 || i6 == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        boolean z3;
        this.f13424f.u("CameraDevice.onClosed()", null);
        if (this.f13424f.f13099d0 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f("Unexpected onClose callback on camera device: " + cameraDevice, z3);
        int ordinal = this.f13424f.f13093X.ordinal();
        if (ordinal != 1 && ordinal != 5) {
            if (ordinal != 6 && ordinal != 7) {
                throw new IllegalStateException("Camera closed while in state: " + this.f13424f.f13093X);
            }
            C1737A c1737a = this.f13424f;
            int i6 = c1737a.f13100e0;
            if (i6 != 0) {
                c1737a.u("Camera closed due to error: ".concat(C1737A.w(i6)), null);
                b();
                return;
            } else {
                c1737a.J(false);
                return;
            }
        }
        AbstractC1394c.f(null, this.f13424f.f13104j0.isEmpty());
        this.f13424f.s();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f13424f.u("CameraDevice.onDisconnected()", null);
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i6) {
        boolean z3;
        int i7;
        C1737A c1737a = this.f13424f;
        c1737a.f13099d0 = cameraDevice;
        c1737a.f13100e0 = i6;
        io.sentry.util.q qVar = c1737a.f13088E0;
        ((C1737A) qVar.f10418M).u("Camera receive onErrorCallback", null);
        qVar.p();
        int ordinal = this.f13424f.f13093X.ordinal();
        if (ordinal != 1) {
            switch (ordinal) {
                case 5:
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                case 8:
                case 9:
                case 10:
                    E1.x.a("Camera2CameraImpl", "CameraDevice.onError(): " + cameraDevice.getId() + " failed with " + C1737A.w(i6) + " while in " + this.f13424f.f13093X.name() + " state. Will attempt recovering from error.");
                    boolean z4 = false;
                    if (this.f13424f.f13093X != EnumC1763x.OPENING && this.f13424f.f13093X != EnumC1763x.OPENED && this.f13424f.f13093X != EnumC1763x.CONFIGURED && this.f13424f.f13093X != EnumC1763x.REOPENING && this.f13424f.f13093X != EnumC1763x.REOPENING_QUIRK) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    AbstractC1394c.f("Attempt to handle open error from non open state: " + this.f13424f.f13093X, z3);
                    int i8 = 3;
                    if (i6 != 1 && i6 != 2 && i6 != 4) {
                        E1.x.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + C1737A.w(i6) + " closing camera.");
                        if (i6 == 3) {
                            i7 = 5;
                        } else {
                            i7 = 6;
                        }
                        this.f13424f.F(EnumC1763x.CLOSING, new C0012g(i7, null), true);
                        this.f13424f.r();
                        return;
                    }
                    E1.x.a("Camera2CameraImpl", "Attempt to reopen camera[" + cameraDevice.getId() + "] after error[" + C1737A.w(i6) + "]");
                    C1737A c1737a2 = this.f13424f;
                    if (c1737a2.f13100e0 != 0) {
                        z4 = true;
                    }
                    AbstractC1394c.f("Can only reopen camera device after error if the camera device is actually in an error state.", z4);
                    if (i6 != 1) {
                        if (i6 == 2) {
                            i8 = 1;
                        }
                    } else {
                        i8 = 2;
                    }
                    c1737a2.F(EnumC1763x.REOPENING, new C0012g(i8, null), true);
                    c1737a2.r();
                    return;
                default:
                    throw new IllegalStateException("onError() should not be possible from state: " + this.f13424f.f13093X);
            }
        }
        E1.x.c("Camera2CameraImpl", "CameraDevice.onError(): " + cameraDevice.getId() + " failed with " + C1737A.w(i6) + " while in " + this.f13424f.f13093X.name() + " state. Will finish closing camera.");
        this.f13424f.r();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f13424f.u("CameraDevice.onOpened()", null);
        C1737A c1737a = this.f13424f;
        c1737a.f13099d0 = cameraDevice;
        c1737a.f13100e0 = 0;
        this.f13423e.f9423b = -1L;
        int ordinal = c1737a.f13093X.ordinal();
        if (ordinal != 1 && ordinal != 5) {
            if (ordinal != 6 && ordinal != 7 && ordinal != 8) {
                throw new IllegalStateException("onOpened() should not be possible from state: " + this.f13424f.f13093X);
            }
            this.f13424f.E(EnumC1763x.OPENED);
            H.M m6 = this.f13424f.f13108n0;
            String id = cameraDevice.getId();
            C1737A c1737a2 = this.f13424f;
            if (m6.e(id, c1737a2.f13107m0.c(c1737a2.f13099d0.getId()))) {
                this.f13424f.C();
                return;
            }
            return;
        }
        AbstractC1394c.f(null, this.f13424f.f13104j0.isEmpty());
        this.f13424f.f13099d0.close();
        this.f13424f.f13099d0 = null;
    }
}
