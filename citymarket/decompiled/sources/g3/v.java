package g3;

import g3.q;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class v {

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28093a;

        static {
            int[] iArr = new int[q.a.values().length];
            f28093a = iArr;
            try {
                iArr[q.a.SDT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28093a[q.a.BC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28093a[q.a.BC_LEVEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28093a[q.a.COLLECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28093a[q.a.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28093a[q.a.INTEGER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f28093a[q.a.DECIMAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f28093a[q.a.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f28093a[q.a.DATE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f28093a[q.a.DATETIME.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f28093a[q.a.TIME.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f28093a[q.a.GUID.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f28093a[q.a.GEOPOINT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f28093a[q.a.GEOLINE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f28093a[q.a.GEOPOLYGON.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f28093a[q.a.GEOGRAPHY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f28093a[q.a.IMAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f28093a[q.a.AUDIO.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f28093a[q.a.VIDEO.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f28093a[q.a.BLOBFILE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f28093a[q.a.BLOB.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f28093a[q.a.DIRECTORY.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f28093a[q.a.EXTERNAL_OBJECT.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f28093a[q.a.OBJECT.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
        }
    }

    public static q.a a(e3.g0 g0Var) {
        String type = g0Var.getType();
        if (type == null) {
            throw new IllegalArgumentException(String.format("Type definition '%s' has no basic type", g0Var.getName()));
        }
        if (f3.c.c(type)) {
            return q.a.STRING;
        }
        if (type.equalsIgnoreCase("boolean")) {
            return q.a.BOOLEAN;
        }
        if (type.equalsIgnoreCase("date")) {
            return q.a.DATE;
        }
        if (type.equalsIgnoreCase("datetime") || type.equalsIgnoreCase("dtime")) {
            return q.a.DATETIME;
        }
        if (type.equalsIgnoreCase("time")) {
            return q.a.TIME;
        }
        if (type.equalsIgnoreCase("guid")) {
            return q.a.GUID;
        }
        if (type.equalsIgnoreCase("GeoPoint")) {
            return q.a.GEOPOINT;
        }
        if (type.equalsIgnoreCase("GeoLine")) {
            return q.a.GEOLINE;
        }
        if (type.equalsIgnoreCase("GeoPolygon")) {
            return q.a.GEOPOLYGON;
        }
        if (type.equalsIgnoreCase("Geography")) {
            return q.a.GEOGRAPHY;
        }
        if (f3.c.g(type)) {
            return q.a.IMAGE;
        }
        if (type.equalsIgnoreCase("audio")) {
            return q.a.AUDIO;
        }
        if (type.equalsIgnoreCase("video")) {
            return q.a.VIDEO;
        }
        if (type.equalsIgnoreCase("binary")) {
            return q.a.BLOB;
        }
        if (type.equalsIgnoreCase("binaryfile")) {
            return q.a.BLOBFILE;
        }
        if (type.equals("numeric")) {
            return g0Var.l() > 0 ? q.a.DECIMAL : q.a.INTEGER;
        }
        if (type.equals("gx_sdt")) {
            return q.a.SDT;
        }
        throw new IllegalArgumentException("Unexpected basic data type: " + type);
    }

    static q.b b(r3.a aVar, Object obj) {
        return e(aVar.s(), obj, null);
    }

    private static Object c(q.b bVar, e3.h hVar) {
        Date d10 = bVar.d();
        if (h2.d0.nullDate().equals(d10)) {
            d10 = null;
        }
        if (hVar != null && f3.c.k(hVar.getType(), hVar.getLength())) {
            return u3.g0.f34473r.l(d10, true, hVar.l() == 12);
        }
        if (hVar == null || !f3.c.e(hVar.getType())) {
            return u3.g0.f34473r.F(d10);
        }
        return u3.g0.f34473r.l(d10, false, hVar.l() == 12);
    }

    private static Object d(q.b bVar) {
        Date d10 = bVar.d();
        if (h2.d0.nullDate().equals(d10)) {
            d10 = null;
        }
        return u3.g0.f34473r.x(d10);
    }

    public static q.b e(q.a aVar, Object obj, e3.h hVar) {
        if (obj instanceof r3.a) {
            return new q.b(q.a.COLLECTION, obj);
        }
        boolean z10 = true;
        switch (a.f28093a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                if ((aVar == q.a.COLLECTION || aVar == q.a.BC_LEVEL) && (obj instanceof r3.b)) {
                    aVar = q.a.SDT;
                }
                return new q.b(aVar, obj);
            case 5:
                return obj != null ? q.b.G(obj.toString()) : q.b.G("");
            case 6:
            case 7:
                if (obj != null) {
                    String obj2 = obj.toString();
                    if (obj2.length() > 0) {
                        BigDecimal d10 = u3.g0.f34473r.d(obj2);
                        if (d10 == null) {
                            if (obj2.replace(".", "").replace(",", "").replace("-", "").trim().length() != 0) {
                                throw new IllegalArgumentException(String.format("Invalid %s value: '%s'.", aVar, obj2));
                            }
                            d10 = BigDecimal.ZERO;
                        }
                        return new q.b(aVar, d10);
                    }
                }
                return new q.b(aVar, BigDecimal.ZERO);
            case 8:
                if (obj == null) {
                    return q.b.t(false);
                }
                String obj3 = obj.toString();
                Boolean z11 = u3.g0.f34473r.z(obj3);
                if (z11 != null) {
                    return q.b.t(z11.booleanValue());
                }
                throw new IllegalArgumentException(String.format("Invalid %s value: '%s'.", aVar, obj3));
            case 9:
            case 10:
            case 11:
                if (obj == null) {
                    return new q.b(aVar, h2.d0.nullDate());
                }
                String obj4 = obj.toString();
                if (obj4.length() == 0) {
                    return new q.b(aVar, h2.d0.nullDate());
                }
                boolean startsWith = obj4.startsWith("0001-01-01");
                boolean find = Pattern.compile("[.]\\d{3}").matcher(obj4).find();
                if (hVar != null) {
                    startsWith = hVar.getLength() == 0;
                    z10 = hVar.l() == 8;
                    find = hVar.l() == 12;
                }
                Date C = u3.g0.f34473r.C(obj4, startsWith, z10, find);
                if (C == null) {
                    C = h2.d0.nullDate();
                }
                return new q.b(aVar, C);
            case 12:
                return obj != null ? q.b.C(UUID.fromString(obj.toString())) : q.b.C(new UUID(0L, 0L));
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                return obj != null ? new q.b(aVar, obj) : new q.b(aVar, "");
            case 23:
                return new q.b(aVar, obj);
            default:
                throw new IllegalArgumentException(String.format("Unsupported type for value expression '%s'.", aVar));
        }
    }

    public static q.b f(r3.b bVar, String str, q.a aVar) {
        e3.h N;
        Object a10 = bVar.a(str);
        if (aVar == q.a.UNKNOWN && (N = bVar.N(str)) != null) {
            aVar = a(N.e());
        }
        e3.h k10 = k(bVar, str);
        q.b e10 = e(aVar, a10, k10);
        if (k10 != null) {
            e10.J(k10);
        }
        return e10;
    }

    private static Object g(q.b bVar, e3.h hVar) {
        return bVar.j().stripTrailingZeros().toPlainString();
    }

    public static Object h(q.b bVar, e3.h hVar) {
        if (bVar == null || bVar.p() == null) {
            return null;
        }
        switch (a.f28093a[bVar.o().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 24:
                return bVar.p();
            case 6:
            case 7:
                return g(bVar, null);
            case 8:
                return bVar.b().toString();
            case 9:
                return d(bVar);
            case 10:
            case 11:
                return c(bVar, hVar);
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                return bVar.l();
            case 23:
                return bVar.a();
            default:
                throw new IllegalArgumentException(String.format("Unexpected value (%s) for converting to entity format.", bVar));
        }
    }

    public static List i(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(h((q.b) it.next(), null));
        }
        return arrayList;
    }

    public static List j(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((q.b) it.next()).l());
        }
        return arrayList;
    }

    private static e3.h k(r3.b bVar, String str) {
        if (bVar == null) {
            return null;
        }
        e3.h N = bVar.N(str);
        return (N != null || bVar.D() == null) ? N : k(bVar.D().c(), str);
    }
}
