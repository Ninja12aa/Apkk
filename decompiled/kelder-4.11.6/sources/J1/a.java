package J1;

import android.adservices.measurement.MeasurementManager;
import android.window.BackEvent;

/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ MeasurementManager h(Object obj) {
        return (MeasurementManager) obj;
    }

    public static /* synthetic */ BackEvent o(int i5, float f6, float f7, float f8) {
        return new BackEvent(f6, f7, f8, i5);
    }

    public static /* bridge */ /* synthetic */ Class p() {
        return MeasurementManager.class;
    }

    public static /* synthetic */ void q() {
    }
}
