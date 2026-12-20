package S5;

import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: S5.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1114j3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f7388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f7389b;

    public RunnableC1114j3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1809p5 interfaceC1809p5) {
        this.f7388a = interfaceC1809p5;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f7389b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h5Q = this.f7389b.f19462e.q();
        h5Q.g();
        h5Q.h();
        h5Q.v(new RunnableC1068d5(h5Q, h5Q.x(false), this.f7388a));
    }
}
