package p050d2;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.location.GnssStatus;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.Calendar;

/* JADX INFO: compiled from: NmeaClient.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f26427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f26428c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f26432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f26433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Calendar f26434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f26435j = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @TargetApi(24)
    public final m f26429d = new OnNmeaMessageListener() { // from class: d2.m
        @Override // android.location.OnNmeaMessageListener
        public final void onNmeaMessage(String str, long j10) {
            n nVar = this.f26425a;
            nVar.getClass();
            if (str.trim().matches("^\\$..GGA.*$")) {
                nVar.f26431f = str;
                nVar.f26434i = Calendar.getInstance();
            }
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @TargetApi(24)
    public final a f26430e = new a();

    /* JADX INFO: compiled from: NmeaClient.java */
    public class a extends GnssStatus.Callback {
        public a() {
        }

        @Override // android.location.GnssStatus.Callback
        public final void onSatelliteStatusChanged(@NonNull GnssStatus gnssStatus) {
            double satelliteCount = gnssStatus.getSatelliteCount();
            n nVar = n.this;
            nVar.f26432g = satelliteCount;
            nVar.f26433h = 0.0d;
            for (int i10 = 0; i10 < nVar.f26432g; i10++) {
                if (gnssStatus.usedInFix(i10)) {
                    nVar.f26433h += 1.0d;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [d2.m] */
    public n(@NonNull Context context, k kVar) {
        this.f26426a = context;
        this.f26428c = kVar;
        this.f26427b = (LocationManager) context.getSystemService("location");
    }

    public final void a(Location location) {
        k kVar;
        if (location == null) {
            return;
        }
        if (location.getExtras() == null) {
            location.setExtras(Bundle.EMPTY);
        }
        location.getExtras().putDouble("geolocator_mslSatelliteCount", this.f26432g);
        location.getExtras().putDouble("geolocator_mslSatellitesUsedInFix", this.f26433h);
        if (this.f26431f == null || (kVar = this.f26428c) == null || !this.f26435j) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, -5);
        Calendar calendar2 = this.f26434i;
        if ((calendar2 == null || !calendar2.before(calendar)) && kVar.f26422d) {
            String[] strArrSplit = this.f26431f.split(",");
            String str = strArrSplit[0];
            if (!this.f26431f.trim().matches("^\\$..GGA.*$") || strArrSplit.length <= 9 || strArrSplit[9].isEmpty()) {
                return;
            }
            double d10 = Double.parseDouble(strArrSplit[9]);
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            location.getExtras().putDouble("geolocator_mslAltitude", d10);
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void b() {
        LocationManager locationManager;
        if (this.f26435j || this.f26428c == null || (locationManager = this.f26427b) == null || this.f26426a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        locationManager.addNmeaListener(this.f26429d, (Handler) null);
        locationManager.registerGnssStatusCallback(this.f26430e, (Handler) null);
        this.f26435j = true;
    }
}
