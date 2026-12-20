package S5;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC1910v5;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D6 implements InterfaceC1051b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1910v5 f6815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f6816b;

    public D6(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1910v5 interfaceC1910v5) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f6816b = appMeasurementDynamiteService;
        this.f6815a = interfaceC1910v5;
    }

    @Override // S5.InterfaceC1051b4
    public final void a(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f6815a.I(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            C1178s3 c1178s3 = this.f6816b.f19462e;
            if (c1178s3 != null) {
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6998i.b(e10, "Event listener threw exception");
            }
        }
    }
}
