package s5;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.analytics.FirebaseAnalytics;
import i4.c0;
import i4.d0;
import i4.e0;
import i4.f0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import u3.g0;
import u3.p;
import u3.q;

/* loaded from: classes.dex */
public class j implements p, h4.c {

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f33850i = {"android.permission.ACCESS_BACKGROUND_LOCATION"};

    /* renamed from: j, reason: collision with root package name */
    private static final String[] f33851j = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    /* renamed from: a, reason: collision with root package name */
    private final Context f33852a;

    /* renamed from: c, reason: collision with root package name */
    private final u3.o f33854c;

    /* renamed from: e, reason: collision with root package name */
    private Location f33856e;

    /* renamed from: f, reason: collision with root package name */
    private final t5.b f33857f;

    /* renamed from: g, reason: collision with root package name */
    private final m f33858g;

    /* renamed from: d, reason: collision with root package name */
    private u3.o f33855d = null;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f33853b = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private y5.a f33859h = new y5.a();

    class a implements a3.l {
        a() {
        }

        @Override // a3.l
        public void c(u3.d dVar) {
            j jVar = j.this;
            jVar.f33856e = jVar.f33854c.b();
            dVar.getLifecycle().u(this);
        }
    }

    public j(Context context) {
        this.f33852a = context;
        this.f33854c = Q(context);
        this.f33857f = t5.b.d(context);
        this.f33858g = m.d(context);
        if (g0.f34478w.b()) {
            g0.f34456a.getLifecycle().q(new a());
        }
    }

    private void L() {
        u3.o oVar;
        u3.o oVar2 = this.f33855d;
        if (oVar2 != null && !oVar2.A()) {
            oVar = this.f33855d;
        } else if (this.f33854c.A()) {
            return;
        } else {
            oVar = this.f33854c;
        }
        oVar.f();
    }

    private boolean M() {
        u3.o oVar = this.f33855d;
        boolean z10 = (oVar != null && oVar.r()) || this.f33854c.r();
        if (!z10) {
            g0.f34465j.c("Device doesn't support Proximity Alerts");
        }
        return z10;
    }

    private boolean N(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u5.a aVar = (u5.a) it.next();
            P(aVar.b(), aVar.c(), aVar.d(), aVar.a());
        }
        u3.o oVar = this.f33855d;
        if (oVar == null) {
            oVar = this.f33854c;
        }
        return oVar.x(this.f33852a);
    }

    private boolean O() {
        if (g0.f34478w.b()) {
            return true;
        }
        g0.f34465j.i("LocationServices", "Requested location without appropriate permissions");
        return false;
    }

    private void P(int i10, Location location, int i11, long j10) {
        g0.f34465j.h("LocationServices", "Add Geofence to check");
        u3.o oVar = this.f33855d;
        if (oVar == null || !oVar.E(i10, location, i11, j10)) {
            this.f33854c.E(i10, location, i11, j10);
        }
    }

    private u3.o Q(Context context) {
        return w5.c.f35451l.a(context) ? new w5.c(context) : new x5.b(context);
    }

    private h4.f R(long j10, int i10, int i11, boolean z10, boolean z11) {
        LocationRequest create = LocationRequest.create();
        create.setInterval(j10);
        create.setFastestInterval(j10);
        if (i10 > 0) {
            create.setSmallestDisplacement(i10);
        }
        g0.f34465j.h("LocationServices", "initLocationRequest minAccuracy: " + i11);
        create.setPriority(n.f33874a.b(i11));
        return new h4.f(create.getExpirationTime(), create.getFastestInterval(), create.getInterval(), create.getMaxWaitTime(), create.getNumUpdates(), create.getPriority(), create.getSmallestDisplacement(), z10, z11);
    }

    private String[] S() {
        return Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.ACCESS_COARSE_LOCATION"} : m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
        if (T()) {
            Y(Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), z10, z11);
        } else {
            Y(Integer.valueOf(i13), Integer.valueOf(i11), Integer.valueOf(i12), z10, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        u3.o oVar = this.f33855d;
        if (oVar == null || !oVar.k()) {
            this.f33854c.k();
        }
    }

    private void Y(Integer num, Integer num2, Integer num3, boolean z10, boolean z11) {
        if (O()) {
            h4.f R = R(num.intValue(), num2.intValue(), num3.intValue(), z10, z11);
            u3.o oVar = this.f33855d;
            if (oVar == null || !oVar.C(this, R)) {
                this.f33854c.C(this, R);
            }
        }
    }

    private void Z(final int i10, final int i11, final boolean z10, final int i12, final int i13, final boolean z11) {
        if (T()) {
            return;
        }
        L();
        g0.f34458c.h(new Runnable() { // from class: s5.g
            @Override // java.lang.Runnable
            public final void run() {
                j.this.W(i12, i13, i10, z11, z10, i11);
            }
        });
    }

    private void a0() {
        u3.o oVar = this.f33855d;
        if (oVar == null || !oVar.p(this.f33852a)) {
            this.f33854c.p(this.f33852a);
        }
    }

    @Override // u3.p
    public String[] B() {
        if (Build.VERSION.SDK_INT < 29) {
            return f33851j;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(f33851j));
        arrayList.addAll(Arrays.asList(f33850i));
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // u3.p
    public void D(boolean z10) {
        boolean e10 = this.f33859h.e();
        if (!e10 || z10) {
            g0.f34458c.h(new Runnable() { // from class: s5.f
                @Override // java.lang.Runnable
                public final void run() {
                    j.this.X();
                }
            });
        }
        if (e10) {
            this.f33859h.i(false);
            this.f33859h.a();
        }
    }

    public boolean T() {
        return this.f33859h.e();
    }

    @Override // u3.p
    public u3.o a() {
        u3.o oVar = this.f33855d;
        return oVar != null ? oVar : this.f33854c;
    }

    @Override // u3.p
    public Location b() {
        return this.f33856e;
    }

    @Override // u3.p
    public boolean c() {
        return e() == 3;
    }

    @Override // u3.p
    public d0 d() {
        return this.f33858g.f();
    }

    @Override // u3.p
    public int e() {
        return i2.d.a(S());
    }

    @Override // u3.p
    public void g(int i10, int i11, int i12, int i13, String str, boolean z10) {
        g0.f34465j.h("LocationServices", "startTracking  minTime " + i11 + " minDistance " + i12);
        g0.f34465j.h("LocationServices", "startTracking  Action " + str + " ActionInterval " + i13);
        q qVar = g0.f34465j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("startTracking  TrackingAccuracy ");
        sb2.append(i10);
        qVar.h("LocationServices", sb2.toString());
        this.f33859h.h(new Date());
        this.f33859h.f(str);
        this.f33859h.g(i13);
        Z(i10, 0, true, i11, i12, z10);
        this.f33859h.i(true);
    }

    @Override // u3.p
    public void h(h4.c cVar) {
        this.f33853b.remove(cVar);
    }

    @Override // u3.p
    public void i(String str, final i4.b bVar) {
        Geocoder geocoder = new Geocoder(this.f33852a, Locale.getDefault());
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                geocoder.getFromLocationName(str, 10, new b(bVar));
            } else {
                final List<Address> fromLocationName = geocoder.getFromLocationName(str, 10);
                new Thread(new Runnable() { // from class: s5.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        i4.b.this.onGeocode(fromLocationName);
                    }
                }).start();
            }
        } catch (IOException e10) {
            g0.f34465j.w(e10);
            bVar.onError(e10.getMessage());
        }
    }

    @Override // u3.p
    public boolean isEnabled() {
        LocationManager locationManager = (LocationManager) this.f33852a.getSystemService(FirebaseAnalytics.Param.LOCATION);
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    @Override // u3.p
    public String[] j() {
        ArrayList arrayList = new ArrayList(Arrays.asList(B()));
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add(g0.f34469n.l());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u3.p
    public f0 l(Date date) {
        f0 c10 = this.f33857f.c();
        f0 f0Var = new f0();
        if (date == null) {
            g0.f34465j.h("LocationServices", "getLocationHistory add location date is null");
        }
        for (int i10 = 0; i10 < c10.size(); i10++) {
            e0 e0Var = (e0) c10.get(i10);
            if (e0Var != null) {
                String p10 = x3.c.p(e0Var);
                if (date == null || e0Var.getTime() > date.getTime()) {
                    f0Var.add(e0Var);
                } else {
                    g0.f34465j.h("LocationServices", "getLocationHistory not add location for time restriction: " + p10);
                }
            }
        }
        return f0Var;
    }

    @Override // u3.p
    public String[] m() {
        return f33851j;
    }

    @Override // u3.p
    public void n() {
        this.f33857f.b();
    }

    @Override // u3.p
    public boolean o(d0 d0Var) {
        if (M()) {
            return N(this.f33858g.j(d0Var));
        }
        return false;
    }

    @Override // h4.c
    public void onLocationChanged(Location location) {
        if (location != null) {
            g0.f34465j.h("LocationServices", "onLocationChanged - Location: " + location.toString());
            this.f33856e = location;
            Iterator it = new ArrayList(this.f33853b).iterator();
            while (it.hasNext()) {
                ((h4.c) it.next()).onLocationChanged(location);
            }
            if (this.f33859h.e()) {
                g0.f34465j.h("LocationServices", "onLocationChanged - Add location to tracking : " + location.toString());
                this.f33857f.a(location);
                String b10 = this.f33859h.b();
                int c10 = this.f33859h.c();
                if (g0.f34473r.i(b10)) {
                    g0.f34465j.h("LocationServices", "has an action an new location");
                    long a10 = n.f33874a.a(this.f33859h.d().getTime(), new Date().getTime());
                    g0.f34465j.h("LocationServices", "dif in seconds " + a10);
                    if (a10 > c10) {
                        g0.f34465j.h("LocationServices", "time elapsed , raise new action " + b10);
                        g0.f34469n.g(this.f33852a, b10, "", null);
                        g0.f34465j.h("LocationServices", "reset last location action time");
                        this.f33859h.h(new Date());
                    }
                }
            }
        }
    }

    @Override // u3.p
    public void q() {
        if (M()) {
            N(this.f33858g.g());
        }
    }

    @Override // u3.p
    public void s(h4.c cVar) {
        this.f33853b.add(cVar);
    }

    @Override // u3.p
    public void t(int i10) {
        this.f33858g.h(i10);
    }

    @Override // u3.p
    public void u(Location location, final i4.b bVar) {
        Geocoder geocoder = new Geocoder(this.f33852a, Locale.getDefault());
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 10, new b(bVar));
            } else {
                final List<Address> fromLocation = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 10);
                new Thread(new Runnable() { // from class: s5.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        i4.b.this.onGeocode(fromLocation);
                    }
                }).start();
            }
        } catch (IOException e10) {
            g0.f34465j.w(e10);
            bVar.onError(e10.getMessage());
        }
    }

    @Override // u3.p
    public void v() {
        this.f33858g.a();
        a0();
    }

    @Override // u3.p
    public c0 w() {
        return this.f33858g.c();
    }

    @Override // u3.p
    public void z(int i10, int i11, boolean z10) {
        Z(i10, i11, z10, 5, 20, false);
    }
}
