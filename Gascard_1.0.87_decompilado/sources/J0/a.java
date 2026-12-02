package J0;

import B.n0;
import H.AbstractC0089n;
import H.InterfaceC0104v;
import N2.u;
import android.content.Intent;
import android.content.IntentSender;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import g.C1001e;
import g.InterfaceC0998b;
import u.C1750j;
import u.C1752l;
import u.C1759t;
import u.s0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1526H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ int f1527L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f1528M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f1529Q;

    public /* synthetic */ a(Object obj, int i6, Object obj2, int i7) {
        this.f1526H = i7;
        this.f1528M = obj;
        this.f1527L = i6;
        this.f1529Q = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0998b interfaceC0998b;
        switch (this.f1526H) {
            case 0:
                ((e) ((n0) this.f1528M).f274c).k(this.f1527L, this.f1529Q);
                return;
            case 1:
                e.j jVar = (e.j) this.f1528M;
                Object obj = ((d2.c) this.f1529Q).f7132H;
                String str = (String) jVar.f7204a.get(Integer.valueOf(this.f1527L));
                if (str != null) {
                    C1001e c1001e = (C1001e) jVar.f7208e.get(str);
                    if (c1001e != null) {
                        interfaceC0998b = c1001e.f7585a;
                    } else {
                        interfaceC0998b = null;
                    }
                    if (interfaceC0998b == null) {
                        jVar.f7210g.remove(str);
                        jVar.f7209f.put(str, obj);
                        return;
                    } else {
                        InterfaceC0998b interfaceC0998b2 = c1001e.f7585a;
                        if (jVar.f7207d.remove(str)) {
                            interfaceC0998b2.p(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                e.j jVar2 = (e.j) this.f1528M;
                IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) this.f1529Q;
                G5.i.f("this$0", jVar2);
                G5.i.f("$e", sendIntentException);
                jVar2.a(this.f1527L, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                return;
            case 3:
                ((AbstractC0089n) this.f1528M).c(this.f1527L, (u) this.f1529Q);
                return;
            case 4:
                ((AbstractC0089n) this.f1528M).b(this.f1527L, (InterfaceC0104v) this.f1529Q);
                return;
            case 5:
                s0 s0Var = (s0) this.f1528M;
                a0.i iVar = (a0.i) this.f1529Q;
                if (!s0Var.f13381d) {
                    if (iVar != null) {
                        iVar.b(new IllegalStateException("No flash unit"));
                        return;
                    }
                    return;
                }
                boolean z3 = false;
                if (!s0Var.f13383f) {
                    s0Var.a(0);
                    if (iVar != null) {
                        iVar.b(new Exception("Camera is not active."));
                        return;
                    }
                    return;
                }
                C1752l c1752l = s0Var.f13378a;
                int i6 = this.f1527L;
                if (i6 != 0) {
                    z3 = true;
                }
                s0Var.f13386i = z3;
                c1752l.n(i6);
                s0Var.a(i6);
                a0.i iVar2 = s0Var.f13385h;
                if (iVar2 != null) {
                    iVar2.b(new Exception("There is a new enableTorch being set"));
                }
                s0Var.f13385h = iVar;
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                C1750j c1750j = (C1750j) this.f1528M;
                ((CameraCaptureSession.CaptureCallback) c1750j.f13258b).onCaptureSequenceAborted((CameraCaptureSession) this.f1529Q, this.f1527L);
                return;
            default:
                C1759t c1759t = (C1759t) this.f1528M;
                ((CameraDevice.StateCallback) c1759t.f13388b).onError((CameraDevice) this.f1529Q, this.f1527L);
                return;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, int i6, int i7) {
        this.f1526H = i7;
        this.f1528M = obj;
        this.f1529Q = obj2;
        this.f1527L = i6;
    }
}
