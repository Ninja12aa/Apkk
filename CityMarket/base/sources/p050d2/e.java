package p050d2;

import B.q;
import K6.C;
import N5.g;
import N5.i;
import N5.j;
import N5.x;
import W5.C1246k;
import W5.C1247l;
import W5.K;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.LocationAccuracy;
import com.google.android.gms.internal.identity.B;
import com.google.android.gms.internal.identity.C1537m;
import com.google.android.gms.internal.identity.C1538n;
import com.google.android.gms.internal.identity.C1541q;
import com.google.android.gms.internal.identity.C1543t;
import com.google.android.gms.internal.identity.ExecutorC1544v;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p243p5.a;
import p259q5.AbstractC3218t;
import p259q5.C3201k;
import p259q5.C3203l;
import p259q5.C3211p;
import p259q5.InterfaceC3213q;
import p275r5.C3247p;

/* JADX INFO: compiled from: FusedLocationClient.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f26395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1538n f26396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f26397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f26399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p034c2.a f26400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f26401h;

    /* JADX INFO: compiled from: FusedLocationClient.java */
    public class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f26402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f26403b;

        public a(k kVar, Context context) {
            this.f26402a = kVar;
            this.f26403b = context;
        }

        @Override // N5.g
        public final synchronized void a(@NonNull LocationAvailability locationAvailability) {
            p034c2.a aVar;
            if (!(locationAvailability.f19385d < 1000)) {
                e eVar = e.this;
                Context context = this.f26403b;
                eVar.getClass();
                if (!h.a(context) && (aVar = e.this.f26400g) != null) {
                    aVar.b(ErrorCodes.locationServicesDisabled);
                }
            }
        }

        @Override // N5.g
        public final synchronized void b(@NonNull LocationResult locationResult) {
            if (e.this.f26401h == null) {
                Log.e("FlutterGeolocator", "LocationCallback was called with empty locationResult or no positionChangedCallback was registered.");
                e eVar = e.this;
                C1538n c1538n = eVar.f26396c;
                a aVar = eVar.f26395b;
                c1538n.getClass();
                c1538n.g(C3203l.b(aVar, g.class.getSimpleName()), 2418).g(ExecutorC1544v.f17259a, C1541q.f17255a);
                p034c2.a aVar2 = e.this.f26400g;
                if (aVar2 != null) {
                    aVar2.b(ErrorCodes.errorWhileAcquiringPosition);
                }
                return;
            }
            List list = locationResult.f19416a;
            int size = list.size();
            Location location = size == 0 ? null : (Location) list.get(size - 1);
            if (location == null) {
                return;
            }
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            if (this.f26402a != null) {
                location.getExtras().putBoolean("geolocator_use_mslAltitude", this.f26402a.f26422d);
            }
            e.this.f26397d.a(location);
            e.this.f26401h.c(location);
        }
    }

    /* JADX INFO: compiled from: FusedLocationClient.java */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26405a;

        static {
            int[] iArr = new int[LocationAccuracy.values().length];
            f26405a = iArr;
            try {
                iArr[LocationAccuracy.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26405a[LocationAccuracy.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26405a[LocationAccuracy.medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e(@NonNull Context context, k kVar) {
        int iNextInt;
        this.f26394a = context;
        p243p5.a<p5.a.d.c> aVar = i.f5034a;
        this.f26396c = new C1538n(context);
        this.f26399f = kVar;
        this.f26397d = new n(context, kVar);
        synchronized (this) {
            iNextInt = new SecureRandom().nextInt(65536);
        }
        this.f26398e = iNextInt;
        this.f26395b = new a(kVar, context);
    }

    public static LocationRequest g(k kVar) {
        int i10 = 105;
        boolean z10 = true;
        if (Build.VERSION.SDK_INT >= 33) {
            LocationRequest.a aVar = new LocationRequest.a(0L);
            if (kVar != null) {
                int i11 = b.f26405a[kVar.f26419a.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        i10 = i11 != 3 ? 100 : 102;
                    } else {
                        i10 = 104;
                    }
                }
                C.f(i10);
                aVar.f19401a = i10;
                long j10 = kVar.f26421c;
                aVar.c(j10);
                if (j10 != -1 && j10 < 0) {
                    z10 = false;
                }
                C3247p.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", z10);
                aVar.f19403c = j10;
                aVar.e(kVar.f26420b);
            }
            return aVar.a();
        }
        LocationRequest locationRequestT = LocationRequest.t();
        if (kVar != null) {
            int i12 = b.f26405a[kVar.f26419a.ordinal()];
            if (i12 != 1) {
                if (i12 != 2) {
                    i10 = i12 != 3 ? 100 : 102;
                } else {
                    i10 = 104;
                }
            }
            C.f(i10);
            locationRequestT.f19387a = i10;
            long j11 = kVar.f26421c;
            locationRequestT.y(j11);
            locationRequestT.x(j11 / 2);
            float f10 = kVar.f26420b;
            if (f10 < 0.0f) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(f10).length() + 22);
                sb2.append("invalid displacement: ");
                sb2.append(f10);
                throw new IllegalArgumentException(sb2.toString());
            }
            locationRequestT.f19393g = f10;
        }
        return locationRequestT;
    }

    @Override // p050d2.h
    @SuppressLint({"MissingPermission"})
    public final void b(q qVar, p018b2.e eVar) {
        K kB = this.f26396c.b();
        I9.a aVar = new I9.a(qVar, 13);
        kB.getClass();
        kB.f(C1247l.f8921a, aVar);
        kB.c(new q(eVar, 24));
    }

    @Override // p050d2.h
    public final boolean c(int i10, int i11) {
        if (i10 == this.f26398e) {
            if (i11 == -1) {
                k kVar = this.f26399f;
                if (kVar == null || this.f26401h == null || this.f26400g == null) {
                    return false;
                }
                h(kVar);
                return true;
            }
            p034c2.a aVar = this.f26400g;
            if (aVar != null) {
                aVar.b(ErrorCodes.locationServicesDisabled);
            }
        }
        return false;
    }

    @Override // p050d2.h
    public final void d(c cVar) {
        p243p5.a<p5.a.d.c> aVar = i.f5034a;
        B b10 = new B(this.f26394a);
        j jVar = new j(new j.a().f5039a, false, false);
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new com.google.android.gms.internal.identity.C(jVar);
        aVarA.f35178d = 2426;
        b10.h(0, aVarA.a()).addOnCompleteListener(new I9.a(cVar, 12));
    }

    @Override // p050d2.h
    public final void e() {
        LocationManager locationManager;
        n nVar = this.f26397d;
        if (nVar.f26428c != null && (locationManager = nVar.f26427b) != null) {
            locationManager.removeNmeaListener(nVar.f26429d);
            locationManager.unregisterGnssStatusCallback(nVar.f26430e);
            nVar.f26435j = false;
        }
        a aVar = this.f26395b;
        C1538n c1538n = this.f26396c;
        c1538n.getClass();
        c1538n.g(C3203l.b(aVar, g.class.getSimpleName()), 2418).g(ExecutorC1544v.f17259a, C1541q.f17255a);
    }

    @Override // p050d2.h
    @SuppressLint({"MissingPermission"})
    public final void f(Activity activity, @NonNull o oVar, @NonNull p034c2.a aVar) {
        this.f26401h = oVar;
        this.f26400g = aVar;
        LocationRequest locationRequestG = g(this.f26399f);
        ArrayList arrayList = new j.a().f5039a;
        arrayList.add(locationRequestG);
        j jVar = new j(arrayList, false, false);
        p243p5.a<p5.a.d.c> aVar2 = i.f5034a;
        B b10 = new B(this.f26394a);
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new com.google.android.gms.internal.identity.C(jVar);
        aVarA.f35178d = 2426;
        K kH = b10.h(0, aVarA.a());
        q qVar = new q(this, 23);
        kH.getClass();
        kH.f(C1247l.f8921a, qVar);
        kH.c(new X.e(this, activity, aVar));
    }

    @SuppressLint({"MissingPermission"})
    public final void h(k kVar) {
        final LocationRequest locationRequestG = g(kVar);
        this.f26397d.b();
        a aVar = this.f26395b;
        Looper mainLooper = Looper.getMainLooper();
        C1538n c1538n = this.f26396c;
        c1538n.getClass();
        if (mainLooper == null) {
            mainLooper = Looper.myLooper();
            C3247p.i(mainLooper, "invalid null looper");
        }
        C3201k c3201kA = C3203l.a(mainLooper, aVar, g.class.getSimpleName());
        final C1537m c1537m = new C1537m(c1538n, c3201kA, C1543t.f17258a);
        InterfaceC3213q interfaceC3213q = new InterfaceC3213q() { // from class: com.google.android.gms.internal.location.p
            @Override // p259q5.InterfaceC3213q
            public final void b(a.b bVar, C1246k c1246k) {
                O o10;
                T t10 = (T) bVar;
                a.g gVar = C1538n.f17248k;
                C1537m c1537m2 = c1537m;
                LocationRequest locationRequest = locationRequestG;
                t10.getClass();
                C3201k c3201kZza = c1537m2.zza();
                C3201k.a aVar2 = c3201kZza.f35130b;
                Objects.requireNonNull(aVar2);
                boolean zG = t10.G(x.f5055b);
                synchronized (t10.f17192H) {
                    try {
                        O o11 = (O) t10.f17192H.get(aVar2);
                        if (o11 == null || zG) {
                            O o12 = new O(c1537m2);
                            t10.f17192H.put(aVar2, o12);
                            o10 = o12;
                        } else {
                            o11.f17187f.a(c3201kZza);
                            o10 = o11;
                            o11 = null;
                        }
                        if (zG) {
                            ((w0) t10.y()).i1(new V(2, o11 == null ? null : o11, o10, null, aVar2.a()), locationRequest, new G(null, c1246k));
                        } else {
                            ((w0) t10.y()).a2(new Z(1, new X(locationRequest, null, false, false, false, false, null, Long.MAX_VALUE), null, o10, null, new D(c1246k, o10), aVar2.a()));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        C3211p.a aVar2 = new C3211p.a(null);
        aVar2.f35155a = interfaceC3213q;
        aVar2.f35156b = c1537m;
        aVar2.f35158d = c3201kA;
        aVar2.f35161g = 2436;
        c1538n.f(aVar2.a());
    }
}
