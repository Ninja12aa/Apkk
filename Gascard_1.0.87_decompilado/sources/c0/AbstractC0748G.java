package c0;

import android.app.Notification;
import android.location.Location;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import i0.C1042b;
import j0.ExecutorC1354b;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0748G {
    public static boolean a(Location location) {
        return location.isMock();
    }

    public static final boolean b() {
        String str;
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MANUFACTURER;
            if ("Spreadtrum".equalsIgnoreCase(str)) {
                return true;
            }
        }
        String str2 = Build.HARDWARE;
        G5.i.e("HARDWARE", str2);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        G5.i.e("toLowerCase(...)", lowerCase);
        if (!O5.p.g(lowerCase, "ums")) {
            String str3 = Build.MANUFACTURER;
            G5.i.e("MANUFACTURER", str3);
            if (!str3.equalsIgnoreCase("Itel")) {
                String str4 = Build.BRAND;
                G5.i.e("BRAND", str4);
                if (!str4.equalsIgnoreCase("Itel")) {
                    return false;
                }
            }
            String lowerCase2 = str2.toLowerCase(locale);
            G5.i.e("toLowerCase(...)", lowerCase2);
            if (!O5.p.g(lowerCase2, "sp")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void c(LocationManager locationManager, String str, LocationRequest locationRequest, ExecutorC1354b executorC1354b, n1.l lVar) {
        locationManager.requestLocationUpdates(str, locationRequest, executorC1354b, lVar);
    }

    public static void d(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static LocationRequest e(C1042b c1042b) {
        long j = c1042b.f7704b;
        LocationRequest.Builder quality = new LocationRequest.Builder(j).setQuality(c1042b.f7703a);
        long j6 = c1042b.f7705c;
        if (j6 != -1) {
            j = j6;
        }
        return quality.setMinUpdateIntervalMillis(j).setDurationMillis(Long.MAX_VALUE).setMaxUpdates(Integer.MAX_VALUE).setMinUpdateDistanceMeters(c1042b.f7706d).setMaxUpdateDelayMillis(0L).build();
    }
}
