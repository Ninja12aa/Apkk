package g3;

import F2.AbstractC0129e;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class T extends AbstractC0129e {
    @Override // F2.AbstractC0129e, D2.c
    public final int a() {
        return 12451000;
    }

    @Override // F2.AbstractC0129e
    public final /* synthetic */ IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return queryLocalInterface instanceof J ? (J) queryLocalInterface : new H(iBinder);
    }

    @Override // F2.AbstractC0129e
    public final String o() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // F2.AbstractC0129e
    public final String p() {
        return "com.google.android.gms.measurement.START";
    }
}
