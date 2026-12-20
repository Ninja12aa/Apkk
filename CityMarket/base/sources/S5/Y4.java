package S5;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import java.util.List;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E6 f7162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f7163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f7164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H5 f7165f;

    public Y4(H5 h10, String str, String str2, E6 e10, boolean z10, InterfaceC1809p5 interfaceC1809p5) {
        this.f7160a = str;
        this.f7161b = str2;
        this.f7162c = e10;
        this.f7163d = z10;
        this.f7164e = interfaceC1809p5;
        Objects.requireNonNull(h10);
        this.f7165f = h10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e10;
        String str = this.f7160a;
        InterfaceC1809p5 interfaceC1809p5 = this.f7164e;
        H5 h10 = this.f7165f;
        Bundle bundle2 = new Bundle();
        try {
            try {
                InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                String str2 = this.f7161b;
                C1178s3 c1178s3 = h10.f7124a;
                if (interfaceC1219y2 == null) {
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f6995f.c(str, str2, "Failed to get user properties; not connected to service");
                    z6 z6Var = c1178s3.f7583i;
                    C1178s3.k(z6Var);
                    z6Var.b0(interfaceC1809p5, bundle2);
                    return;
                }
                E6 e11 = this.f7162c;
                C3247p.h(e11);
                List<u6> listM2 = interfaceC1219y2.m2(str, str2, this.f7163d, e11);
                String[] strArr = z6.f7849g;
                bundle = new Bundle();
                if (listM2 != null) {
                    for (u6 u6Var : listM2) {
                        String str3 = u6Var.f7655e;
                        String str4 = u6Var.f7652b;
                        if (str3 != null) {
                            bundle.putString(str4, str3);
                        } else {
                            Long l9 = u6Var.f7654d;
                            if (l9 != null) {
                                bundle.putLong(str4, l9.longValue());
                            } else {
                                Double d10 = u6Var.f7657g;
                                if (d10 != null) {
                                    bundle.putDouble(str4, d10.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    h10.u();
                    z6 z6Var2 = c1178s3.f7583i;
                    C1178s3.k(z6Var2);
                    z6Var2.b0(interfaceC1809p5, bundle);
                } catch (RemoteException e12) {
                    e10 = e12;
                    N2 n11 = h10.f7124a.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.c(str, e10, "Failed to get user properties; remote exception");
                    z6 z6Var3 = h10.f7124a.f7583i;
                    C1178s3.k(z6Var3);
                    z6Var3.b0(interfaceC1809p5, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle2 = bundle;
                z6 z6Var4 = h10.f7124a.f7583i;
                C1178s3.k(z6Var4);
                z6Var4.b0(interfaceC1809p5, bundle2);
                throw th;
            }
        } catch (RemoteException e13) {
            bundle = bundle2;
            e10 = e13;
        } catch (Throwable th2) {
            th = th2;
            z6 z6Var5 = h10.f7124a.f7583i;
            C1178s3.k(z6Var5);
            z6Var5.b0(interfaceC1809p5, bundle2);
            throw th;
        }
    }
}
