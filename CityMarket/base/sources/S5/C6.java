package S5;

import com.google.android.gms.internal.measurement.InterfaceC1910v5;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1910v5 f6785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f6786b;

    public C6(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1910v5 interfaceC1910v5) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f6786b = appMeasurementDynamiteService;
        this.f6785a = interfaceC1910v5;
    }
}
