package i4;

import android.location.Location;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class d implements m {

    /* renamed from: c, reason: collision with root package name */
    public static final a f29253c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final double f29254a;

    /* renamed from: b, reason: collision with root package name */
    private final double f29255b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final d a(h2.s sVar) {
            aa.k.f(sVar, "geospatial");
            Double c10 = sVar.c();
            aa.k.e(c10, "geospatial.latitude");
            double doubleValue = c10.doubleValue();
            Double d10 = sVar.d();
            aa.k.e(d10, "geospatial.longitude");
            return new d(doubleValue, d10.doubleValue());
        }
    }

    public d(double d10, double d11) {
        this.f29254a = d10;
        this.f29255b = d11;
    }

    @Override // i4.m
    public double a() {
        return this.f29255b;
    }

    @Override // i4.m
    public double b() {
        return this.f29254a;
    }

    public final double c() {
        return b();
    }

    public final double d() {
        return a();
    }

    public final Location e() {
        Location location = new Location("GxLatLng");
        location.setLatitude(b());
        location.setLongitude(a());
        return location;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return aa.k.a(Double.valueOf(b()), Double.valueOf(dVar.b())) && aa.k.a(Double.valueOf(a()), Double.valueOf(dVar.a()));
    }

    public int hashCode() {
        return (c.a(b()) * 31) + c.a(a());
    }

    public String toString() {
        return "GxLatLng(latitude=" + b() + ", longitude=" + a() + PolyshapeWriter.KEY_ARG_END;
    }
}
