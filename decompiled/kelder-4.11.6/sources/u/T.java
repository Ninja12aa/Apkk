package u;

import X2.AbstractC0329u;
import X2.K3;
import android.hardware.camera2.TotalCaptureResult;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class T implements N {

    /* renamed from: g, reason: collision with root package name */
    public static final long f11911g = TimeUnit.SECONDS.toNanos(2);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f11912h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C1772l f11913a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11914b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11915c = false;

    /* renamed from: d, reason: collision with root package name */
    public final G.k f11916d;

    /* renamed from: e, reason: collision with root package name */
    public final G.e f11917e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11918f;

    public T(C1772l c1772l, int i5, G.k kVar, G.e eVar, boolean z2) {
        this.f11913a = c1772l;
        this.f11914b = i5;
        this.f11916d = kVar;
        this.f11917e = eVar;
        this.f11918f = z2;
    }

    @Override // u.N
    public final boolean a() {
        return this.f11914b == 0;
    }

    @Override // u.N
    public final ListenableFuture b(TotalCaptureResult totalCaptureResult) {
        B5.a.b("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + D.N.g(totalCaptureResult, this.f11914b));
        if (D.N.g(totalCaptureResult, this.f11914b)) {
            if (!this.f11913a.f12017r) {
                B5.a.b("Camera2CapturePipeline", "Turn on torch");
                this.f11915c = true;
                H.d a3 = H.d.a(K3.a(new S(this, 0)));
                S s6 = new S(this, 1);
                G.k kVar = this.f11916d;
                a3.getClass();
                return H.l.j(H.l.j(H.l.j(a3, s6, kVar), new S(this, 2), this.f11916d), new J3.c(18, new B.Z(6)), AbstractC0329u.a());
            }
            B5.a.b("Camera2CapturePipeline", "Torch already on, not turn on");
        }
        return H.l.e(Boolean.FALSE);
    }

    @Override // u.N
    public final void c() {
        if (this.f11915c) {
            C1772l c1772l = this.f11913a;
            c1772l.j.a(null, false);
            B5.a.b("Camera2CapturePipeline", "Turning off torch");
            if (this.f11918f) {
                c1772l.f12008h.a(false, true);
            }
        }
    }
}
