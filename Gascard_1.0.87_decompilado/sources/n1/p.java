package n1;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import android.os.Handler;
import java.util.Calendar;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12143a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationManager f12144b;

    /* renamed from: c, reason: collision with root package name */
    public final m f12145c;

    /* renamed from: f, reason: collision with root package name */
    public String f12148f;

    /* renamed from: g, reason: collision with root package name */
    public double f12149g;

    /* renamed from: h, reason: collision with root package name */
    public double f12150h;

    /* renamed from: i, reason: collision with root package name */
    public Calendar f12151i;
    public boolean j = false;

    /* renamed from: d, reason: collision with root package name */
    public final n f12146d = new OnNmeaMessageListener() { // from class: n1.n
        @Override // android.location.OnNmeaMessageListener
        public final void onNmeaMessage(String str, long j) {
            p pVar = p.this;
            pVar.getClass();
            if (str.trim().matches("^\\$..GGA.*$")) {
                pVar.f12148f = str;
                pVar.f12151i = Calendar.getInstance();
            }
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public final o f12147e = new o(this);

    /* JADX WARN: Type inference failed for: r2v3, types: [n1.n] */
    public p(Context context, m mVar) {
        this.f12143a = context;
        this.f12145c = mVar;
        this.f12144b = (LocationManager) context.getSystemService("location");
    }

    public final void a(Location location) {
        m mVar;
        if (location != null) {
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            location.getExtras().putDouble("geolocator_mslSatelliteCount", this.f12149g);
            location.getExtras().putDouble("geolocator_mslSatellitesUsedInFix", this.f12150h);
            if (this.f12148f != null && (mVar = this.f12145c) != null && this.j) {
                Calendar calendar = Calendar.getInstance();
                calendar.add(13, -5);
                Calendar calendar2 = this.f12151i;
                if ((calendar2 == null || !calendar2.before(calendar)) && mVar.f12140d) {
                    String[] split = this.f12148f.split(",");
                    String str = split[0];
                    if (this.f12148f.trim().matches("^\\$..GGA.*$") && split.length > 9 && !split[9].isEmpty()) {
                        double parseDouble = Double.parseDouble(split[9]);
                        if (location.getExtras() == null) {
                            location.setExtras(Bundle.EMPTY);
                        }
                        location.getExtras().putDouble("geolocator_mslAltitude", parseDouble);
                    }
                }
            }
        }
    }

    public final void b() {
        LocationManager locationManager;
        if (!this.j && this.f12145c != null && (locationManager = this.f12144b) != null && this.f12143a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
            locationManager.addNmeaListener(this.f12146d, (Handler) null);
            locationManager.registerGnssStatusCallback(this.f12147e, (Handler) null);
            this.j = true;
        }
    }
}
