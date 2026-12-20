package S5;

import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: S5.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1100h5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f7358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f7361d;

    public RunnableC1100h5(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1809p5 interfaceC1809p5, String str, String str2) {
        this.f7358a = interfaceC1809p5;
        this.f7359b = str;
        this.f7360c = str2;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f7361d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h5Q = this.f7361d.f19462e.q();
        h5Q.g();
        h5Q.h();
        E6 e6X = h5Q.x(false);
        h5Q.v(new RunnableC1180s5(h5Q, this.f7359b, this.f7360c, e6X, this.f7358a));
    }
}
