package g3;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public interface q extends Serializable {

    public enum a {
        UNKNOWN,
        STRING,
        INTEGER,
        DOUBLE,
        DECIMAL,
        BOOLEAN,
        DATE,
        DATETIME,
        TIME,
        GUID,
        GEOPOINT,
        GEOLINE,
        GEOPOLYGON,
        GEOGRAPHY,
        IMAGE,
        AUDIO,
        VIDEO,
        BLOB,
        BLOBFILE,
        CONTROL,
        SDT,
        BC,
        BC_LEVEL,
        ENTITYLIST,
        COLLECTION,
        PANEL,
        EXTERNAL_OBJECT,
        SUPER_APP_API,
        OBJECT_LINK,
        DIRECTORY,
        DOMAIN,
        OBJECT,
        WAIT,
        FAIL;

        boolean b() {
            return this == DATE || this == DATETIME || this == TIME;
        }

        boolean c() {
            return this == DECIMAL || this == INTEGER;
        }

        boolean d() {
            return this == COLLECTION;
        }

        boolean e() {
            return this == STRING || this == INTEGER || this == DECIMAL || this == BOOLEAN || this == DATE || this == DATETIME || this == TIME || this == GUID || this == GEOPOINT || this == GEOLINE || this == GEOPOLYGON || this == GEOGRAPHY || this == IMAGE || this == AUDIO || this == VIDEO || this == BLOB || this == BLOBFILE;
        }
    }

    public static class b {

        /* renamed from: e, reason: collision with root package name */
        public static final b f28082e = new b(a.UNKNOWN, null);

        /* renamed from: f, reason: collision with root package name */
        public static final b f28083f = new b(a.WAIT, null);

        /* renamed from: g, reason: collision with root package name */
        public static final b f28084g = new b(a.FAIL, null);

        /* renamed from: a, reason: collision with root package name */
        private final Object f28085a;

        /* renamed from: b, reason: collision with root package name */
        private final a f28086b;

        /* renamed from: c, reason: collision with root package name */
        private e3.h f28087c;

        /* renamed from: d, reason: collision with root package name */
        private String f28088d;

        public b(a aVar, Object obj) {
            this.f28086b = aVar;
            this.f28085a = obj;
        }

        public static b A(c3.g gVar) {
            return new b(a.FAIL, gVar);
        }

        public static b B(String str) {
            if (str == null) {
                str = "";
            }
            return new b(a.GEOPOINT, str);
        }

        public static b C(UUID uuid) {
            return new b(a.GUID, uuid);
        }

        public static b D(String str) {
            if (str == null) {
                str = "";
            }
            return new b(a.IMAGE, str);
        }

        public static b E(long j10) {
            return new b(a.INTEGER, new BigDecimal(j10));
        }

        public static b F(r3.b bVar) {
            return new b(a.SDT, bVar);
        }

        public static b G(String str) {
            if (str == null) {
                str = "";
            }
            return new b(a.STRING, str);
        }

        public static b H(Object obj) {
            b K = K(obj);
            if (K != null) {
                return K;
            }
            throw new IllegalArgumentException(String.format("Could not guess value type for '%s'.", obj));
        }

        public static b I(Object obj) {
            b K = K(obj);
            return K != null ? K : new b(a.OBJECT, obj);
        }

        private static b K(Object obj) {
            if (obj instanceof String) {
                return G((String) obj);
            }
            if (obj instanceof Integer) {
                return E(((Integer) obj).intValue());
            }
            if (obj instanceof Long) {
                return E(((Long) obj).intValue());
            }
            if (obj instanceof Short) {
                return E(((Short) obj).intValue());
            }
            if (obj instanceof BigDecimal) {
                return w((BigDecimal) obj);
            }
            if (obj instanceof Double) {
                return w(BigDecimal.valueOf(((Double) obj).doubleValue()));
            }
            if (obj instanceof Boolean) {
                return t(((Boolean) obj).booleanValue());
            }
            if (obj instanceof Date) {
                return v((Date) obj);
            }
            if (obj instanceof p3.j) {
                return G(((p3.j) obj).getName());
            }
            if (obj instanceof r3.b) {
                return F((r3.b) obj);
            }
            if (obj instanceof Collection) {
                return new b(a.COLLECTION, obj);
            }
            if (obj instanceof com.genexus.android.core.externalapi.h) {
                return new b(a.EXTERNAL_OBJECT, obj);
            }
            return null;
        }

        public static b r(r3.b bVar) {
            return new b(a.BC, bVar);
        }

        public static b s(r3.b bVar) {
            return new b(a.BC_LEVEL, bVar);
        }

        public static b t(boolean z10) {
            return new b(a.BOOLEAN, Boolean.valueOf(z10));
        }

        public static b u(r3.a aVar) {
            return new b(a.COLLECTION, aVar);
        }

        public static b v(Date date) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            int i10 = calendar.get(5);
            int i11 = calendar.get(2);
            int i12 = calendar.get(1);
            if (i10 == 1 && i11 == 0 && i12 == 1) {
                return new b(a.TIME, date);
            }
            return (calendar.get(11) == 0 && calendar.get(12) == 0 && calendar.get(13) == 0) ? new b(a.DATE, date) : new b(a.DATETIME, date);
        }

        public static b w(BigDecimal bigDecimal) {
            return new b(a.DECIMAL, bigDecimal);
        }

        public static b x(String str) {
            if (str == null) {
                str = "";
            }
            return new b(a.DIRECTORY, str);
        }

        public static b y(String str) {
            if (str == null) {
                str = "";
            }
            return new b(a.DOMAIN, str);
        }

        public static b z(double d10) {
            return new b(a.DOUBLE, Double.valueOf(d10));
        }

        public void J(e3.h hVar) {
            this.f28087c = hVar;
            this.f28088d = hVar.T0();
        }

        public com.genexus.android.core.externalapi.h a() {
            return (com.genexus.android.core.externalapi.h) this.f28085a;
        }

        public Boolean b() {
            Object obj = this.f28085a;
            if (obj instanceof String) {
                return Boolean.valueOf(u3.g0.f34473r.y((String) obj, false));
            }
            if (obj instanceof BigDecimal) {
                return Boolean.valueOf(((BigDecimal) obj).intValue() != 0);
            }
            return (Boolean) obj;
        }

        public r3.a c() {
            return (r3.a) this.f28085a;
        }

        public Date d() {
            Date date = (Date) this.f28085a;
            a aVar = this.f28086b;
            return aVar == a.DATE ? h2.d0.resetTime(date) : aVar == a.TIME ? h2.d0.resetDate(date) : date;
        }

        public double e(double d10) {
            Object obj = this.f28085a;
            return obj instanceof String ? u3.g0.f34473r.u((String) obj, d10) : obj instanceof BigDecimal ? ((BigDecimal) obj).doubleValue() : ((Double) obj).doubleValue();
        }

        public r3.b f() {
            Object obj = this.f28085a;
            return (r3.b) ((!(obj instanceof r3.f) || ((r3.f) obj).size() == 0) ? this.f28085a : ((r3.f) this.f28085a).get(0));
        }

        public UUID g() {
            return (UUID) this.f28085a;
        }

        public int h() {
            return i(0);
        }

        public int i(int i10) {
            Object obj = this.f28085a;
            return obj instanceof String ? u3.g0.f34473r.t((String) obj, i10) : ((BigDecimal) obj).intValue();
        }

        public BigDecimal j() {
            Object obj = this.f28085a;
            if (obj instanceof String) {
                return u3.g0.f34473r.d((String) obj);
            }
            BigDecimal bigDecimal = (BigDecimal) obj;
            return this.f28086b == a.INTEGER ? new BigDecimal(bigDecimal.longValue()) : bigDecimal;
        }

        public c3.g k() {
            return (c3.g) this.f28085a;
        }

        public String l() {
            return this.f28085a.toString();
        }

        public e3.h m() {
            return this.f28087c;
        }

        public String n() {
            if (!x3.v.d(this.f28088d)) {
                this.f28088d = t.c(this);
            }
            return this.f28088d;
        }

        public a o() {
            return this.f28086b;
        }

        public Object p() {
            return this.f28085a;
        }

        public boolean q() {
            a aVar = this.f28086b;
            return aVar == a.WAIT || aVar == a.FAIL;
        }

        public String toString() {
            return String.format("[%s: %s]", this.f28086b, this.f28085a);
        }
    }

    void C(HashMap hashMap);

    b J(c0 c0Var);

    boolean U0();
}
