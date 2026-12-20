package S5;

import android.os.RemoteException;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1076e5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f7280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H5 f7281b;

    public RunnableC1076e5(H5 h10, E6 e10, boolean z10) {
        this.f7280a = e10;
        Objects.requireNonNull(h10);
        this.f7281b = h10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        H5 h10 = this.f7281b;
        InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
        C1178s3 c1178s3 = h10.f7124a;
        if (interfaceC1219y2 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            E6 e10 = this.f7280a;
            C3247p.h(e10);
            C1133m c1133m = c1178s3.f7578d;
            C1191u2 c1191u2 = C1198v2.f7689N0;
            if (c1133m.q(null, c1191u2)) {
                h10.A(interfaceC1219y2, null, e10);
            }
            interfaceC1219y2.L3(e10);
            c1178s3.p().l();
            c1178s3.f7578d.q(null, c1191u2);
            h10.A(interfaceC1219y2, null, e10);
            h10.u();
        } catch (RemoteException e11) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e11, "Failed to send app launch to the service");
        }
    }
}
