package S5;

import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.q5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1167q5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f7539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1102i f7541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H5 f7542d;

    public RunnableC1167q5(H5 h10, boolean z10, E6 e10, boolean z11, C1102i c1102i, C1102i c1102i2) {
        this.f7539a = e10;
        this.f7540b = z11;
        this.f7541c = c1102i;
        Objects.requireNonNull(h10);
        this.f7542d = h10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        H5 h10 = this.f7542d;
        InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
        if (interfaceC1219y2 == null) {
            N2 n10 = h10.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Discarding data. Failed to send conditional user property to service");
        } else {
            E6 e10 = this.f7539a;
            C3247p.h(e10);
            h10.A(interfaceC1219y2, this.f7540b ? null : this.f7541c, e10);
            h10.u();
        }
    }
}
