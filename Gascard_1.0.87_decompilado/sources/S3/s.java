package S3;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s extends n {

    /* renamed from: H, reason: collision with root package name */
    public final Serializable f4070H;

    public s(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f4070H = bool;
    }

    public static boolean h(s sVar) {
        Serializable serializable = sVar.f4070H;
        if (serializable instanceof Number) {
            Number number = (Number) serializable;
            if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // S3.n
    public final boolean d() {
        Serializable serializable = this.f4070H;
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).booleanValue();
        }
        return Boolean.parseBoolean(f());
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s.class == obj.getClass()) {
                s sVar = (s) obj;
                Serializable serializable = sVar.f4070H;
                Serializable serializable2 = this.f4070H;
                if (serializable2 == null) {
                    if (serializable == null) {
                        return true;
                    }
                    return false;
                }
                if (h(this) && h(sVar)) {
                    if (g().longValue() == sVar.g().longValue()) {
                        return true;
                    }
                    return false;
                }
                if ((serializable2 instanceof Number) && (serializable instanceof Number)) {
                    double doubleValue = g().doubleValue();
                    double doubleValue2 = sVar.g().doubleValue();
                    if (doubleValue != doubleValue2) {
                        if (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2)) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return serializable2.equals(serializable);
            }
            return false;
        }
        return true;
    }

    @Override // S3.n
    public final String f() {
        Serializable serializable = this.f4070H;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return g().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final Number g() {
        Serializable serializable = this.f4070H;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new U3.k((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f4070H;
        if (serializable == null) {
            return 31;
        }
        if (h(this)) {
            doubleToLongBits = g().longValue();
        } else if (serializable instanceof Number) {
            doubleToLongBits = Double.doubleToLongBits(g().doubleValue());
        } else {
            return serializable.hashCode();
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public s(Number number) {
        Objects.requireNonNull(number);
        this.f4070H = number;
    }

    public s(String str) {
        Objects.requireNonNull(str);
        this.f4070H = str;
    }
}
