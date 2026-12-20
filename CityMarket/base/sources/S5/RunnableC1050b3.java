package S5;

import android.content.ServiceConnection;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.V6;
import java.util.Objects;

/* JADX INFO: renamed from: S5.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1050b3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.T4 f7227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ServiceConnectionC1058c3 f7228b;

    public RunnableC1050b3(ServiceConnectionC1058c3 serviceConnectionC1058c3, com.google.android.gms.internal.measurement.T4 t10, ServiceConnection serviceConnection) {
        this.f7227a = t10;
        Objects.requireNonNull(serviceConnectionC1058c3);
        this.f7228b = serviceConnectionC1058c3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC1058c3 serviceConnectionC1058c3 = this.f7228b;
        C1178s3 c1178s3 = serviceConnectionC1058c3.f7244b.f7256a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.g();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", serviceConnectionC1058c3.f7243a);
        try {
            if (this.f7227a.a1(bundle) == null) {
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6995f.a("Install Referrer Service returned a null response");
            }
        } catch (Exception e10) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e10.getMessage(), "Exception occurred while retrieving the Install Referrer");
        }
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.g();
        throw new IllegalStateException("Unexpected call on client side");
    }
}
