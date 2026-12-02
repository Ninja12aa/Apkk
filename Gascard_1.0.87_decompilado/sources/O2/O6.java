package O2;

import B.AbstractC0025m0;
import android.util.Log;
import io.flutter.plugins.googlemaps.C1097y;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class O6 {
    public static C1097y a(String str) {
        return new C1097y("channel-error", AbstractC0025m0.D("Unable to establish connection on channel: ", str, "."), "");
    }

    public static ArrayList b(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof C1097y) {
            C1097y c1097y = (C1097y) th;
            arrayList.add(c1097y.f8308H);
            arrayList.add(c1097y.getMessage());
            arrayList.add(c1097y.f8309L);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }
}
