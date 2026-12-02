package n1;

import O2.L6;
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
import c0.AbstractC0748G;
import f5.w;
import i0.AbstractC1041a;
import i0.C1042b;
import j0.ExecutorC1354b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import m0.AbstractC1394c;
import m1.EnumC1396b;
import m1.InterfaceC1395a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements j, LocationListener {

    /* renamed from: a, reason: collision with root package name */
    public final LocationManager f12128a;

    /* renamed from: b, reason: collision with root package name */
    public final p f12129b;

    /* renamed from: c, reason: collision with root package name */
    public final m f12130c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f12131d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12132e = false;

    /* renamed from: f, reason: collision with root package name */
    public Location f12133f;

    /* renamed from: g, reason: collision with root package name */
    public String f12134g;

    /* renamed from: h, reason: collision with root package name */
    public q f12135h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC1395a f12136i;

    public l(Context context, m mVar) {
        this.f12128a = (LocationManager) context.getSystemService("location");
        this.f12130c = mVar;
        this.f12131d = context;
        this.f12129b = new p(context, mVar);
    }

    public static boolean g(Location location, Location location2) {
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        if (time > 120000) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (time < -120000) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (time > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z3) {
            return true;
        }
        if (z4) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        if (accuracy > 0.0f) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (accuracy < 0.0f) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (accuracy > 200.0f) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (location.getProvider() != null) {
            z10 = location.getProvider().equals(location2.getProvider());
        } else {
            z10 = false;
        }
        if (z8) {
            return true;
        }
        if (z6 && !z7) {
            return true;
        }
        if (z6 && !z9 && z10) {
            return true;
        }
        return false;
    }

    @Override // n1.j
    public final boolean a(int i6, int i7) {
        return false;
    }

    @Override // n1.j
    public final void b(b bVar) {
        io.flutter.plugin.common.a aVar = bVar.f12110a;
        if (this.f12128a == null) {
            aVar.a(Boolean.FALSE);
        } else {
            aVar.a(Boolean.valueOf(j.c(this.f12131d)));
        }
    }

    @Override // n1.j
    public final void d(Activity activity, q qVar, InterfaceC1395a interfaceC1395a) {
        long j;
        float f2;
        int i6;
        String str;
        boolean z3;
        boolean z4;
        long j6;
        int i7;
        if (!j.c(this.f12131d)) {
            interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
            return;
        }
        this.f12135h = qVar;
        this.f12136i = interfaceC1395a;
        g gVar = g.best;
        m mVar = this.f12130c;
        if (mVar != null) {
            float f6 = (float) mVar.f12138b;
            g gVar2 = mVar.f12137a;
            if (gVar2 == g.lowest) {
                j6 = Long.MAX_VALUE;
            } else {
                j6 = mVar.f12139c;
            }
            int i8 = k.f12127a[gVar2.ordinal()];
            if (i8 != 1 && i8 != 2) {
                if (i8 != 3 && i8 != 4 && i8 != 5) {
                    i7 = 102;
                } else {
                    i7 = 100;
                }
            } else {
                i7 = 104;
            }
            f2 = f6;
            gVar = gVar2;
            j = j6;
            i6 = i7;
        } else {
            j = 0;
            f2 = 0.0f;
            i6 = 102;
        }
        List<String> providers = this.f12128a.getProviders(true);
        if (gVar == g.lowest) {
            str = "passive";
        } else {
            str = "fused";
            if (!providers.contains("fused") || Build.VERSION.SDK_INT < 31) {
                str = "gps";
                if (!providers.contains("gps")) {
                    str = "network";
                    if (!providers.contains("network")) {
                        if (!providers.isEmpty()) {
                            str = providers.get(0);
                        } else {
                            str = null;
                        }
                    }
                }
            }
        }
        this.f12134g = str;
        if (str == null) {
            interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
            return;
        }
        AbstractC1394c.d("intervalMillis", j);
        Float valueOf = Float.valueOf(0.0f);
        Float valueOf2 = Float.valueOf(Float.MAX_VALUE);
        if (f2 >= 0.0f) {
            if (f2 <= Float.MAX_VALUE) {
                AbstractC1394c.d("minUpdateIntervalMillis", j);
                if (i6 != 104 && i6 != 102 && i6 != 100) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                Object[] objArr = {Integer.valueOf(i6)};
                if (z3) {
                    if (j == Long.MAX_VALUE && j == -1) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    AbstractC1394c.f("passive location requests must have an explicit minimum update interval", z4);
                    C1042b c1042b = new C1042b(j, i6, Math.min(j, j), f2);
                    this.f12132e = true;
                    this.f12129b.b();
                    String str2 = this.f12134g;
                    Looper mainLooper = Looper.getMainLooper();
                    int i9 = AbstractC1041a.f7702a;
                    int i10 = Build.VERSION.SDK_INT;
                    LocationManager locationManager = this.f12128a;
                    if (i10 >= 31) {
                        AbstractC0748G.c(locationManager, str2, AbstractC0748G.e(c1042b), new ExecutorC1354b(new Handler(mainLooper), 0), this);
                        return;
                    }
                    try {
                        if (L6.f2480a == null) {
                            L6.f2480a = Class.forName("android.location.LocationRequest");
                        }
                        if (L6.f2481b == null) {
                            Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", L6.f2480a, LocationListener.class, Looper.class);
                            L6.f2481b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        }
                        LocationRequest a6 = c1042b.a(str2);
                        if (a6 != null) {
                            L6.f2481b.invoke(locationManager, a6, this, mainLooper);
                            return;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                    }
                    locationManager.requestLocationUpdates(str2, c1042b.f7704b, c1042b.f7706d, this, mainLooper);
                    return;
                }
                throw new IllegalArgumentException(String.format("quality must be a defined QUALITY constant, not %d", objArr));
            }
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", "minUpdateDistanceMeters", valueOf, valueOf2));
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", "minUpdateDistanceMeters", valueOf, valueOf2));
    }

    @Override // n1.j
    public final void e() {
        this.f12132e = false;
        p pVar = this.f12129b;
        LocationManager locationManager = pVar.f12144b;
        if (pVar.f12145c != null && locationManager != null) {
            locationManager.removeNmeaListener(pVar.f12146d);
            locationManager.unregisterGnssStatusCallback(pVar.f12147e);
            pVar.j = false;
        }
        this.f12128a.removeUpdates(this);
    }

    @Override // n1.j
    public final void f(w wVar, w wVar2) {
        LocationManager locationManager = this.f12128a;
        Iterator<String> it = locationManager.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && g(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        wVar.a(location);
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(List list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            onLocationChanged((Location) list.get(i6));
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        if (str.equals(this.f12134g)) {
            if (this.f12132e) {
                this.f12128a.removeUpdates(this);
            }
            InterfaceC1395a interfaceC1395a = this.f12136i;
            if (interfaceC1395a != null) {
                interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
            }
            this.f12134g = null;
        }
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i6, Bundle bundle) {
        if (i6 != 2 && i6 == 0) {
            onProviderDisabled(str);
        }
    }

    @Override // android.location.LocationListener
    public final synchronized void onLocationChanged(Location location) {
        if (g(location, this.f12133f)) {
            this.f12133f = location;
            if (this.f12135h != null) {
                this.f12129b.a(location);
                this.f12135h.a(this.f12133f);
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onFlushComplete(int i6) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }
}
