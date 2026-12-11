package Y0;

import B.C0028p;
import D.AbstractC0097o;
import D.InterfaceC0110v;
import D.r;
import E2.p;
import android.content.Intent;
import android.content.IntentSender;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import e.l;
import g.C1334e;
import g.InterfaceC1331b;
import h.C1422a;
import java.io.Serializable;
import u.C1770j;
import u.C1772l;
import u.C1777q;
import u.InterfaceC1771k;
import u.g0;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4120S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f4121T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f4122U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f4123V;

    public /* synthetic */ a(Object obj, int i5, Object obj2, int i6) {
        this.f4120S = i6;
        this.f4122U = obj;
        this.f4121T = i5;
        this.f4123V = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4120S) {
            case 0:
                ((d) ((b) this.f4122U).f4127d).d(this.f4121T, (Serializable) this.f4123V);
                return;
            case 1:
                Object obj = ((C1422a) this.f4123V).f9862S;
                l lVar = (l) this.f4122U;
                String str = (String) lVar.f8926a.get(Integer.valueOf(this.f4121T));
                if (str == null) {
                    return;
                }
                C1334e c1334e = (C1334e) lVar.f8930e.get(str);
                if ((c1334e != null ? c1334e.f8918a : null) == null) {
                    lVar.f8932g.remove(str);
                    lVar.f8931f.put(str, obj);
                    return;
                }
                InterfaceC1331b interfaceC1331b = c1334e.f8918a;
                kotlin.jvm.internal.l.d(interfaceC1331b, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                if (lVar.f8929d.remove(str)) {
                    interfaceC1331b.a(obj);
                    return;
                }
                return;
            case 2:
                ((l) this.f4122U).a(this.f4121T, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f4123V));
                return;
            case 3:
                ((AbstractC0097o) this.f4122U).c(this.f4121T, (r) this.f4123V);
                return;
            case 4:
                ((AbstractC0097o) this.f4122U).b(this.f4121T, (InterfaceC0110v) this.f4123V);
                return;
            case 5:
                p pVar = (p) this.f4122U;
                boolean z2 = pVar.f1379a;
                final androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) this.f4123V;
                if (!z2) {
                    B4.a aVar = (B4.a) pVar.f1381c;
                    synchronized (aVar.f389c) {
                        aVar.f388b = 0;
                    }
                    kVar.d(new C0028p("Camera is not active.", 0));
                    return;
                }
                pVar.b();
                v0.e.g(((androidx.concurrent.futures.k) pVar.f1383e) == null, "mRunningCompleter should be null when starting set a new exposure compensation value");
                v0.e.g(((g0) pVar.f1384f) == null, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
                final int i5 = this.f4121T;
                InterfaceC1771k interfaceC1771k = new InterfaceC1771k() { // from class: u.g0
                    @Override // u.InterfaceC1771k
                    public final boolean a(TotalCaptureResult totalCaptureResult) {
                        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
                        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
                        int i6 = i5;
                        androidx.concurrent.futures.k kVar2 = kVar;
                        if (num == null || num2 == null) {
                            if (num2 == null || num2.intValue() != i6) {
                                return false;
                            }
                            kVar2.b(Integer.valueOf(i6));
                            return true;
                        }
                        int intValue = num.intValue();
                        if ((intValue != 2 && intValue != 3 && intValue != 4) || num2.intValue() != i6) {
                            return false;
                        }
                        kVar2.b(Integer.valueOf(i6));
                        return true;
                    }
                };
                pVar.f1384f = interfaceC1771k;
                pVar.f1383e = kVar;
                C1772l c1772l = (C1772l) pVar.f1380b;
                c1772l.p(interfaceC1771k);
                c1772l.B();
                return;
            case 6:
                ((CameraCaptureSession.CaptureCallback) ((C1770j) this.f4122U).f11994b).onCaptureSequenceAborted((CameraCaptureSession) this.f4123V, this.f4121T);
                return;
            default:
                ((CameraDevice.StateCallback) ((C1777q) this.f4122U).f12075b).onError((CameraDevice) this.f4123V, this.f4121T);
                return;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, int i5, int i6) {
        this.f4120S = i6;
        this.f4122U = obj;
        this.f4123V = obj2;
        this.f4121T = i5;
    }
}
