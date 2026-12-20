package x5;

import aa.g;
import aa.k;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import h4.c;
import h4.f;
import i2.m;
import java.util.ArrayList;
import java.util.List;
import u3.g0;
import u3.q;
import v5.e;

/* loaded from: classes.dex */
public class a implements e {

    /* renamed from: d, reason: collision with root package name */
    public static final C0319a f36127d = new C0319a(null);

    /* renamed from: a, reason: collision with root package name */
    private c f36128a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f36129b;

    /* renamed from: c, reason: collision with root package name */
    private final LocationListener f36130c;

    /* renamed from: x5.a$a, reason: collision with other inner class name */
    public static final class C0319a {
        private C0319a() {
        }

        public /* synthetic */ C0319a(g gVar) {
            this();
        }
    }

    public static final class b implements LocationListener {
        b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            k.f(location, FirebaseAnalytics.Param.LOCATION);
            g0.f34465j.h("SystemLocationManager", "onLocationChanged Location: " + location);
            c cVar = a.this.f36128a;
            if (cVar != null) {
                cVar.onLocationChanged(location);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            k.f(str, "provider");
            g0.f34465j.h("SystemLocationManager", "onProviderDisabled Provider: " + str);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            k.f(str, "provider");
            g0.f34465j.h("SystemLocationManager", "onProviderEnabled Provider: " + str);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
            g0.f34465j.h("SystemLocationManager", "onStatusChanged Provider: " + str + " - Status: " + i10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        this(context, null);
        k.f(context, "context");
    }

    private final String d(boolean z10) {
        int i10 = m.a() == 2 ? 1 : 2;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(i10);
        criteria.setAltitudeRequired(false);
        criteria.setBearingRequired(z10);
        criteria.setCostAllowed(true);
        LocationManager locationManager = this.f36129b;
        List<String> providers = locationManager != null ? locationManager.getProviders(criteria, true) : null;
        if (providers == null) {
            providers = new ArrayList<>();
        }
        LocationManager locationManager2 = this.f36129b;
        String bestProvider = locationManager2 != null ? locationManager2.getBestProvider(criteria, true) : null;
        if (Build.VERSION.SDK_INT >= 31 && k.a(bestProvider, "fused")) {
            if (providers.contains("gps")) {
                return "gps";
            }
            if (providers.contains("network")) {
                return "network";
            }
        }
        return bestProvider;
    }

    private final Location e() {
        LocationManager locationManager;
        q qVar;
        String str;
        LocationManager locationManager2 = this.f36129b;
        Location lastKnownLocation = locationManager2 != null ? locationManager2.getLastKnownLocation("gps") : null;
        LocationManager locationManager3 = this.f36129b;
        Location lastKnownLocation2 = locationManager3 != null ? locationManager3.getLastKnownLocation("network") : null;
        if (lastKnownLocation == null) {
            lastKnownLocation = lastKnownLocation2;
        }
        if (lastKnownLocation != null) {
            qVar = g0.f34465j;
            str = "getLastKnownLocation from GPS_PROVIDER or NETWORK_PROVIDER";
        } else {
            LocationManager locationManager4 = this.f36129b;
            lastKnownLocation = locationManager4 != null ? locationManager4.getLastKnownLocation("passive") : null;
            if (lastKnownLocation == null) {
                String d10 = d(false);
                if (d10 == null || (locationManager = this.f36129b) == null) {
                    return null;
                }
                return locationManager.getLastKnownLocation(d10);
            }
            qVar = g0.f34465j;
            str = "getLastKnownLocation from PASSIVE_PROVIDER";
        }
        qVar.v("SystemLocationManager", str);
        return lastKnownLocation;
    }

    @Override // v5.e
    public void a() {
        Location e10 = e();
        if (e10 != null) {
            this.f36130c.onLocationChanged(e10);
        }
    }

    @Override // v5.e
    public void b(c cVar) {
        k.f(cVar, "newListener");
        this.f36128a = cVar;
    }

    protected final LocationListener f() {
        return this.f36130c;
    }

    public void g() {
        g0.f34465j.h("SystemLocationManager", "removeLocationUpdates using locationManager.");
        LocationManager locationManager = this.f36129b;
        if (locationManager != null) {
            locationManager.removeUpdates(this.f36130c);
        }
    }

    public void h(f fVar) {
        k.f(fVar, "locationRequest");
        String d10 = d(fVar.c());
        if (d10 != null) {
            g0.f34465j.h("SystemLocationManager", "requestLocationUpdates using provider: " + d10);
            LocationManager locationManager = this.f36129b;
            if (locationManager != null) {
                locationManager.requestLocationUpdates(d10, fVar.d(), fVar.h(), this.f36130c);
            }
        }
    }

    public a(Context context, c cVar) {
        k.f(context, "context");
        this.f36128a = cVar;
        this.f36129b = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.f36130c = new b();
    }
}
