package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;

/* loaded from: classes.dex */
class j0 {

    /* renamed from: d, reason: collision with root package name */
    private static j0 f1173d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f1174a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f1175b;

    /* renamed from: c, reason: collision with root package name */
    private final a f1176c = new a();

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f1177a;

        /* renamed from: b, reason: collision with root package name */
        long f1178b;

        a() {
        }
    }

    j0(Context context, LocationManager locationManager) {
        this.f1174a = context;
        this.f1175b = locationManager;
    }

    static j0 a(Context context) {
        if (f1173d == null) {
            Context applicationContext = context.getApplicationContext();
            f1173d = new j0(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
        }
        return f1173d;
    }

    private Location b() {
        Location c10 = androidx.core.content.c.c(this.f1174a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location c11 = androidx.core.content.c.c(this.f1174a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (c11 == null || c10 == null) ? c11 != null ? c11 : c10 : c11.getTime() > c10.getTime() ? c11 : c10;
    }

    private Location c(String str) {
        try {
            if (this.f1175b.isProviderEnabled(str)) {
                return this.f1175b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        return this.f1176c.f1178b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j10;
        a aVar = this.f1176c;
        long currentTimeMillis = System.currentTimeMillis();
        i0 b10 = i0.b();
        b10.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        b10.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = b10.f1172c == 1;
        long j11 = b10.f1171b;
        long j12 = b10.f1170a;
        b10.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = b10.f1171b;
        if (j11 == -1 || j12 == -1) {
            j10 = currentTimeMillis + 43200000;
        } else {
            if (currentTimeMillis <= j12) {
                j13 = currentTimeMillis > j11 ? j12 : j11;
            }
            j10 = j13 + 60000;
        }
        aVar.f1177a = z10;
        aVar.f1178b = j10;
    }

    boolean d() {
        a aVar = this.f1176c;
        if (e()) {
            return aVar.f1177a;
        }
        Location b10 = b();
        if (b10 != null) {
            f(b10);
            return aVar.f1177a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
