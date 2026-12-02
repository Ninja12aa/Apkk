package n1;

import B.C0006d;
import N2.u;
import V4.D;
import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;
import f5.w;
import io.sentry.android.core.Z;
import java.security.SecureRandom;
import java.util.ArrayList;
import m1.EnumC1396b;
import m1.InterfaceC1395a;
import t2.AbstractC1711g;
import t2.C1710f;
import t2.InterfaceC1707c;
import u2.C1791A;
import u2.C1792B;
import u2.C1796F;
import u2.C1807f;
import u2.C1811j;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12115a;

    /* renamed from: b, reason: collision with root package name */
    public final c f12116b;

    /* renamed from: c, reason: collision with root package name */
    public final L2.a f12117c;

    /* renamed from: d, reason: collision with root package name */
    public final p f12118d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12119e;

    /* renamed from: f, reason: collision with root package name */
    public final m f12120f;

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC1395a f12121g;

    /* renamed from: h, reason: collision with root package name */
    public q f12122h;

    /* JADX WARN: Type inference failed for: r1v0, types: [t2.g, L2.a] */
    public e(Context context, m mVar) {
        int nextInt;
        this.f12115a = context;
        int i6 = T2.b.f4239a;
        this.f12117c = new AbstractC1711g(context, null, L2.a.f1871k, InterfaceC1707c.f13019V, C1710f.f13021c);
        this.f12120f = mVar;
        this.f12118d = new p(context, mVar);
        synchronized (this) {
            nextInt = new SecureRandom().nextInt(65536);
        }
        this.f12119e = nextInt;
        this.f12116b = new c(this, mVar, context);
    }

    public static LocationRequest g(m mVar) {
        boolean z3;
        float f2;
        long j;
        long j6;
        long j7;
        long j8;
        long j9;
        int i6;
        boolean z4;
        boolean z6;
        int i7;
        boolean z7;
        int i8 = 102;
        boolean z8 = false;
        if (Build.VERSION.SDK_INT < 33) {
            LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
            if (mVar != null) {
                long j10 = mVar.f12139c;
                int i9 = d.f12114a[mVar.f12137a.ordinal()];
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            i7 = 100;
                        } else {
                            i7 = 102;
                        }
                    } else {
                        i7 = 104;
                    }
                } else {
                    i7 = 105;
                }
                T2.i.a(i7);
                locationRequest.f6922H = i7;
                if (j10 >= 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                v.a("intervalMillis must be greater than or equal to 0", z7);
                long j11 = locationRequest.f6924M;
                long j12 = locationRequest.f6923L;
                if (j11 == j12 / 6) {
                    locationRequest.f6924M = j10 / 6;
                }
                if (locationRequest.f6930b0 == j12) {
                    locationRequest.f6930b0 = j10;
                }
                locationRequest.f6923L = j10;
                long j13 = j10 / 2;
                Object[] objArr = {Long.valueOf(j13)};
                if (j13 >= 0) {
                    z8 = true;
                }
                v.b(z8, "illegal fastest interval: %d", objArr);
                locationRequest.f6924M = j13;
                float f6 = (float) mVar.f12138b;
                if (f6 >= 0.0f) {
                    locationRequest.f6928Z = f6;
                    return locationRequest;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(f6).length() + 22);
                sb.append("invalid displacement: ");
                sb.append(f6);
                throw new IllegalArgumentException(sb.toString());
            }
            return locationRequest;
        }
        if (0 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        v.a("intervalMillis must be greater than or equal to 0", z3);
        if (mVar != null) {
            j = mVar.f12139c;
            int i10 = d.f12114a[mVar.f12137a.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        i6 = 100;
                    } else {
                        i6 = 102;
                    }
                } else {
                    i6 = 104;
                }
            } else {
                i6 = 105;
            }
            T2.i.a(i6);
            if (j >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            v.a("intervalMillis must be greater than or equal to 0", z4);
            if (j == -1 || j >= 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            v.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", z6);
            float f7 = (float) mVar.f12138b;
            if (f7 >= 0.0f) {
                z8 = true;
            }
            v.a("minUpdateDistanceMeters must be greater than or equal to 0", z8);
            f2 = f7;
            i8 = i6;
            j7 = -1;
            j6 = j;
        } else {
            f2 = 0.0f;
            j = 0;
            j6 = -1;
            j7 = -1;
        }
        if (j6 == j7) {
            j8 = j;
        } else {
            if (i8 != 105) {
                j6 = Math.min(j6, j);
            }
            j8 = j6;
        }
        long max = Math.max(0L, j);
        if (j7 == j7) {
            j9 = j;
        } else {
            j9 = j7;
        }
        return new LocationRequest(i8, j, j8, max, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, f2, true, j9, 0, 0, false, new WorkSource(null), null);
    }

    @Override // n1.j
    public final boolean a(int i6, int i7) {
        if (i6 == this.f12119e) {
            if (i7 == -1) {
                m mVar = this.f12120f;
                if (mVar == null || this.f12122h == null || this.f12121g == null) {
                    return false;
                }
                h(mVar);
                return true;
            }
            InterfaceC1395a interfaceC1395a = this.f12121g;
            if (interfaceC1395a != null) {
                interfaceC1395a.b(EnumC1396b.locationServicesDisabled);
            }
        }
        return false;
    }

    @Override // n1.j
    public final void b(b bVar) {
        int i6 = T2.b.f4239a;
        AbstractC1711g abstractC1711g = new AbstractC1711g(this.f12115a, null, L2.a.f1871k, InterfaceC1707c.f13019V, C1710f.f13021c);
        T2.c cVar = new T2.c(new ArrayList(), false, false);
        D b6 = D.b();
        b6.f4676c = new A2.f(10, cVar);
        b6.f4675b = 2426;
        abstractC1711g.d(0, b6.a()).h(new Z(18, bVar));
    }

    @Override // n1.j
    public final void d(Activity activity, q qVar, InterfaceC1395a interfaceC1395a) {
        this.f12122h = qVar;
        this.f12121g = interfaceC1395a;
        LocationRequest g6 = g(this.f12120f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(g6);
        T2.c cVar = new T2.c(arrayList, false, false);
        int i6 = T2.b.f4239a;
        AbstractC1711g abstractC1711g = new AbstractC1711g(this.f12115a, null, L2.a.f1871k, InterfaceC1707c.f13019V, C1710f.f13021c);
        D b6 = D.b();
        b6.f4676c = new A2.f(10, cVar);
        b6.f4675b = 2426;
        b3.o d6 = abstractC1711g.d(0, b6.a());
        Z z3 = new Z(19, this);
        d6.getClass();
        d6.b(b3.k.f6234a, z3);
        d6.j(new H.Z(this, activity, interfaceC1395a, 9));
    }

    @Override // n1.j
    public final void e() {
        p pVar = this.f12118d;
        LocationManager locationManager = pVar.f12144b;
        if (pVar.f12145c != null && locationManager != null) {
            locationManager.removeNmeaListener(pVar.f12146d);
            locationManager.unregisterGnssStatusCallback(pVar.f12147e);
            pVar.j = false;
        }
        L2.a aVar = this.f12117c;
        aVar.getClass();
        String simpleName = c.class.getSimpleName();
        c cVar = this.f12116b;
        v.h("Listener must not be null", cVar);
        v.e(simpleName, "Listener type must not be empty");
        aVar.b(new C1811j(simpleName, cVar), 2418).k(J.a.f1506M, u.f2245L);
    }

    @Override // n1.j
    public final void f(w wVar, w wVar2) {
        L2.a aVar = this.f12117c;
        aVar.getClass();
        D b6 = D.b();
        b6.f4676c = io.sentry.hints.j.f9920L;
        b6.f4675b = 2414;
        b3.o d6 = aVar.d(0, b6.a());
        Z z3 = new Z(20, wVar);
        d6.getClass();
        d6.b(b3.k.f6234a, z3);
        d6.j(new Z(21, wVar2));
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, u2.o] */
    public final void h(m mVar) {
        boolean z3;
        LocationRequest g6 = g(mVar);
        this.f12118d.b();
        L2.a aVar = this.f12117c;
        c cVar = this.f12116b;
        Looper mainLooper = Looper.getMainLooper();
        aVar.getClass();
        if (mainLooper == null) {
            mainLooper = Looper.myLooper();
            v.h("invalid null looper", mainLooper);
        }
        String simpleName = c.class.getSimpleName();
        v.h("Listener must not be null", cVar);
        u2.l lVar = new u2.l(mainLooper, cVar, simpleName);
        C0006d c0006d = new C0006d(aVar, lVar);
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(c0006d, 12, g6);
        ?? obj = new Object();
        boolean z4 = true;
        obj.f13543d = true;
        obj.f13540a = bVar;
        obj.f13541b = c0006d;
        obj.f13542c = lVar;
        obj.f13544e = 2436;
        if (obj.f13541b != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        v.a("Must set unregister function", z3);
        if (obj.f13542c == null) {
            z4 = false;
        }
        v.a("Must set holder", z4);
        C1811j c1811j = (C1811j) obj.f13542c.f13538c;
        v.h("Key must not be null", c1811j);
        u2.l lVar2 = obj.f13542c;
        boolean z6 = obj.f13543d;
        int i6 = obj.f13544e;
        C0006d c0006d2 = new C0006d(obj, lVar2, z6, i6);
        io.flutter.plugin.editing.a aVar2 = new io.flutter.plugin.editing.a((u2.o) obj, c1811j);
        v.h("Listener has already been released.", (C1811j) lVar2.f13538c);
        C1807f c1807f = aVar.j;
        c1807f.getClass();
        b3.j jVar = new b3.j();
        c1807f.f(jVar, i6, aVar);
        C1791A c1791a = new C1791A(new C1796F(new C1792B(c0006d2, aVar2), jVar), c1807f.f13528i.get(), aVar);
        I2.e eVar = c1807f.f13532n;
        eVar.sendMessage(eVar.obtainMessage(8, c1791a));
    }
}
