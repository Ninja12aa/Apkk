package u;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: u.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1756H implements N {

    /* renamed from: a, reason: collision with root package name */
    public final C1772l f11877a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11878b = false;

    public C1756H(C1772l c1772l) {
        this.f11877a = c1772l;
    }

    @Override // u.N
    public final boolean a() {
        return true;
    }

    @Override // u.N
    public final ListenableFuture b(TotalCaptureResult totalCaptureResult) {
        Integer num;
        int intValue;
        H.n e6 = H.l.e(Boolean.TRUE);
        if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((intValue = num.intValue()) == 1 || intValue == 2)) {
            B5.a.b("Camera2CapturePipeline", "TriggerAf? AF mode auto");
            Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num2 != null && num2.intValue() == 0) {
                B5.a.b("Camera2CapturePipeline", "Trigger AF");
                this.f11878b = true;
                this.f11877a.f12008h.f(false);
            }
        }
        return e6;
    }

    @Override // u.N
    public final void c() {
        if (this.f11878b) {
            B5.a.b("Camera2CapturePipeline", "cancel TriggerAF");
            this.f11877a.f12008h.a(true, false);
        }
    }
}
