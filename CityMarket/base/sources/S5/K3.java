package S5;

import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import p227o5.C3129f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f6952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f6953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f6955d;

    public K3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1809p5 interfaceC1809p5, C c10, String str) {
        this.f6952a = interfaceC1809p5;
        this.f6953b = c10;
        this.f6954c = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f6955d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h5Q = this.f6955d.f19462e.q();
        h5Q.g();
        h5Q.h();
        C1178s3 c1178s3 = h5Q.f7124a;
        z6 z6Var = c1178s3.f7583i;
        C1178s3.k(z6Var);
        int iC = C3129f.f33903b.c(z6Var.f7124a.f7575a, 12451000);
        InterfaceC1809p5 interfaceC1809p5 = this.f6952a;
        if (iC == 0) {
            h5Q.v(new RunnableC1132l5(h5Q, this.f6953b, this.f6954c, interfaceC1809p5));
            return;
        }
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f6998i.a("Not bundling data. Service unavailable or out of date");
        z6 z6Var2 = c1178s3.f7583i;
        C1178s3.k(z6Var2);
        z6Var2.Z(interfaceC1809p5, new byte[0]);
    }
}
