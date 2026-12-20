package S5;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1160p5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f7489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C f7491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H5 f7492d;

    public RunnableC1160p5(H5 h10, boolean z10, E6 e10, boolean z11, C c10, String str) {
        this.f7489a = e10;
        this.f7490b = z11;
        this.f7491c = c10;
        Objects.requireNonNull(h10);
        this.f7492d = h10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        H5 h10 = this.f7492d;
        InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
        if (interfaceC1219y2 == null) {
            N2 n10 = h10.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Discarding data. Failed to send event to service");
        } else {
            E6 e10 = this.f7489a;
            C3247p.h(e10);
            h10.A(interfaceC1219y2, this.f7490b ? null : this.f7491c, e10);
            h10.u();
        }
    }
}
