package p050d2;

import B.q;
import D0.f;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.LocationAccuracy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import p018b2.e;
import p381y0.b;
import p381y0.c;
import p381y0.d;

/* JADX INFO: compiled from: LocationManagerClient.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements h, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationManager f26409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f26410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f26411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f26412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26413e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Location f26414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f26415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f26416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p034c2.a f26417i;

    /* JADX INFO: compiled from: LocationManagerClient.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26418a;

        static {
            int[] iArr = new int[LocationAccuracy.values().length];
            f26418a = iArr;
            try {
                iArr[LocationAccuracy.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26418a[LocationAccuracy.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26418a[LocationAccuracy.high.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26418a[LocationAccuracy.best.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26418a[LocationAccuracy.bestForNavigation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26418a[LocationAccuracy.medium.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public i(@NonNull Context context, k kVar) {
        this.f26409a = (LocationManager) context.getSystemService("location");
        this.f26411c = kVar;
        this.f26412d = context;
        this.f26410b = new n(context, kVar);
    }

    public static boolean g(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z10 = time > 120000;
        boolean z11 = time < -120000;
        boolean z12 = time > 0;
        if (z10) {
            return true;
        }
        if (z11) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z13 = accuracy > 0.0f;
        boolean z14 = accuracy < 0.0f;
        boolean z15 = accuracy > 200.0f;
        boolean zEquals = location.getProvider() != null ? location.getProvider().equals(location2.getProvider()) : false;
        if (z14) {
            return true;
        }
        if (!z12 || z13) {
            return z12 && !z15 && zEquals;
        }
        return true;
    }

    @Override // p050d2.h
    public final void b(q qVar, e eVar) {
        LocationManager locationManager = this.f26409a;
        Iterator<String> it = locationManager.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && g(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        qVar.c(location);
    }

    @Override // p050d2.h
    public final boolean c(int i10, int i11) {
        return false;
    }

    @Override // p050d2.h
    public final void d(c cVar) {
        if (this.f26409a == null) {
            cVar.f26385a.success(Boolean.FALSE);
        } else {
            cVar.f26385a.success(Boolean.valueOf(h.a(this.f26412d)));
        }
    }

    @Override // p050d2.h
    @SuppressLint({"MissingPermission"})
    public final void e() {
        LocationManager locationManager;
        this.f26413e = false;
        n nVar = this.f26410b;
        if (nVar.f26428c != null && (locationManager = nVar.f26427b) != null) {
            locationManager.removeNmeaListener(nVar.f26429d);
            locationManager.unregisterGnssStatusCallback(nVar.f26430e);
            nVar.f26435j = false;
        }
        this.f26409a.removeUpdates(this);
    }

    @Override // p050d2.h
    @SuppressLint({"MissingPermission"})
    public final void f(Activity activity, o oVar, p034c2.a aVar) {
        int i10;
        long j10;
        float f10;
        String str;
        if (!h.a(this.f26412d)) {
            aVar.b(ErrorCodes.locationServicesDisabled);
            return;
        }
        this.f26416h = oVar;
        this.f26417i = aVar;
        LocationAccuracy locationAccuracy = LocationAccuracy.best;
        k kVar = this.f26411c;
        if (kVar != null) {
            float f11 = kVar.f26420b;
            LocationAccuracy locationAccuracy2 = LocationAccuracy.lowest;
            LocationAccuracy locationAccuracy3 = kVar.f26419a;
            long j11 = locationAccuracy3 == locationAccuracy2 ? Long.MAX_VALUE : kVar.f26421c;
            int i11 = a.f26418a[locationAccuracy3.ordinal()];
            if (i11 == 1 || i11 == 2) {
                i10 = 104;
            } else {
                i10 = (i11 == 3 || i11 == 4 || i11 == 5) ? 100 : 102;
            }
            long j12 = j11;
            f10 = f11;
            locationAccuracy = locationAccuracy3;
            j10 = j12;
        } else {
            i10 = 102;
            j10 = 0;
            f10 = 0.0f;
        }
        List<String> providers = this.f26409a.getProviders(true);
        if (locationAccuracy == LocationAccuracy.lowest) {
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
        this.f26415g = str;
        if (str == null) {
            aVar.b(ErrorCodes.locationServicesDisabled);
            return;
        }
        d.c cVar = new d.c(j10);
        cVar.f37661f = f10;
        if (f10 < 0.0f) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", "minUpdateDistanceMeters", Float.valueOf(0.0f), Float.valueOf(Float.MAX_VALUE)));
        }
        if (f10 > Float.MAX_VALUE) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", "minUpdateDistanceMeters", Float.valueOf(0.0f), Float.valueOf(Float.MAX_VALUE)));
        }
        cVar.f37661f = f10;
        f.d(j10, "minUpdateIntervalMillis");
        cVar.f37660e = j10;
        boolean z10 = i10 == 104 || i10 == 102 || i10 == 100;
        Object[] objArr = {Integer.valueOf(i10)};
        if (!z10) {
            throw new IllegalArgumentException(String.format("quality must be a defined QUALITY constant, not %d", objArr));
        }
        cVar.f37657b = i10;
        f.g("passive location requests must have an explicit minimum update interval", (cVar.f37656a == Long.MAX_VALUE && cVar.f37660e == -1) ? false : true);
        long j13 = cVar.f37656a;
        d dVar = new d(j13, cVar.f37657b, cVar.f37658c, cVar.f37659d, Math.min(cVar.f37660e, j13), cVar.f37661f, cVar.f37662g);
        this.f26413e = true;
        this.f26410b.b();
        String str2 = this.f26415g;
        Looper mainLooper = Looper.getMainLooper();
        WeakHashMap<c.C0499c, WeakReference<c.d>> weakHashMap = c.f37636a;
        int i12 = Build.VERSION.SDK_INT;
        LocationManager locationManager = this.f26409a;
        if (i12 >= 31) {
            c.b.c(locationManager, str2, d.b.a(dVar), new A0.f(new Handler(mainLooper)), this);
        } else {
            if (c.a.a(locationManager, str2, dVar, this, mainLooper)) {
                return;
            }
            locationManager.requestLocationUpdates(str2, dVar.f37644b, dVar.f37648f, this, mainLooper);
        }
    }

    @Override // android.location.LocationListener
    public final synchronized void onLocationChanged(Location location) {
        if (g(location, this.f26414f)) {
            this.f26414f = location;
            if (this.f26416h != null) {
                this.f26410b.a(location);
                this.f26416h.c(this.f26414f);
            }
        }
    }

    @Override // p381y0.b, android.location.LocationListener
    @SuppressLint({"MissingPermission"})
    public final void onProviderDisabled(String str) {
        if (str.equals(this.f26415g)) {
            if (this.f26413e) {
                this.f26409a.removeUpdates(this);
            }
            p034c2.a aVar = this.f26417i;
            if (aVar != null) {
                aVar.b(ErrorCodes.locationServicesDisabled);
            }
            this.f26415g = null;
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(@NonNull String str) {
    }

    @Override // p381y0.b, android.location.LocationListener
    @TargetApi(28)
    public final void onStatusChanged(@NonNull String str, int i10, Bundle bundle) {
        if (i10 != 2 && i10 == 0) {
            onProviderDisabled(str);
        }
    }
}
