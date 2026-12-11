package E1;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import android.os.Handler;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1300a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationManager f1301b;

    /* renamed from: c, reason: collision with root package name */
    public final j f1302c;

    /* renamed from: f, reason: collision with root package name */
    public String f1305f;

    /* renamed from: g, reason: collision with root package name */
    public double f1306g;

    /* renamed from: h, reason: collision with root package name */
    public double f1307h;

    /* renamed from: i, reason: collision with root package name */
    public Calendar f1308i;
    public boolean j = false;

    /* renamed from: d, reason: collision with root package name */
    public final l f1303d = new OnNmeaMessageListener() { // from class: E1.l
        @Override // android.location.OnNmeaMessageListener
        public final void onNmeaMessage(String str, long j) {
            n nVar = n.this;
            nVar.getClass();
            if (str.trim().matches("^\\$..GGA.*$")) {
                nVar.f1305f = str;
                nVar.f1308i = Calendar.getInstance();
            }
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public final m f1304e = new m(this);

    /* JADX WARN: Type inference failed for: r2v3, types: [E1.l] */
    public n(Context context, j jVar) {
        this.f1300a = context;
        this.f1302c = jVar;
        this.f1301b = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
    }

    public final void a(Location location) {
        j jVar;
        if (location == null) {
            return;
        }
        if (location.getExtras() == null) {
            location.setExtras(Bundle.EMPTY);
        }
        location.getExtras().putDouble("geolocator_mslSatelliteCount", this.f1306g);
        location.getExtras().putDouble("geolocator_mslSatellitesUsedInFix", this.f1307h);
        if (this.f1305f == null || (jVar = this.f1302c) == null || !this.j) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, -5);
        Calendar calendar2 = this.f1308i;
        if ((calendar2 == null || !calendar2.before(calendar)) && jVar.f1295d) {
            String[] split = this.f1305f.split(",");
            String str = split[0];
            if (!this.f1305f.trim().matches("^\\$..GGA.*$") || split.length <= 9 || split[9].isEmpty()) {
                return;
            }
            double parseDouble = Double.parseDouble(split[9]);
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            location.getExtras().putDouble("geolocator_mslAltitude", parseDouble);
        }
    }

    public final void b() {
        LocationManager locationManager;
        if (this.j || this.f1302c == null || (locationManager = this.f1301b) == null || this.f1300a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        locationManager.addNmeaListener(this.f1303d, (Handler) null);
        locationManager.registerGnssStatusCallback(this.f1304e, (Handler) null);
        this.j = true;
    }
}
