package S5;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import java.util.ArrayList;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.s5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1180s5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E6 f7608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f7609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H5 f7610e;

    public RunnableC1180s5(H5 h10, String str, String str2, E6 e10, InterfaceC1809p5 interfaceC1809p5) {
        this.f7606a = str;
        this.f7607b = str2;
        this.f7608c = e10;
        this.f7609d = interfaceC1809p5;
        Objects.requireNonNull(h10);
        this.f7610e = h10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1809p5 interfaceC1809p5 = this.f7609d;
        String str = this.f7607b;
        String str2 = this.f7606a;
        H5 h10 = this.f7610e;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                if (interfaceC1219y2 == null) {
                    C1178s3 c1178s3 = h10.f7124a;
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f6995f.c(str2, str, "Failed to get conditional properties; not connected to service");
                    z6 z6Var = c1178s3.f7583i;
                    C1178s3.k(z6Var);
                    z6Var.c0(interfaceC1809p5, arrayList);
                    return;
                }
                E6 e10 = this.f7608c;
                C3247p.h(e10);
                arrayList = z6.d0(interfaceC1219y2.r0(str2, str, e10));
                h10.u();
                z6 z6Var2 = h10.f7124a.f7583i;
                C1178s3.k(z6Var2);
                z6Var2.c0(interfaceC1809p5, arrayList);
            } catch (RemoteException e11) {
                N2 n11 = h10.f7124a.f7580f;
                C1178s3.m(n11);
                n11.f6995f.d("Failed to get conditional properties; remote exception", str2, str, e11);
            }
        } catch (Throwable th) {
            z6 z6Var3 = h10.f7124a.f7583i;
            C1178s3.k(z6Var3);
            z6Var3.c0(interfaceC1809p5, arrayList);
            throw th;
        }
    }
}
