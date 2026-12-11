package E1;

import B.C0010d;
import B.J;
import D.C0102q0;
import D.Y;
import F2.C;
import U2.C0181a;
import U2.C0184d;
import W2.u;
import X2.AbstractC0264j;
import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;
import java.security.SecureRandom;
import java.util.ArrayList;
import k3.AbstractC1499l;
import k3.C1504q;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class e implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1259a;

    /* renamed from: b, reason: collision with root package name */
    public final d f1260b;

    /* renamed from: c, reason: collision with root package name */
    public final C0181a f1261c;

    /* renamed from: d, reason: collision with root package name */
    public final n f1262d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1263e;

    /* renamed from: f, reason: collision with root package name */
    public final j f1264f;

    /* renamed from: g, reason: collision with root package name */
    public D1.a f1265g;

    /* renamed from: h, reason: collision with root package name */
    public o f1266h;

    public e(Context context, j jVar) {
        int nextInt;
        this.f1259a = context;
        int i5 = b3.e.f6364a;
        this.f1261c = new C0181a(context, null, C0181a.f3139k, D2.b.f1195a, D2.f.f1197c);
        this.f1264f = jVar;
        this.f1262d = new n(context, jVar);
        synchronized (this) {
            nextInt = new SecureRandom().nextInt(65536);
        }
        this.f1263e = nextInt;
        this.f1260b = new d(this, jVar, context);
    }

    public static LocationRequest g(j jVar) {
        float f6;
        long j;
        long j6;
        long j7;
        long j8;
        int i5 = 104;
        int i6 = 102;
        if (Build.VERSION.SDK_INT >= 33) {
            C.b(0 >= 0, "intervalMillis must be greater than or equal to 0");
            if (jVar != null) {
                int j9 = AbstractC1781v.j(jVar.f1292a);
                if (j9 == 0) {
                    i5 = 105;
                } else if (j9 != 1) {
                    i5 = j9 != 2 ? 100 : 102;
                }
                b3.m.a(i5);
                j = jVar.f1294c;
                C.b(j >= 0, "intervalMillis must be greater than or equal to 0");
                C.b(j == -1 || j >= 0, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
                float f7 = jVar.f1293b;
                C.b(f7 >= 0.0f, "minUpdateDistanceMeters must be greater than or equal to 0");
                f6 = f7;
                i6 = i5;
                j6 = j;
                j7 = -1;
            } else {
                f6 = 0.0f;
                j = 0;
                j6 = -1;
                j7 = -1;
            }
            if (j6 == j7) {
                j8 = j;
            } else {
                if (i6 != 105) {
                    j6 = Math.min(j6, j);
                }
                j8 = j6;
            }
            return new LocationRequest(i6, j, j8, Math.max(0L, j), Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, f6, true, j7 == j7 ? j : j7, 0, 0, false, new WorkSource(null), null);
        }
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
        if (jVar == null) {
            return locationRequest;
        }
        int j10 = AbstractC1781v.j(jVar.f1292a);
        if (j10 == 0) {
            i5 = 105;
        } else if (j10 != 1) {
            i5 = j10 != 2 ? 100 : 102;
        }
        b3.m.a(i5);
        locationRequest.f7973S = i5;
        long j11 = jVar.f1294c;
        C.b(j11 >= 0, "intervalMillis must be greater than or equal to 0");
        long j12 = locationRequest.f7975U;
        long j13 = locationRequest.f7974T;
        if (j12 == j13 / 6) {
            locationRequest.f7975U = j11 / 6;
        }
        if (locationRequest.f7981a0 == j13) {
            locationRequest.f7981a0 = j11;
        }
        locationRequest.f7974T = j11;
        long j14 = j11 / 2;
        C.c(j14 >= 0, "illegal fastest interval: %d", Long.valueOf(j14));
        locationRequest.f7975U = j14;
        float f8 = jVar.f1293b;
        if (f8 >= 0.0f) {
            locationRequest.f7979Y = f8;
            return locationRequest;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(f8).length() + 22);
        sb.append("invalid displacement: ");
        sb.append(f8);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // E1.h
    public final boolean a(int i5, int i6) {
        if (i5 == this.f1263e) {
            if (i6 == -1) {
                j jVar = this.f1264f;
                if (jVar != null && this.f1266h != null && this.f1265g != null) {
                    h(jVar);
                    return true;
                }
            } else {
                D1.a aVar = this.f1265g;
                if (aVar != null) {
                    aVar.b(3);
                }
            }
        }
        return false;
    }

    @Override // E1.h
    public final void c(b bVar) {
        int i5 = b3.e.f6364a;
        C0181a c0181a = new C0181a(this.f1259a, null, C0181a.f3139k, D2.b.f1195a, D2.f.f1197c);
        b3.f fVar = new b3.f(new ArrayList(), false, false);
        E2.j b2 = E2.j.b();
        b2.f1353d = new C0184d(0, fVar);
        b2.f1352c = 2426;
        c0181a.d(0, b2.a()).c(new J(4, bVar));
    }

    @Override // E1.h
    public final void d(C1.g gVar, C1.g gVar2) {
        C0181a c0181a = this.f1261c;
        c0181a.getClass();
        E2.j b2 = E2.j.b();
        b2.f1353d = u.f3611U;
        b2.f1352c = 2414;
        C1504q d4 = c0181a.d(0, b2.a());
        J j = new J(6, gVar);
        d4.getClass();
        d4.e(AbstractC1499l.f10496a, j);
        d4.n(new J(7, gVar2));
    }

    @Override // E1.h
    public final void e() {
        LocationManager locationManager;
        n nVar = this.f1262d;
        if (nVar.f1302c != null && (locationManager = nVar.f1301b) != null) {
            locationManager.removeNmeaListener(nVar.f1303d);
            locationManager.unregisterGnssStatusCallback(nVar.f1304e);
            nVar.j = false;
        }
        C0181a c0181a = this.f1261c;
        c0181a.getClass();
        c0181a.c(AbstractC0264j.b(this.f1260b, b3.c.class.getSimpleName()), 2418).f(G.b.f1665U, L3.a.f2351U);
    }

    @Override // E1.h
    public final void f(Activity activity, o oVar, D1.a aVar) {
        this.f1266h = oVar;
        this.f1265g = aVar;
        LocationRequest g2 = g(this.f1264f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(g2);
        b3.f fVar = new b3.f(arrayList, false, false);
        int i5 = b3.e.f6364a;
        C0181a c0181a = new C0181a(this.f1259a, null, C0181a.f3139k, D2.b.f1195a, D2.f.f1197c);
        E2.j b2 = E2.j.b();
        b2.f1353d = new C0184d(0, fVar);
        b2.f1352c = 2426;
        C1504q d4 = c0181a.d(0, b2.a());
        J j = new J(5, this);
        d4.getClass();
        d4.e(AbstractC1499l.f10496a, j);
        d4.n(new Y(this, activity, aVar, 1));
    }

    public final void h(j jVar) {
        LocationRequest g2 = g(jVar);
        this.f1262d.b();
        Looper mainLooper = Looper.getMainLooper();
        C0181a c0181a = this.f1261c;
        c0181a.getClass();
        if (mainLooper == null) {
            mainLooper = Looper.myLooper();
            C.i(mainLooper, "invalid null looper");
        }
        C2.k a3 = AbstractC0264j.a(this.f1260b, mainLooper, b3.c.class.getSimpleName());
        C0010d c0010d = new C0010d(c0181a, a3);
        U.g gVar = new U.g(2, c0010d, g2);
        C0102q0 c0102q0 = new C0102q0();
        c0102q0.f1155S = true;
        c0102q0.f1157U = gVar;
        c0102q0.f1158V = c0010d;
        c0102q0.f1159W = a3;
        c0102q0.f1156T = 2436;
        c0181a.b(c0102q0.b());
    }
}
