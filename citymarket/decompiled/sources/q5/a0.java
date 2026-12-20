package q5;

import android.app.Activity;
import android.location.Location;
import com.genexus.android.core.activities.ActivityHelper;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    private final h4.d f32922a;

    /* renamed from: b, reason: collision with root package name */
    private final n9.h f32923b;

    private final class a implements i4.b {
        public a() {
        }

        private final Vector a(Vector vector) {
            Vector vector2 = new Vector();
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                String i10 = x3.c.i(((h2.s) it.next()).j());
                aa.k.e(i10, "geopointToGeolocation(p.toWKT())");
                vector2.add(i10);
            }
            return vector2;
        }

        @Override // i4.b
        public void onError(String str) {
            a0.this.D().c(a0.this.f32922a == h4.d.MAPS ? new h2.b0() : new h2.b0());
        }

        @Override // i4.b
        public void onGeocode(List list) {
            Vector s10 = i4.a.f29245a.a(list).s(a0.this.f32922a);
            if (a0.this.f32922a != h4.d.MAPS) {
                s10 = a(s10);
            }
            a0.this.D().c(s10);
        }
    }

    private final class b implements i4.b {
        public b() {
        }

        @Override // i4.b
        public void onError(String str) {
            a0.this.D().c(new h2.b0());
        }

        @Override // i4.b
        public void onGeocode(List list) {
            a0.this.D().c(i4.a.f29245a.a(list).m());
        }
    }

    static final class c extends aa.l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        public static final c f32926b = new c();

        c() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c5.a b() {
            return new c5.a();
        }
    }

    public a0(h4.d dVar) {
        n9.h a10;
        aa.k.f(dVar, "apiType");
        this.f32922a = dVar;
        a10 = n9.j.a(c.f32926b);
        this.f32923b = a10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.xml.c A(a0 a0Var) {
        aa.k.f(a0Var, "this$0");
        return a0Var.f32922a == h4.d.MAPS ? s5.c.f33837a.f() : s5.c.f33837a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c5.a D() {
        return (c5.a) this.f32923b.getValue();
    }

    private final com.genexus.xml.c F(Integer num, Integer num2, Boolean bool, Boolean bool2) {
        com.genexus.xml.c f10 = s5.c.f33837a.f();
        if (!u3.g0.f34464i.isEnabled() && aa.k.a(bool2, Boolean.FALSE)) {
            u3.g0.f34468m.d(u3.g0.f34473r.q(s0.f32955c));
            return f10;
        }
        c5.a aVar = new c5.a();
        aa.k.c(num);
        int intValue = num.intValue();
        aa.k.c(num2);
        int intValue2 = num2.intValue();
        aa.k.c(bool);
        boolean booleanValue = bool.booleanValue();
        aa.k.c(bool2);
        final s5.k kVar = new s5.k(intValue, intValue2, booleanValue, bool2.booleanValue(), false, this.f32922a);
        kVar.g(aVar);
        return (com.genexus.xml.c) aVar.b(new Runnable() { // from class: q5.z
            @Override // java.lang.Runnable
            public final void run() {
                a0.G(s5.k.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(s5.k kVar) {
        aa.k.f(kVar, "$manager");
        kVar.h();
    }

    private final boolean H(h2.p pVar) {
        m9.e eVar;
        try {
            Object GetJSONObject = pVar.GetJSONObject();
            aa.k.d(GetJSONObject, "null cannot be cast to non-null type json.org.json.JSONArray");
            m9.c cVar = (m9.c) GetJSONObject;
            i4.d0 d0Var = new i4.d0();
            int i10 = cVar.i();
            for (int i11 = 0; i11 < i10; i11++) {
                if (cVar.a(i11) instanceof m9.e) {
                    eVar = cVar.e(i11);
                    aa.k.e(eVar, "proximityAlertsJSONArray.getJSONObject(i)");
                } else {
                    Object obj = pVar.i0().get(i11);
                    aa.k.d(obj, "null cannot be cast to non-null type json.org.json.JSONObject");
                    eVar = (m9.e) obj;
                }
                i4.c0 c10 = i4.c0.c(eVar);
                if (c10 == null) {
                    return false;
                }
                d0Var.add(c10);
            }
            return u3.g0.f34464i.o(d0Var);
        } catch (m9.d e10) {
            u3.g0.f34465j.w(e10);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Location location, a0 a0Var) {
        aa.k.f(location, "$location");
        aa.k.f(a0Var, "this$0");
        u3.g0.f34464i.u(location, a0Var.new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean M(a0 a0Var, h2.p pVar) {
        aa.k.f(a0Var, "this$0");
        aa.k.f(pVar, "$proximityAlerts");
        return Boolean.valueOf(a0Var.H(pVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean N() {
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n9.u P(Integer num, Integer num2, Integer num3, Integer num4, String str, Boolean bool) {
        u3.p pVar = u3.g0.f34464i;
        aa.k.c(num);
        int intValue = num.intValue();
        aa.k.c(num2);
        int intValue2 = num2.intValue();
        aa.k.c(num3);
        int intValue3 = num3.intValue();
        aa.k.c(num4);
        int intValue4 = num4.intValue();
        aa.k.c(bool);
        pVar.g(intValue, intValue2, intValue3, intValue4, str, bool.booleanValue());
        return n9.u.f31761a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n9.u Q() {
        return n9.u.f31761a;
    }

    private final Object r(String[] strArr, x3.s sVar, x3.s sVar2) {
        return s(null, strArr, sVar, sVar2);
    }

    private final Object s(String[] strArr, String[] strArr2, x3.s sVar, x3.s sVar2) {
        i2.b0 b0Var = new i2.b0(ActivityHelper.j(), strArr, strArr2);
        b0Var.f(true);
        b0Var.e(true);
        b0Var.j(sVar);
        b0Var.g(sVar2);
        return b0Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(String str, a0 a0Var) {
        aa.k.f(a0Var, "this$0");
        u3.g0.f34464i.i(str, a0Var.new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.xml.c z(a0 a0Var, Integer num, Integer num2, Boolean bool, Boolean bool2) {
        aa.k.f(a0Var, "this$0");
        return a0Var.F(num, num2, bool, bool2);
    }

    public final h2.p B(Date date) {
        h2.p g10 = this.f32922a == h4.d.MAPS ? s5.c.f33837a.g() : s5.c.f33837a.c();
        g10.fromJSonString(u3.g0.f34464i.l(date).t(this.f32922a).toString());
        return g10;
    }

    public final double C(String str) {
        aa.k.f(str, "point");
        if (this.f32922a == h4.d.MAPS) {
            str = x3.c.i(str);
        }
        aa.k.e(str, "if (apiType == LocationA…   else\n            point");
        Double q10 = x3.c.q(str);
        aa.k.e(q10, "getLongitudeFromLocation(location)");
        return q10.doubleValue();
    }

    public final h2.p E() {
        h2.p i10 = this.f32922a == h4.d.MAPS ? s5.c.f33837a.i() : s5.c.f33837a.e();
        i10.fromJSonString(u3.g0.f34464i.d().x(this.f32922a).toString());
        return i10;
    }

    public final Vector I(final Location location) {
        aa.k.f(location, FirebaseAnalytics.Param.LOCATION);
        Object b10 = D().b(new Runnable() { // from class: q5.v
            @Override // java.lang.Runnable
            public final void run() {
                a0.J(location, this);
            }
        });
        aa.k.d(b10, "null cannot be cast to non-null type java.util.Vector<kotlin.String>");
        return (Vector) b10;
    }

    public final boolean K() {
        return u3.g0.f34464i.isEnabled();
    }

    public final boolean L(final h2.p pVar) {
        aa.k.f(pVar, "proximityAlerts");
        String[] B = u3.g0.f34464i.B();
        aa.k.e(B, "Location.requestPermissions");
        Object r10 = r(B, new x3.s() { // from class: q5.t
            @Override // x3.s
            public final Object run() {
                Boolean M;
                M = a0.M(a0.this, pVar);
                return M;
            }
        }, new x3.s() { // from class: q5.u
            @Override // x3.s
            public final Object run() {
                Boolean N;
                N = a0.N();
                return N;
            }
        });
        aa.k.e(r10, "executeRequestingPermiss…mityAlerts) }, { false })");
        return ((Boolean) r10).booleanValue();
    }

    public final void O(final Integer num, final Integer num2, final String str, final Integer num3, final Integer num4, final Boolean bool) {
        x3.s sVar = new x3.s() { // from class: q5.r
            @Override // x3.s
            public final Object run() {
                n9.u P;
                P = a0.P(num4, num, num2, num3, str, bool);
                return P;
            }
        };
        x3.s sVar2 = new x3.s() { // from class: q5.s
            @Override // x3.s
            public final Object run() {
                n9.u Q;
                Q = a0.Q();
                return Q;
            }
        };
        String[] j10 = u3.g0.f34464i.j();
        String[] B = u3.g0.f34464i.B();
        aa.k.e(B, "Location.requestPermissions");
        s(j10, B, sVar, sVar2);
    }

    public final int l() {
        return u3.g0.f34464i.e();
    }

    public final boolean m() {
        return u3.g0.f34464i.c();
    }

    public final com.genexus.xml.c n(String str, String str2, List list, String str3, Boolean bool) {
        aa.k.f(str, "origin");
        aa.k.f(str2, FirebaseAnalytics.Param.DESTINATION);
        Activity j10 = ActivityHelper.j();
        com.genexus.xml.c a10 = s5.c.f33837a.a();
        r3.b b10 = u3.g0.f34466k.b(j10, str, str2, list, str3, bool);
        if (b10 != null) {
            a10.fromJSonString(b10.toString());
        }
        return a10;
    }

    public final void o() {
        u3.g0.f34464i.n();
    }

    public final void p() {
        u3.g0.f34464i.v();
    }

    public final void q() {
        u3.g0.f34464i.D(true);
    }

    public final Vector t(final String str) {
        return (Vector) D().b(new Runnable() { // from class: q5.w
            @Override // java.lang.Runnable
            public final void run() {
                a0.u(str, this);
            }
        });
    }

    public final com.genexus.xml.c v() {
        com.genexus.xml.c h10 = this.f32922a == h4.d.MAPS ? s5.c.f33837a.h() : s5.c.f33837a.d();
        i4.c0 w10 = u3.g0.f34464i.w();
        if (w10 == null) {
            return h10;
        }
        h10.fromJSonString(w10.s(this.f32922a).toString());
        return h10;
    }

    public final int w(String str, String str2) {
        aa.k.f(str, "startGeopoint");
        aa.k.f(str2, "endGeopoint");
        h4.d dVar = this.f32922a;
        h4.d dVar2 = h4.d.MAPS;
        if (dVar == dVar2) {
            str = x3.c.i(str);
        }
        aa.k.e(str, "if (apiType == LocationA…            startGeopoint");
        if (this.f32922a == dVar2) {
            str2 = x3.c.i(str2);
        }
        aa.k.e(str2, "if (apiType == LocationA…e\n            endGeopoint");
        return x3.c.k(str, str2);
    }

    public final double x(String str) {
        aa.k.f(str, "point");
        if (this.f32922a == h4.d.MAPS) {
            str = x3.c.i(str);
        }
        aa.k.e(str, "if (apiType == LocationA…   else\n            point");
        Double n10 = x3.c.n(str);
        aa.k.e(n10, "getLatitudeFromLocation(location)");
        return n10.doubleValue();
    }

    public final com.genexus.xml.c y(final Integer num, final Integer num2, final Boolean bool, final Boolean bool2) {
        Object s10 = s(u3.g0.f34464i.m(), new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new x3.s() { // from class: q5.x
            @Override // x3.s
            public final Object run() {
                com.genexus.xml.c z10;
                z10 = a0.z(a0.this, num, num2, bool, bool2);
                return z10;
            }
        }, new x3.s() { // from class: q5.y
            @Override // x3.s
            public final Object run() {
                com.genexus.xml.c A;
                A = a0.A(a0.this);
                return A;
            }
        });
        aa.k.e(s10, "executeRequestingPermiss…ocationInfo() }\n        )");
        return (com.genexus.xml.c) s10;
    }
}
