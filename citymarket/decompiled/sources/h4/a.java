package h4;

import aa.k;
import g3.q;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f28639a;

    /* renamed from: b, reason: collision with root package name */
    private static final q.b f28640b;

    static {
        a aVar = new a();
        f28639a = aVar;
        f28640b = aVar.c(0.0d);
    }

    private a() {
    }

    private final q.b a(String str) {
        Double l10 = x3.c.l(str);
        k.e(l10, "getGeopointLatitude(geopoint)");
        return c(l10.doubleValue());
    }

    private final q.b b(String str) {
        Double m10 = x3.c.m(str);
        k.e(m10, "getGeopointLongitude(geopoint)");
        return c(m10.doubleValue());
    }

    private final q.b c(double d10) {
        q.b w10 = q.b.w(new BigDecimal(String.valueOf(d10)));
        k.e(w10, "newDecimal(double.toBigDecimal())");
        return w10;
    }

    public final q.b d(q.b bVar, String str) {
        k.f(str, "property");
        String l10 = bVar != null ? bVar.l() : null;
        if (l10 == null) {
            return f28640b;
        }
        if (k.a(str, "Latitude")) {
            return a(l10);
        }
        if (k.a(str, "Longitude")) {
            return b(l10);
        }
        throw new IllegalArgumentException("Unknown property ('" + str + "').");
    }
}
