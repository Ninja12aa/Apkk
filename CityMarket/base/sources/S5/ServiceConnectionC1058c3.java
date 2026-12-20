package S5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.V6;
import java.util.Objects;

/* JADX INFO: renamed from: S5.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC1058c3 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1066d3 f7244b;

    public ServiceConnectionC1058c3(C1066d3 c1066d3, String str) {
        Objects.requireNonNull(c1066d3);
        this.f7244b = c1066d3;
        this.f7243a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C1066d3 c1066d3 = this.f7244b;
        if (iBinder == null) {
            N2 n10 = c1066d3.f7256a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i10 = com.google.android.gms.internal.measurement.S4.f17682e;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            com.google.android.gms.internal.measurement.T4 r10 = iInterfaceQueryLocalInterface instanceof com.google.android.gms.internal.measurement.T4 ? (com.google.android.gms.internal.measurement.T4) iInterfaceQueryLocalInterface : new com.google.android.gms.internal.measurement.R4(iBinder);
            if (r10 == null) {
                N2 n11 = c1066d3.f7256a.f7580f;
                C1178s3.m(n11);
                n11.f6998i.a("Install Referrer Service implementation was not found");
                return;
            }
            C1178s3 c1178s3 = c1066d3.f7256a;
            N2 n12 = c1178s3.f7580f;
            C1178s3.m(n12);
            n12.f7003n.a("Install Referrer Service connected");
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.q(new RunnableC1050b3(this, r10, this));
        } catch (RuntimeException e10) {
            N2 n13 = c1066d3.f7256a.f7580f;
            C1178s3.m(n13);
            n13.f6998i.b(e10, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        N2 n10 = this.f7244b.f7256a.f7580f;
        C1178s3.m(n10);
        n10.f7003n.a("Install Referrer Service disconnected");
    }
}
