package S5;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1178s3 f6892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6893b;

    public H2(AppMeasurementDynamiteService appMeasurementDynamiteService, C1178s3 c1178s3, long j10) {
        this.f6892a = c1178s3;
        this.f6893b = j10;
        Objects.requireNonNull(appMeasurementDynamiteService);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1178s3 c1178s3 = this.f6892a;
        boolean zQ = c1178s3.f7578d.q(null, C1198v2.f7734g1);
        R4 r10 = c1178s3.f7587m;
        if (zQ) {
            C1178s3.l(r10);
            r10.G("legacy_initialize");
        }
        C1191u2 c1191u2 = C1198v2.f7749l1;
        C1133m c1133m = c1178s3.f7578d;
        if (c1133m.q(null, c1191u2) && c1133m.q(null, C1198v2.f7699S0)) {
            C1178s3.l(r10);
            r10.I(this.f6893b, "sdk_init");
        }
    }
}
