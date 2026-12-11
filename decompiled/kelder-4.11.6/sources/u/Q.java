package u;

import H1.RunnableC0146c;
import X2.AbstractC0329u;
import X2.K3;
import android.hardware.camera2.TotalCaptureResult;
import c0.C0717f;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class Q implements N {

    /* renamed from: f, reason: collision with root package name */
    public static final long f11902f = TimeUnit.SECONDS.toNanos(2);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f11903g = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C1772l f11904a;

    /* renamed from: b, reason: collision with root package name */
    public final G.k f11905b;

    /* renamed from: c, reason: collision with root package name */
    public final G.e f11906c;

    /* renamed from: d, reason: collision with root package name */
    public final I.j f11907d;

    /* renamed from: e, reason: collision with root package name */
    public final i1.n f11908e;

    public Q(C1772l c1772l, G.k kVar, G.e eVar, i1.n nVar) {
        this.f11904a = c1772l;
        this.f11905b = kVar;
        this.f11906c = eVar;
        this.f11908e = nVar;
        I.j jVar = c1772l.f12016q;
        Objects.requireNonNull(jVar);
        this.f11907d = jVar;
    }

    @Override // u.N
    public final boolean a() {
        return false;
    }

    @Override // u.N
    public final ListenableFuture b(TotalCaptureResult totalCaptureResult) {
        B5.a.b("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
        AtomicReference atomicReference = new AtomicReference();
        androidx.concurrent.futures.n a3 = K3.a(new C0717f(atomicReference, 5));
        H.d a6 = H.d.a(K3.a(new A.f(22, this, atomicReference)));
        P p6 = new P(this, 1);
        a6.getClass();
        G.k kVar = this.f11905b;
        H.b j = H.l.j(H.l.j(H.l.j(H.l.j(H.l.j(a6, p6, kVar), new P(this, 2), kVar), new A.f(23, this, a3), kVar), new P(this, 3), kVar), new P(this, 4), kVar);
        B.Z z2 = new B.Z(5);
        return H.l.j(j, new J3.c(18, z2), AbstractC0329u.a());
    }

    @Override // u.N
    public final void c() {
        B5.a.b("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
        boolean m6 = this.f11908e.m();
        C1772l c1772l = this.f11904a;
        if (m6) {
            c1772l.r(false);
        }
        c1772l.f12008h.c(false).addListener(new RunnableC0146c(26), this.f11905b);
        c1772l.f12008h.a(false, true);
        G.e d4 = AbstractC0329u.d();
        I.j jVar = this.f11907d;
        Objects.requireNonNull(jVar);
        d4.execute(new com.facebook.appevents.b(16, jVar));
    }
}
