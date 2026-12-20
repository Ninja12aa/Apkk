package S5;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1124k5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f7414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1223z f7416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f7417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H5 f7418e;

    public RunnableC1124k5(H5 h10, boolean z10, E6 e10, boolean z11, C1223z c1223z, Bundle bundle) {
        this.f7414a = e10;
        this.f7415b = z11;
        this.f7416c = c1223z;
        this.f7417d = bundle;
        Objects.requireNonNull(h10);
        this.f7418e = h10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        H5 h10 = this.f7418e;
        InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
        C1178s3 c1178s3 = h10.f7124a;
        if (interfaceC1219y2 == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Failed to send default event parameters to service");
            return;
        }
        boolean zQ = c1178s3.f7578d.q(null, C1198v2.f7689N0);
        E6 e10 = this.f7414a;
        if (zQ) {
            C3247p.h(e10);
            h10.A(interfaceC1219y2, this.f7415b ? null : this.f7416c, e10);
            return;
        }
        try {
            C3247p.h(e10);
            interfaceC1219y2.O0(this.f7417d, e10);
            h10.u();
        } catch (RemoteException e11) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e11, "Failed to send default event parameters to service");
        }
    }
}
