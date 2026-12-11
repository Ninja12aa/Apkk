package u;

import X2.AbstractC0329u;
import X2.K3;
import android.hardware.camera2.TotalCaptureResult;
import com.google.common.util.concurrent.ListenableFuture;
import y.C1887a;

/* renamed from: u.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1755G implements N {

    /* renamed from: a, reason: collision with root package name */
    public final C1772l f11873a;

    /* renamed from: b, reason: collision with root package name */
    public final C1887a f11874b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11875c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11876d = false;

    public C1755G(C1772l c1772l, int i5, C1887a c1887a) {
        this.f11873a = c1772l;
        this.f11875c = i5;
        this.f11874b = c1887a;
    }

    @Override // u.N
    public final boolean a() {
        return this.f11875c == 0;
    }

    @Override // u.N
    public final ListenableFuture b(TotalCaptureResult totalCaptureResult) {
        if (!D.N.g(totalCaptureResult, this.f11875c)) {
            return H.l.e(Boolean.FALSE);
        }
        B5.a.b("Camera2CapturePipeline", "Trigger AE");
        this.f11876d = true;
        H.d a3 = H.d.a(K3.a(new k2.b(7, this)));
        B.Z z2 = new B.Z(2);
        G.b a6 = AbstractC0329u.a();
        a3.getClass();
        return H.l.j(a3, new J3.c(18, z2), a6);
    }

    @Override // u.N
    public final void c() {
        if (this.f11876d) {
            B5.a.b("Camera2CapturePipeline", "cancel TriggerAePreCapture");
            this.f11873a.f12008h.a(false, true);
            this.f11874b.f12634b = false;
        }
    }
}
