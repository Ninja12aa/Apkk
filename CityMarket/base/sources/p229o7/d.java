package p229o7;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashSet;
import p213n7.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f33943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.InterfaceC0426a f33944b;

    public d(AppMeasurementSdk appMeasurementSdk, a.InterfaceC0426a interfaceC0426a) {
        this.f33944b = interfaceC0426a;
        appMeasurementSdk.a(new c(this));
        this.f33943a = new HashSet();
    }
}
