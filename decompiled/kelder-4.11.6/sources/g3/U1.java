package g3;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0806d3;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* loaded from: classes.dex */
public final class U1 implements F0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0806d3 f9343a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f9344b;

    public U1(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0806d3 interfaceC0806d3) {
        this.f9344b = appMeasurementDynamiteService;
        this.f9343a = interfaceC0806d3;
    }

    @Override // g3.F0
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        try {
            this.f9343a.k(str, str2, bundle, j);
        } catch (RemoteException e6) {
            C1396q0 c1396q0 = this.f9344b.f8023c;
            if (c1396q0 != null) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9398a0.b(e6, "Event listener threw exception");
            }
        }
    }
}
