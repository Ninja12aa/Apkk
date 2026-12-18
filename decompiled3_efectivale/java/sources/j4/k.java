package j4;

import java.math.BigInteger;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class k extends f {

    /* renamed from: b, reason: collision with root package name */
    private final Object f13049b;

    public k(Boolean bool) {
        this.f13049b = k4.a.b(bool);
    }

    private static boolean l(k kVar) {
        Object obj = kVar.f13049b;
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
        if (this.f13049b == null) {
            if (kVar.f13049b == null) {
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
        Object obj2 = this.f13049b;
        if ((obj2 instanceof Number) && (kVar.f13049b instanceof Number)) {
            double doubleValue = i().doubleValue();
            double doubleValue2 = kVar.i().doubleValue();
            if (doubleValue == doubleValue2 || (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2))) {
                return true;
            }
            return false;
        }
        return obj2.equals(kVar.f13049b);
    }

    public boolean h() {
        if (k()) {
            return ((Boolean) this.f13049b).booleanValue();
        }
        return Boolean.parseBoolean(j());
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f13049b == null) {
            return 31;
        }
        if (l(this)) {
            doubleToLongBits = i().longValue();
        } else {
            Object obj = this.f13049b;
            if (obj instanceof Number) {
                doubleToLongBits = Double.doubleToLongBits(i().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public Number i() {
        Object obj = this.f13049b;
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
            return ((Boolean) this.f13049b).toString();
        }
        return (String) this.f13049b;
    }

    public boolean k() {
        return this.f13049b instanceof Boolean;
    }

    public boolean m() {
        return this.f13049b instanceof Number;
    }

    public boolean n() {
        return this.f13049b instanceof String;
    }

    public k(Number number) {
        this.f13049b = k4.a.b(number);
    }

    public k(String str) {
        this.f13049b = k4.a.b(str);
    }
}
