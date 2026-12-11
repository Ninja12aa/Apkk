package g3;

import com.google.android.gms.internal.measurement.Y2;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* renamed from: g3.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1393p0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9694S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Y2 f9695T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f9696U;

    public RunnableC1393p0(AppMeasurementDynamiteService appMeasurementDynamiteService, Y2 y22, int i5) {
        this.f9694S = i5;
        switch (i5) {
            case 1:
                this.f9695T = y22;
                Objects.requireNonNull(appMeasurementDynamiteService);
                this.f9696U = appMeasurementDynamiteService;
                break;
            default:
                this.f9695T = y22;
                this.f9696U = appMeasurementDynamiteService;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9694S) {
            case 0:
                C1391o1 m6 = this.f9696U.f8023c.m();
                m6.C();
                m6.D();
                m6.Q(new B2.k(m6, m6.S(false), this.f9695T));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.f9696U;
                T1 t12 = appMeasurementDynamiteService.f8023c.f9716a0;
                C1396q0.g(t12);
                C1396q0 c1396q0 = appMeasurementDynamiteService.f8023c;
                t12.t0(this.f9695T, c1396q0.q0 != null && c1396q0.q0.booleanValue());
                break;
        }
    }
}
