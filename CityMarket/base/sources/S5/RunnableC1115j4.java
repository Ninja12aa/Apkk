package S5;

import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: S5.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1115j4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f7390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f7393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f7394e;

    public RunnableC1115j4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1809p5 interfaceC1809p5, String str, String str2, boolean z10) {
        this.f7390a = interfaceC1809p5;
        this.f7391b = str;
        this.f7392c = str2;
        this.f7393d = z10;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f7394e = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h5Q = this.f7394e.f19462e.q();
        h5Q.g();
        h5Q.h();
        h5Q.v(new Y4(h5Q, this.f7391b, this.f7392c, h5Q.x(false), this.f7393d, this.f7390a));
    }
}
