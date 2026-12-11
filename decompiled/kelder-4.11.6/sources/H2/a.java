package H2;

import F2.AbstractC0133i;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class a extends AbstractC0133i {
    @Override // F2.AbstractC0129e, D2.c
    public final int a() {
        return 253600000;
    }

    @Override // F2.AbstractC0129e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return queryLocalInterface instanceof b ? (b) queryLocalInterface : new b(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", 0);
    }

    @Override // F2.AbstractC0129e
    public final C2.d[] h() {
        return R2.d.f2995c;
    }

    @Override // F2.AbstractC0129e
    public final String o() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // F2.AbstractC0129e
    public final String p() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // F2.AbstractC0129e
    public final boolean q() {
        return true;
    }
}
