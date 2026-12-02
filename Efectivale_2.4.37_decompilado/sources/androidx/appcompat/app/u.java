package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import java.util.Calendar;
import okhttp3.internal.ws.RealWebSocket;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class u {

    /* renamed from: d, reason: collision with root package name */
    private static u f805d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f806a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f807b;

    /* renamed from: c, reason: collision with root package name */
    private final a f808c = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f809a;

        /* renamed from: b, reason: collision with root package name */
        long f810b;

        a() {
        }
    }

    u(Context context, LocationManager locationManager) {
        this.f806a = context;
        this.f807b = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u a(Context context) {
        if (f805d == null) {
            Context applicationContext = context.getApplicationContext();
            f805d = new u(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f805d;
    }

    private Location b() {
        Location location;
        Location location2 = null;
        if (PermissionChecker.b(this.f806a, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            location = c("network");
        } else {
            location = null;
        }
        if (PermissionChecker.b(this.f806a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location2 = c("gps");
        }
        if (location2 != null && location != null) {
            if (location2.getTime() > location.getTime()) {
                return location2;
            }
            return location;
        }
        if (location2 != null) {
            return location2;
        }
        return location;
    }

    private Location c(String str) {
        try {
            if (this.f807b.isProviderEnabled(str)) {
                return this.f807b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean e() {
        if (this.f808c.f810b > System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    private void f(Location location) {
        long j6;
        a aVar = this.f808c;
        long currentTimeMillis = System.currentTimeMillis();
        t b7 = t.b();
        b7.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        b7.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z6 = true;
        if (b7.f804c != 1) {
            z6 = false;
        }
        boolean z7 = z6;
        long j7 = b7.f803b;
        long j8 = b7.f802a;
        b7.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j9 = b7.f803b;
        if (j7 != -1 && j8 != -1) {
            if (currentTimeMillis > j8) {
                j7 = j9;
            } else if (currentTimeMillis > j7) {
                j7 = j8;
            }
            j6 = j7 + RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS;
        } else {
            j6 = currentTimeMillis + 43200000;
        }
        aVar.f809a = z7;
        aVar.f810b = j6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        a aVar = this.f808c;
        if (e()) {
            return aVar.f809a;
        }
        Location b7 = b();
        if (b7 != null) {
            f(b7);
            return aVar.f809a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i6 = Calendar.getInstance().get(11);
        if (i6 >= 6 && i6 < 22) {
            return false;
        }
        return true;
    }
}
