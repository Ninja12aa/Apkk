package k4;

import java.math.BigDecimal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g extends Number {

    /* renamed from: b, reason: collision with root package name */
    private final String f13268b;

    public g(String str) {
        this.f13268b = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f13268b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        String str = this.f13268b;
        String str2 = ((g) obj).f13268b;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f13268b);
    }

    public int hashCode() {
        return this.f13268b.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f13268b);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f13268b);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f13268b).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f13268b);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f13268b).longValue();
        }
    }

    public String toString() {
        return this.f13268b;
    }
}
