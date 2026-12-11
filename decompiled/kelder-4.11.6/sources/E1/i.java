package E1;

import Y2.AbstractC0456k0;
import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import r0.AbstractC1691a;
import r0.C1692b;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class i implements h, LocationListener {

    /* renamed from: a, reason: collision with root package name */
    public final LocationManager f1283a;

    /* renamed from: b, reason: collision with root package name */
    public final n f1284b;

    /* renamed from: c, reason: collision with root package name */
    public final j f1285c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f1286d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1287e = false;

    /* renamed from: f, reason: collision with root package name */
    public Location f1288f;

    /* renamed from: g, reason: collision with root package name */
    public String f1289g;

    /* renamed from: h, reason: collision with root package name */
    public o f1290h;

    /* renamed from: i, reason: collision with root package name */
    public D1.a f1291i;

    public i(Context context, j jVar) {
        this.f1283a = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.f1285c = jVar;
        this.f1286d = context;
        this.f1284b = new n(context, jVar);
    }

    public static boolean g(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z2 = time > 120000;
        boolean z6 = time < -120000;
        boolean z7 = time > 0;
        if (z2) {
            return true;
        }
        if (z6) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z8 = accuracy > 0.0f;
        boolean z9 = accuracy < 0.0f;
        boolean z10 = accuracy > 200.0f;
        boolean equals = location.getProvider() != null ? location.getProvider().equals(location2.getProvider()) : false;
        if (z9) {
            return true;
        }
        if (!z7 || z8) {
            return z7 && !z10 && equals;
        }
        return true;
    }

    @Override // E1.h
    public final boolean a(int i5, int i6) {
        return false;
    }

    @Override // E1.h
    public final void c(b bVar) {
        if (this.f1283a == null) {
            bVar.f1247a.success(Boolean.FALSE);
        } else {
            bVar.f1247a.success(Boolean.valueOf(h.b(this.f1286d)));
        }
    }

    @Override // E1.h
    public final void d(C1.g gVar, C1.g gVar2) {
        LocationManager locationManager = this.f1283a;
        Iterator<String> it = locationManager.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && g(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        gVar.a(location);
    }

    @Override // E1.h
    public final void e() {
        LocationManager locationManager;
        this.f1287e = false;
        n nVar = this.f1284b;
        if (nVar.f1302c != null && (locationManager = nVar.f1301b) != null) {
            locationManager.removeNmeaListener(nVar.f1303d);
            locationManager.unregisterGnssStatusCallback(nVar.f1304e);
            nVar.j = false;
        }
        this.f1283a.removeUpdates(this);
    }

    @Override // E1.h
    public final void f(Activity activity, o oVar, D1.a aVar) {
        long j;
        float f6;
        long j6;
        int i5;
        String str;
        int i6;
        if (!h.b(this.f1286d)) {
            aVar.b(3);
            return;
        }
        this.f1290h = oVar;
        this.f1291i = aVar;
        int i7 = 5;
        j jVar = this.f1285c;
        if (jVar != null) {
            float f7 = jVar.f1293b;
            int i8 = jVar.f1292a;
            long j7 = i8 == 1 ? Long.MAX_VALUE : jVar.f1294c;
            int j8 = AbstractC1781v.j(i8);
            if (j8 == 0 || j8 == 1) {
                j = Long.MAX_VALUE;
                i6 = 104;
            } else {
                j = Long.MAX_VALUE;
                i6 = (j8 == 3 || j8 == 4 || j8 == 5) ? 100 : 102;
            }
            f6 = f7;
            long j9 = j7;
            i5 = i6;
            i7 = i8;
            j6 = j9;
        } else {
            j = Long.MAX_VALUE;
            f6 = 0.0f;
            j6 = 0;
            i5 = 102;
        }
        List<String> providers = this.f1283a.getProviders(true);
        if (i7 == 1) {
            str = "passive";
        } else {
            str = "fused";
            if (!providers.contains("fused") || Build.VERSION.SDK_INT < 31) {
                str = "gps";
                if (!providers.contains("gps")) {
                    str = "network";
                    if (!providers.contains("network")) {
                        str = !providers.isEmpty() ? providers.get(0) : null;
                    }
                }
            }
        }
        this.f1289g = str;
        if (str == null) {
            aVar.b(3);
            return;
        }
        v0.e.e(j6, "intervalMillis");
        if (f6 < 0.0f) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", "minUpdateDistanceMeters", Float.valueOf(0.0f), Float.valueOf(Float.MAX_VALUE)));
        }
        if (f6 > Float.MAX_VALUE) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", "minUpdateDistanceMeters", Float.valueOf(0.0f), Float.valueOf(Float.MAX_VALUE)));
        }
        v0.e.e(j6, "minUpdateIntervalMillis");
        boolean z2 = i5 == 104 || i5 == 102 || i5 == 100;
        Object[] objArr = {Integer.valueOf(i5)};
        if (!z2) {
            throw new IllegalArgumentException(String.format("quality must be a defined QUALITY constant, not %d", objArr));
        }
        v0.e.g((j6 == j && j6 == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
        C1692b c1692b = new C1692b(j6, i5, Math.min(j6, j6), f6);
        this.f1287e = true;
        this.f1284b.b();
        String str2 = this.f1289g;
        Looper mainLooper = Looper.getMainLooper();
        int i9 = AbstractC1691a.f11588a;
        int i10 = Build.VERSION.SDK_INT;
        LocationManager locationManager = this.f1283a;
        if (i10 >= 31) {
            E.a.d(locationManager, str2, E.a.g(c1692b), new G.h(new Handler(mainLooper)), this);
            return;
        }
        try {
            if (AbstractC0456k0.f4770a == null) {
                AbstractC0456k0.f4770a = Class.forName("android.location.LocationRequest");
            }
            if (AbstractC0456k0.f4771b == null) {
                Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", AbstractC0456k0.f4770a, LocationListener.class, Looper.class);
                AbstractC0456k0.f4771b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            LocationRequest a3 = c1692b.a(str2);
            if (a3 != null) {
                AbstractC0456k0.f4771b.invoke(locationManager, a3, this, mainLooper);
                return;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
        }
        locationManager.requestLocationUpdates(str2, c1692b.f11590b, c1692b.f11592d, this, mainLooper);
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(List list) {
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            onLocationChanged((Location) list.get(i5));
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        if (str.equals(this.f1289g)) {
            if (this.f1287e) {
                this.f1283a.removeUpdates(this);
            }
            D1.a aVar = this.f1291i;
            if (aVar != null) {
                aVar.b(3);
            }
            this.f1289g = null;
        }
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i5, Bundle bundle) {
        if (i5 != 2 && i5 == 0) {
            onProviderDisabled(str);
        }
    }

    @Override // android.location.LocationListener
    public final synchronized void onLocationChanged(Location location) {
        if (g(location, this.f1288f)) {
            this.f1288f = location;
            if (this.f1290h != null) {
                this.f1284b.a(location);
                this.f1290h.a(this.f1288f);
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onFlushComplete(int i5) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }
}
