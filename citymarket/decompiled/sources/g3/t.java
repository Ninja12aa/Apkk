package g3;

import g3.q;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class t {
    static String a(String str, List list) {
        String[] strArr = new String[9];
        Arrays.fill(strArr, "");
        for (int i10 = 0; i10 < list.size(); i10++) {
            strArr[i10] = e((q.b) list.get(i10));
        }
        return h2.d0.format(str, strArr[0], strArr[1], strArr[2], strArr[3], strArr[4], strArr[5], strArr[6], strArr[7], strArr[8]);
    }

    public static String b(BigDecimal bigDecimal, String str) {
        return y.c().format(bigDecimal, str);
    }

    static String c(q.b bVar) {
        if (!bVar.o().c()) {
            if (bVar.o() == q.a.DATE) {
                return "99/99/9999";
            }
            if (bVar.o() == q.a.DATETIME) {
                return "99/99/9999 99:99:99";
            }
            if (bVar.o() == q.a.TIME) {
                return "99:99:99";
            }
            throw new IllegalArgumentException(String.format("Cannot generate a default picture for value '%s'.", bVar));
        }
        BigDecimal stripTrailingZeros = bVar.j().stripTrailingZeros();
        int precision = stripTrailingZeros.precision();
        int scale = stripTrailingZeros.scale();
        if (scale == 0) {
            return u3.g0.f34473r.A("Z", precision - 1) + "9";
        }
        return u3.g0.f34473r.A("Z", (precision - scale) - 1) + "9." + u3.g0.f34473r.A("9", scale);
    }

    public static BigDecimal d(String str) {
        return y.strToNumber(str, y.getDecimalSeparator());
    }

    public static String e(q.b bVar) {
        q.a o10 = bVar.o();
        if (o10 == q.a.STRING) {
            return bVar.l();
        }
        if (o10.c()) {
            return b(bVar.j(), bVar.n());
        }
        if (o10.b()) {
            return y.c().format(bVar.d(), bVar.n());
        }
        if (o10 == q.a.BOOLEAN) {
            return h2.d0.booltostr(bVar.b().booleanValue());
        }
        if (o10 == q.a.GUID || o10 == q.a.GEOPOINT || o10 == q.a.GEOLINE || o10 == q.a.GEOPOLYGON || o10 == q.a.GEOGRAPHY || o10 == q.a.IMAGE) {
            return bVar.l();
        }
        throw new IllegalArgumentException(String.format("Unexpected type for ToFormattedString (%s).", o10));
    }

    static String f(q.b bVar) {
        int precision;
        int scale;
        q.a o10 = bVar.o();
        if (!o10.c()) {
            if (o10.b()) {
                return y.c().format(bVar.d(), bVar.n());
            }
            throw new IllegalArgumentException(String.format("Unexpected type for ToString in ExpressionFormatHelper (%s).", o10));
        }
        BigDecimal j10 = bVar.j();
        if (bVar.m() == null || bVar.m().e() == null) {
            precision = j10.precision() + 1;
            scale = j10.scale();
        } else {
            precision = bVar.m().e().getLength();
            scale = bVar.m().e().l();
        }
        return h2.d0.str(j10, precision, scale);
    }

    public static String g(q.b bVar) {
        q.a o10 = bVar.o();
        if (!o10.b()) {
            return bVar.l();
        }
        return (o10 == q.a.DATE ? new SimpleDateFormat("yyyyMMdd000000") : o10 == q.a.TIME ? new SimpleDateFormat("00010101HHmmss") : new SimpleDateFormat("yyyyMMddHHmmss")).format(bVar.d());
    }
}
