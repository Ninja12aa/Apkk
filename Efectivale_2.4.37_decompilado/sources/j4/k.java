package j4;

import java.math.BigInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k extends f {

    /* renamed from: b, reason: collision with root package name */
    private final Object f13052b;

    public k(Boolean bool) {
        this.f13052b = k4.a.b(bool);
    }

    private static boolean l(k kVar) {
        Object obj = kVar.f13052b;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        if (!(number instanceof BigInteger) && !(number instanceof Long) && !(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f13052b == null) {
            if (kVar.f13052b == null) {
                return true;
            }
            return false;
        }
        if (l(this) && l(kVar)) {
            if (i().longValue() == kVar.i().longValue()) {
                return true;
            }
            return false;
        }
        Object obj2 = this.f13052b;
        if ((obj2 instanceof Number) && (kVar.f13052b instanceof Number)) {
            double doubleValue = i().doubleValue();
            double doubleValue2 = kVar.i().doubleValue();
            if (doubleValue == doubleValue2 || (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2))) {
                return true;
            }
            return false;
        }
        return obj2.equals(kVar.f13052b);
    }

    public boolean h() {
        if (k()) {
            return ((Boolean) this.f13052b).booleanValue();
        }
        return Boolean.parseBoolean(j());
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f13052b == null) {
            return 31;
        }
        if (l(this)) {
            doubleToLongBits = i().longValue();
        } else {
            Object obj = this.f13052b;
            if (obj instanceof Number) {
                doubleToLongBits = Double.doubleToLongBits(i().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public Number i() {
        Object obj = this.f13052b;
        if (obj instanceof String) {
            return new k4.g((String) obj);
        }
        return (Number) obj;
    }

    public String j() {
        if (m()) {
            return i().toString();
        }
        if (k()) {
            return ((Boolean) this.f13052b).toString();
        }
        return (String) this.f13052b;
    }

    public boolean k() {
        return this.f13052b instanceof Boolean;
    }

    public boolean m() {
        return this.f13052b instanceof Number;
    }

    public boolean n() {
        return this.f13052b instanceof String;
    }

    public k(Number number) {
        this.f13052b = k4.a.b(number);
    }

    public k(String str) {
        this.f13052b = k4.a.b(str);
    }
}
