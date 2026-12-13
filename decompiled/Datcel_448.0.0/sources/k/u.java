package k;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class u extends E4.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13590c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f13591d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f13592e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, s3.k kVar) {
        super(xVar);
        this.f13591d = xVar;
        this.f13592e = kVar;
    }

    @Override // E4.g
    public final IntentFilter g() {
        switch (this.f13590c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // E4.g
    public final int j() {
        Location location;
        boolean z8;
        long j9;
        Location location2;
        switch (this.f13590c) {
            case 0:
                return q.a((PowerManager) this.f13592e) ? 2 : 1;
            default:
                s3.k kVar = (s3.k) this.f13592e;
                C0887G c0887g = (C0887G) kVar.f16023d;
                if (c0887g.f13485b > System.currentTimeMillis()) {
                    z8 = c0887g.f13484a;
                } else {
                    Context context = (Context) kVar.f16021b;
                    int b9 = J.d.b(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location location3 = null;
                    LocationManager locationManager = (LocationManager) kVar.f16022c;
                    if (b9 == 0) {
                        try {
                        } catch (Exception e9) {
                            Log.d("TwilightManager", "Failed to get last known location", e9);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (J.d.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e10) {
                            Log.d("TwilightManager", "Failed to get last known location", e10);
                        }
                    }
                    if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                        location = location3;
                    }
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (C0886F.f13480d == null) {
                            C0886F.f13480d = new C0886F();
                        }
                        C0886F c0886f = C0886F.f13480d;
                        c0886f.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        c0886f.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
                        z8 = c0886f.f13483c == 1;
                        long j10 = c0886f.f13482b;
                        long j11 = c0886f.f13481a;
                        c0886f.a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j12 = c0886f.f13482b;
                        if (j10 == -1 || j11 == -1) {
                            j9 = currentTimeMillis + 43200000;
                        } else {
                            if (currentTimeMillis <= j11) {
                                j12 = currentTimeMillis > j10 ? j11 : j10;
                            }
                            j9 = j12 + 60000;
                        }
                        c0887g.f13484a = z8;
                        c0887g.f13485b = j9;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i9 = Calendar.getInstance().get(11);
                        if (i9 < 6 || i9 >= 22) {
                            z8 = true;
                        }
                    }
                }
                return z8 ? 2 : 1;
        }
    }

    @Override // E4.g
    public final void n() {
        switch (this.f13590c) {
            case 0:
                this.f13591d.m(true, true);
                break;
            default:
                this.f13591d.m(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, Context context) {
        super(xVar);
        this.f13591d = xVar;
        this.f13592e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
