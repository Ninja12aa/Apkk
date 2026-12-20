package s5;

import android.content.Context;
import android.location.Location;
import i4.c0;
import i4.d0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
class m {

    /* renamed from: c, reason: collision with root package name */
    private static m f33871c;

    /* renamed from: a, reason: collision with root package name */
    private t5.a f33872a;

    /* renamed from: b, reason: collision with root package name */
    private c0 f33873b = null;

    private m() {
    }

    public static synchronized m d(Context context) {
        m mVar;
        synchronized (m.class) {
            try {
                if (f33871c == null) {
                    m mVar2 = new m();
                    f33871c = mVar2;
                    mVar2.f33872a = new t5.a(context);
                }
                mVar = f33871c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    public void a() {
        this.f33872a.b();
    }

    public u5.a b(c0 c0Var, Boolean bool, int i10) {
        long j10;
        i4.d h10 = c0Var.h();
        if (h10 == null) {
            return null;
        }
        if (bool.booleanValue()) {
            i10 = (int) this.f33872a.a(c0Var);
        }
        int i11 = i10;
        Date b10 = g0.f34473r.b(c0Var.f());
        if (b10 != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(b10);
            j10 = calendar.getTimeInMillis() - Calendar.getInstance().getTimeInMillis();
        } else {
            j10 = -1;
        }
        if (j10 <= 0) {
            j10 = -1;
        }
        Location e10 = h10.e();
        int intValue = c0Var.k().intValue();
        g0.f34465j.b("create geofence " + i11 + " location " + e10);
        g0.f34465j.b("create geofence " + i11 + " radius " + intValue);
        g0.f34465j.b("create geofence " + i11 + " expiration milliseconds " + j10);
        return new u5.a(i11, e10, intValue, j10);
    }

    public c0 c() {
        return this.f33873b;
    }

    public c0 e(int i10) {
        return this.f33872a.d(i10);
    }

    public d0 f() {
        return this.f33872a.c();
    }

    public List g() {
        d0 f10 = f();
        g0.f34465j.b("reSetProximityAlertsInGeofencesStatic ");
        if (f10.size() == 0) {
            return null;
        }
        g0.f34465j.b("add proximityAlerts to geofences, size " + f10.size());
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = f10.iterator();
        while (it.hasNext()) {
            c0 c0Var = (c0) it.next();
            arrayList.add(b(c0Var, Boolean.FALSE, c0Var.g().intValue()));
        }
        return arrayList;
    }

    public void h(int i10) {
        i(e(i10));
    }

    public void i(c0 c0Var) {
        this.f33873b = c0Var;
    }

    public List j(d0 d0Var) {
        if (d0Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = d0Var.iterator();
        while (it.hasNext()) {
            arrayList.add(b((c0) it.next(), Boolean.TRUE, 0));
        }
        return arrayList;
    }
}
