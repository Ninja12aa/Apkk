package i4;

import u3.g0;

/* loaded from: classes.dex */
public class c0 {

    /* renamed from: a, reason: collision with root package name */
    private Integer f29246a;

    /* renamed from: b, reason: collision with root package name */
    private String f29247b;

    /* renamed from: c, reason: collision with root package name */
    private String f29248c;

    /* renamed from: d, reason: collision with root package name */
    private d f29249d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f29250e;

    /* renamed from: f, reason: collision with root package name */
    private String f29251f;

    /* renamed from: g, reason: collision with root package name */
    private String f29252g;

    public static c0 a() {
        c0 c0Var = new c0();
        c0Var.q("");
        c0Var.m("");
        c0Var.p("");
        c0Var.r(0);
        c0Var.n("");
        c0Var.l("");
        return c0Var;
    }

    public static c0 b(r3.b bVar) {
        c0 c0Var = new c0();
        c0Var.q(bVar.k("Name"));
        c0Var.m(bVar.k("Description"));
        c0Var.p(bVar.k("GeoLocation"));
        c0Var.r(Integer.valueOf(bVar.y("Radius")));
        c0Var.n(bVar.k("ExpirationTime"));
        c0Var.l(bVar.k("ActionName"));
        return c0Var;
    }

    public static c0 c(m9.e eVar) {
        c0 c0Var = new c0();
        try {
            c0Var.q(eVar.e("Name"));
            c0Var.m(eVar.e("Description"));
            c0Var.p(eVar.e("GeoLocation"));
            c0Var.r(Integer.valueOf(eVar.d("Radius")));
            c0Var.n(eVar.e("ExpirationTime"));
            c0Var.l(eVar.e("ActionName"));
            return c0Var;
        } catch (m9.d e10) {
            g0.f34465j.a("Failed to build proximity alert from json", e10);
            return null;
        }
    }

    private String j(h4.d dVar) {
        return dVar == h4.d.MAPS ? "GeneXus.Common.LocationProximityAlert" : "GeneXus.Common.GeolocationProximityAlert";
    }

    public String d() {
        return this.f29252g;
    }

    public String e() {
        return this.f29248c;
    }

    public String f() {
        return this.f29251f;
    }

    public Integer g() {
        return this.f29246a;
    }

    public d h() {
        return this.f29249d;
    }

    public String i() {
        return this.f29247b;
    }

    public Integer k() {
        return this.f29250e;
    }

    public void l(String str) {
        this.f29252g = str;
    }

    public void m(String str) {
        this.f29248c = str;
    }

    public void n(String str) {
        this.f29251f = str;
    }

    public void o(Integer num) {
        this.f29246a = num;
    }

    public void p(String str) {
        d w10 = x3.c.w(str);
        if (w10 == null && (w10 = x3.c.v(str)) == null) {
            g0.f34465j.d(String.format("Location value '%s' was neither geopoint nor geolocation format", str));
        }
        this.f29249d = w10;
    }

    public void q(String str) {
        this.f29247b = str;
    }

    public void r(Integer num) {
        this.f29250e = num;
    }

    public r3.b s(h4.d dVar) {
        r3.b j10 = r3.d.j(j(dVar));
        j10.b("Name", i());
        j10.b("Description", e());
        d h10 = h();
        j10.b("GeoLocation", h10 != null ? dVar == h4.d.MAPS ? x3.c.e(h10.b(), h10.a()) : x3.c.d(h10.b(), h10.a()) : "");
        j10.b("Radius", k().toString());
        j10.b("ExpirationTime", f());
        j10.b("ActionName", d());
        return j10;
    }

    public m9.e t(h4.d dVar) {
        r3.b s10 = s(dVar);
        try {
            m9.e eVar = new m9.e();
            eVar.k("Name", s10.k("Name"));
            eVar.k("Description", s10.k("Description"));
            eVar.k("GeoLocation", s10.k("GeoLocation"));
            eVar.k("Radius", s10.k("Radius"));
            eVar.k("ExpirationTime", s10.k("ExpirationTime"));
            eVar.k("ActionName", s10.k("ActionName"));
            return eVar;
        } catch (m9.d e10) {
            g0.f34465j.a("Failed to build proximity alerts collection", e10);
            return null;
        }
    }
}
