package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.InterfaceC0570k;
import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p316te.C3279g;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: Camera2CameraController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class S<T> implements InterfaceC3326f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p174kotlin.jvm.internal.I<CaptureSessionState> f12725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q f12726b;

    public S(p174kotlin.jvm.internal.I<CaptureSessionState> i10, Q q10) {
        this.f12725a = i10;
        this.f12726b = q10;
    }

    @Override // p363we.InterfaceC3326f
    public final Object emit(Object obj, p045cd.b bVar) throws Exception {
        J0 j10 = (J0) obj;
        if (j10 instanceof M0) {
            CaptureSessionState captureSessionState = this.f12725a.f31220a;
            E0 e10 = ((M0) j10).f12612a;
            synchronized (captureSessionState.f12512k) {
                try {
                    CaptureSessionState.State state = captureSessionState.f12522u;
                    if (state != CaptureSessionState.State.CLOSING && state != CaptureSessionState.State.CLOSED) {
                        captureSessionState.f12518q = e10;
                        if (e10 != null) {
                            C3279g.e(captureSessionState.f12510i, null, null, new T0(captureSessionState, null), 3);
                        }
                        Unit unit = Unit.f31176a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (j10 instanceof L0) {
            this.f12725a.f31220a.r();
        } else if (j10 instanceof K0) {
            this.f12725a.f31220a.r();
            Q q10 = this.f12726b;
            K0 k10 = (K0) j10;
            synchronized (q10.f12695q) {
                try {
                    if (!q10.d()) {
                        C0573n c0573n = k10.f12598i;
                        if (c0573n != null) {
                            q10.f12699u = c0573n;
                            int i10 = c0573n.f1440a;
                            if (C0573n.b(i10, C0573n.f1432h) || C0573n.b(i10, C0573n.f1427c) || C0573n.b(i10, C0573n.f1428d)) {
                                q10.f12697s = InterfaceC0570k.a.c.f1421a;
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    Log.d("CXCP", q10 + " is disconnected");
                                }
                            } else {
                                q10.f12697s = InterfaceC0570k.a.d.f1422a;
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    Log.d("CXCP", q10 + " encountered error: " + ((Object) C0573n.c(k10.f12598i.f1440a)));
                                }
                            }
                        } else {
                            q10.f12697s = InterfaceC0570k.a.f.f1424a;
                        }
                        q10.f12684f.b();
                        q10.f();
                        Unit unit2 = Unit.f31176a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Unit.f31176a;
    }
}
