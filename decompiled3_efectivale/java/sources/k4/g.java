package k4;

import java.math.BigDecimal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class g extends Number {

    /* renamed from: b, reason: collision with root package name */
    private final String f13265b;

    public g(String str) {
        this.f13265b = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f13265b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        String str = this.f13265b;
        String str2 = ((g) obj).f13265b;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f13265b);
    }

    public int hashCode() {
        return this.f13265b.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f13265b);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f13265b);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f13265b).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f13265b);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f13265b).longValue();
        }
    }

    public String toString() {
        return this.f13265b;
    }
}
