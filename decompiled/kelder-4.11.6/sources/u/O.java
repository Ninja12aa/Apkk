package u;

import X2.K3;
import android.hardware.camera2.TotalCaptureResult;

/* loaded from: classes.dex */
public final class O implements InterfaceC1771k {

    /* renamed from: a, reason: collision with root package name */
    public androidx.concurrent.futures.k f11897a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.concurrent.futures.n f11898b = K3.a(new k2.b(11, this));

    /* renamed from: c, reason: collision with root package name */
    public final com.google.firebase.c f11899c;

    public O(com.google.firebase.c cVar) {
        this.f11899c = cVar;
    }

    @Override // u.InterfaceC1771k
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        boolean f6;
        com.google.firebase.c cVar = this.f11899c;
        if (cVar != null) {
            switch (cVar.f8042S) {
                case 16:
                    f6 = D.N.f(totalCaptureResult, false);
                    break;
                case 17:
                    f6 = D.N.f(totalCaptureResult, false);
                    break;
                default:
                    f6 = D.N.f(totalCaptureResult, true);
                    break;
            }
            if (!f6) {
                return false;
            }
        }
        this.f11897a.b(totalCaptureResult);
        return true;
    }
}
