package x3;

import android.location.Location;
import com.google.firebase.analytics.FirebaseAnalytics;
import j4.a;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import u3.g0;

/* loaded from: classes.dex */
public abstract class c {

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f36043a;

        static {
            int[] iArr = new int[a.EnumC0238a.values().length];
            f36043a = iArr;
            try {
                iArr[a.EnumC0238a.Point.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36043a[a.EnumC0238a.Polyline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36043a[a.EnumC0238a.Polygon.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static String a(List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("POLYGON ((");
        i4.d dVar = new i4.d(0.0d, 0.0d);
        Iterator it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            i4.d dVar2 = (i4.d) it.next();
            if (z10) {
                dVar = dVar2;
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(h(dVar2.a()));
            sb2.append(" ");
            sb2.append(h(dVar2.b()));
        }
        sb2.append(", ");
        sb2.append(h(dVar.a()));
        sb2.append(" ");
        sb2.append(h(dVar.b()));
        sb2.append("))");
        return sb2.toString();
    }

    public static String b(List list, a.EnumC0238a enumC0238a) {
        int i10 = a.f36043a[enumC0238a.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "" : a(list) : c(list) : e(((i4.d) list.get(0)).b(), ((i4.d) list.get(0)).a());
    }

    public static String c(List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LINESTRING (");
        Iterator it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            i4.d dVar = (i4.d) it.next();
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(h(dVar.a()));
            sb2.append(" ");
            sb2.append(h(dVar.b()));
        }
        sb2.append(")");
        return sb2.toString();
    }

    public static String d(double d10, double d11) {
        return h(d10) + ',' + h(d11);
    }

    public static String e(double d10, double d11) {
        return "POINT (" + h(d11) + " " + h(d10) + ")";
    }

    public static String f(String str, e3.h hVar) {
        i4.d v10;
        if (!v.d(str)) {
            return "";
        }
        String type = hVar.getType();
        return (("GeoPoint".equalsIgnoreCase(type) || (r(str) == a.EnumC0238a.Point && !type.equals(FirebaseAnalytics.Param.CHARACTER))) && (v10 = v(str)) != null) ? e(v10.b(), v10.a()) : str;
    }

    public static String g(String str, e3.h hVar) {
        i4.d w10;
        if (v.d(str)) {
            return (("GeoPoint".equalsIgnoreCase(hVar.getType()) || r(str) == a.EnumC0238a.Point) && (w10 = w(str)) != null) ? d(w10.b(), w10.a()) : str;
        }
        return "";
    }

    public static String h(double d10) {
        return BigDecimal.valueOf(d10).setScale(7, RoundingMode.HALF_EVEN).toPlainString();
    }

    public static String i(String str) {
        i4.d w10 = w(str);
        return w10 != null ? d(w10.b(), w10.a()) : "";
    }

    public static int j(String str, String str2) {
        return k(i(str), i(str2));
    }

    public static int k(String str, String str2) {
        return Math.round(o(str).distanceTo(o(str2)));
    }

    public static Double l(String str) {
        i4.d w10 = w(str);
        return Double.valueOf(w10 == null ? 0.0d : w10.b());
    }

    public static Double m(String str) {
        i4.d w10 = w(str);
        return Double.valueOf(w10 == null ? 0.0d : w10.a());
    }

    public static Double n(String str) {
        return Double.valueOf(o(str).getLatitude());
    }

    public static Location o(String str) {
        double d10;
        double d11;
        double d12 = 0.0d;
        if (v.d(str)) {
            String[] c10 = g0.f34473r.c(str, ',');
            try {
                d11 = c10.length > 0 ? Double.parseDouble(c10[0]) : 0.0d;
                try {
                    if (c10.length > 1) {
                        d12 = Double.parseDouble(c10[1]);
                    }
                } catch (NumberFormatException unused) {
                }
            } catch (NumberFormatException unused2) {
                d11 = 0.0d;
            }
            double d13 = d12;
            d12 = d11;
            d10 = d13;
        } else {
            d10 = 0.0d;
        }
        Location location = new Location("POINT_LOCATION");
        location.setLatitude(d12);
        location.setLongitude(d10);
        return location;
    }

    public static String p(Location location) {
        if (location == null) {
            return "";
        }
        return location.getLatitude() + "," + location.getLongitude();
    }

    public static Double q(String str) {
        return Double.valueOf(o(str).getLongitude());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (r0.equals("POLYGON") == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a.EnumC0238a r(String str) {
        String[] c10 = g0.f34473r.c(str, PolyshapeWriter.KEY_ARG_START);
        char c11 = 1;
        if (c10.length == 1 && str.matches("^\\s*(-?([0-8]?[0-9]\\.{1}\\d+|90\\.{1}0+)\\s*,\\s*-?([0-9]{1,2}\\.{1}\\d+|1[0-7][0-9]\\.{1}\\d+|180\\.{1}0+)\\s*)?$")) {
            return a.EnumC0238a.Point;
        }
        String trim = c10[0].trim();
        trim.hashCode();
        switch (trim.hashCode()) {
            case 76307824:
                if (trim.equals("POINT")) {
                    c11 = 0;
                    break;
                }
                c11 = 65535;
                break;
            case 320463130:
                break;
            case 1214461189:
                if (trim.equals("LINESTRING")) {
                    c11 = 2;
                    break;
                }
                c11 = 65535;
                break;
            default:
                c11 = 65535;
                break;
        }
        switch (c11) {
            case 0:
                return a.EnumC0238a.Point;
            case 1:
                return a.EnumC0238a.Polygon;
            case 2:
                return a.EnumC0238a.Polyline;
            default:
                return null;
        }
    }

    private static List s(String str) {
        if (str.startsWith("(") && str.endsWith(")")) {
            str = str.substring(1, str.length() - 1).trim();
        }
        String[] c10 = g0.f34473r.c(str, ',');
        if (c10.length <= 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : c10) {
            String[] c11 = g0.f34473r.c(str2.trim(), PolyshapeWriter.KEY_SEPERATOR);
            if (c11.length == 2) {
                try {
                    arrayList.add(new i4.d(Double.parseDouble(c11[1].trim()), Double.parseDouble(c11[0].trim())));
                } catch (NumberFormatException e10) {
                    g0.f34465j.w(e10);
                }
            }
        }
        return arrayList;
    }

    public static List t(String str) {
        if (!v.d(str)) {
            return null;
        }
        if (str.startsWith("POLYGON")) {
            String trim = str.substring(7).trim();
            if (trim.startsWith("(") && trim.endsWith(")")) {
                String[] c10 = g0.f34473r.c(trim.substring(2, trim.length() - 2).trim(), ',');
                if (c10.length > 2) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : c10) {
                        String[] c11 = g0.f34473r.c(str2.trim(), PolyshapeWriter.KEY_SEPERATOR);
                        if (c11.length == 2) {
                            try {
                                arrayList.add(new i4.d(Double.parseDouble(c11[1].trim()), Double.parseDouble(c11[0].trim())));
                            } catch (NumberFormatException e10) {
                                g0.f34465j.w(e10);
                            }
                        }
                    }
                    return arrayList;
                }
            }
        }
        g0.f34465j.d(String.format("Unexpected GeoPolygon format in '%s'.", str));
        return null;
    }

    public static List u(String str) {
        if (!v.d(str)) {
            return null;
        }
        if (str.startsWith("LINESTRING")) {
            return s(str.substring(10).trim());
        }
        g0.f34465j.d(String.format("Unexpected geoline format in '%s'.", str));
        return null;
    }

    public static i4.d v(String str) {
        if (!v.d(str)) {
            return null;
        }
        String[] c10 = g0.f34473r.c(str, ',');
        if (c10.length == 2) {
            try {
                return new i4.d(Double.parseDouble(c10[0].trim()), Double.parseDouble(c10[1].trim()));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public static i4.d w(String str) {
        if (v.d(str) && str.startsWith("POINT")) {
            String trim = str.substring(5).trim();
            if (trim.startsWith("(") && trim.endsWith(")")) {
                String[] c10 = g0.f34473r.c(trim.substring(1, trim.length() - 1).trim(), PolyshapeWriter.KEY_SEPERATOR);
                if (c10.length == 2) {
                    try {
                        return new i4.d(Double.parseDouble(c10[1].trim()), Double.parseDouble(c10[0].trim()));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return null;
    }

    public static List x(String str) {
        if (!v.d(str)) {
            return null;
        }
        if (str.startsWith("MULTILINESTRING")) {
            String trim = str.substring(15).trim();
            if (trim.startsWith("(") && trim.endsWith(")")) {
                String[] I = g0.f34473r.I(trim.substring(1, trim.length() - 1).trim(), "),");
                if (I.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : I) {
                        List s10 = s(str2.replace(")", "").replace("(", ""));
                        if (s10 != null) {
                            arrayList.add(s10);
                        }
                    }
                    return arrayList;
                }
            }
        } else if (str.startsWith("LINESTRING")) {
            ArrayList arrayList2 = new ArrayList();
            List u10 = u(str);
            if (u10 != null) {
                arrayList2.add(u10);
            }
            return arrayList2;
        }
        g0.f34465j.d(String.format("Unexpected multiGeoline format in '%s'.", str));
        return null;
    }

    public static List y(String str) {
        a.EnumC0238a r10 = r(str);
        if (r10 == null) {
            return null;
        }
        int i10 = a.f36043a[r10.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return u(str);
            }
            if (i10 != 3) {
                return null;
            }
            return t(str);
        }
        i4.d v10 = v(str);
        if (v10 == null) {
            v10 = w(str);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(v10);
        return arrayList;
    }
}
