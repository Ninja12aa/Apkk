package S5;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import java.util.Objects;

/* JADX INFO: renamed from: S5.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1132l5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f7430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f7432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H5 f7433d;

    public RunnableC1132l5(H5 h10, C c10, String str, InterfaceC1809p5 interfaceC1809p5) {
        this.f7430a = c10;
        this.f7431b = str;
        this.f7432c = interfaceC1809p5;
        Objects.requireNonNull(h10);
        this.f7433d = h10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1809p5 interfaceC1809p5 = this.f7432c;
        H5 h10 = this.f7433d;
        byte[] bArrT2 = null;
        try {
            try {
                InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                if (interfaceC1219y2 != null) {
                    bArrT2 = interfaceC1219y2.t2(this.f7430a, this.f7431b);
                    h10.u();
                    z6 z6Var = h10.f7124a.f7583i;
                    C1178s3.k(z6Var);
                    z6Var.Z(interfaceC1809p5, bArrT2);
                    return;
                }
                C1178s3 c1178s3 = h10.f7124a;
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6995f.a("Discarding data. Failed to send event to service to bundle");
                z6 z6Var2 = c1178s3.f7583i;
                C1178s3.k(z6Var2);
                z6Var2.Z(interfaceC1809p5, null);
            } catch (RemoteException e10) {
                N2 n11 = h10.f7124a.f7580f;
                C1178s3.m(n11);
                n11.f6995f.b(e10, "Failed to send event to the service to bundle");
            }
        } catch (Throwable th) {
            z6 z6Var3 = h10.f7124a.f7583i;
            C1178s3.k(z6Var3);
            z6Var3.Z(interfaceC1809p5, null);
            throw th;
        }
    }
}
