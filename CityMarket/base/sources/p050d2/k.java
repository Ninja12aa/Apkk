package p050d2;

import com.baseflow.geolocator.location.LocationAccuracy;
import java.util.Map;

/* JADX INFO: compiled from: LocationOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationAccuracy f26419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26422d;

    private k(LocationAccuracy locationAccuracy, long j10, long j11, boolean z10) {
        this.f26419a = locationAccuracy;
        this.f26420b = j10;
        this.f26421c = j11;
        this.f26422d = z10;
    }

    public static k a(Map<String, Object> map) {
        if (map == null) {
            return new k(LocationAccuracy.best, 0L, 5000L, false);
        }
        Integer num = (Integer) map.get("accuracy");
        Integer num2 = (Integer) map.get("distanceFilter");
        Integer num3 = (Integer) map.get("timeInterval");
        Boolean bool = (Boolean) map.get("useMSLAltitude");
        LocationAccuracy locationAccuracy = LocationAccuracy.best;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                locationAccuracy = LocationAccuracy.lowest;
            } else if (iIntValue == 1) {
                locationAccuracy = LocationAccuracy.low;
            } else if (iIntValue == 2) {
                locationAccuracy = LocationAccuracy.medium;
            } else if (iIntValue == 3) {
                locationAccuracy = LocationAccuracy.high;
            } else if (iIntValue == 5) {
                locationAccuracy = LocationAccuracy.bestForNavigation;
            }
        }
        return new k(locationAccuracy, num2 != null ? num2.intValue() : 0L, num3 != null ? num3.intValue() : 5000L, bool != null && bool.booleanValue());
    }
}
