package S5;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6 f6914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f6915b;

    public I4(AppMeasurementDynamiteService appMeasurementDynamiteService, C6 c10) {
        this.f6914a = c10;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f6915b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6 c10;
        R4 r10 = this.f6915b.f19462e.f7587m;
        C1178s3.l(r10);
        r10.g();
        r10.h();
        C6 c11 = this.f6914a;
        if (c11 != null && c11 != (c10 = r10.f7062d)) {
            C3247p.j("EventInterceptor already set.", c10 == null);
        }
        r10.f7062d = c11;
    }
}
