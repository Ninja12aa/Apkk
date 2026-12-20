package S5;

import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f6916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f6917b;

    public I5(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1809p5 interfaceC1809p5) {
        this.f6916a = interfaceC1809p5;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f6917b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f6917b;
        z6 z6Var = appMeasurementDynamiteService.f19462e.f7583i;
        C1178s3.k(z6Var);
        C1178s3 c1178s3 = appMeasurementDynamiteService.f19462e;
        z6Var.a0(this.f6916a, c1178s3.f7600z != null && c1178s3.f7600z.booleanValue());
    }
}
