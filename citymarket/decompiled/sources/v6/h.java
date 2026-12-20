package v6;

import java.math.BigDecimal;
import java.math.MathContext;

/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    String f34724a;

    /* renamed from: b, reason: collision with root package name */
    BigDecimal f34725b;

    public h(String str) {
        this.f34724a = str;
    }

    public static h a(h hVar, h hVar2) {
        if (hVar.f34724a == null) {
            return new h(hVar.e().add(hVar2.e()));
        }
        return new h(hVar.f() + hVar2.f());
    }

    public static h b(h hVar, h hVar2) {
        if (hVar.f34724a == null) {
            return new h(hVar.e().divide(hVar2.e(), MathContext.DECIMAL128));
        }
        throw new IllegalArgumentException("Invalid operation: string / string");
    }

    public static boolean c(h hVar, h hVar2) {
        return hVar.f34724a == null ? hVar2.e() != null && hVar.e().doubleValue() == hVar2.e().doubleValue() : hVar.f().equals(hVar2.f());
    }

    public static h d() {
        return new h(new BigDecimal(0));
    }

    public static boolean g(h hVar, h hVar2) {
        if (hVar.f34724a == null) {
            return hVar.e().doubleValue() > hVar2.e().doubleValue();
        }
        throw new IllegalArgumentException("Invalid operation: string > string");
    }

    public static boolean h(h hVar, h hVar2) {
        if (hVar.f34724a == null) {
            return hVar.e().doubleValue() >= hVar2.e().doubleValue();
        }
        throw new IllegalArgumentException("Invalid operation: string >= string");
    }

    public static boolean k(h hVar, h hVar2) {
        if (hVar.f34724a == null) {
            return hVar.e().doubleValue() < hVar2.e().doubleValue();
        }
        throw new IllegalArgumentException("Invalid operation: string < string");
    }

    public static boolean l(h hVar, h hVar2) {
        if (hVar.f34724a == null) {
            return hVar2.e() != null && hVar.e().doubleValue() <= hVar2.e().doubleValue();
        }
        throw new IllegalArgumentException("Invalid operation: string <= string");
    }

    public static h m(h hVar, h hVar2) {
        if (hVar.f34724a == null) {
            return new h(hVar.e().multiply(hVar2.e()));
        }
        throw new IllegalArgumentException("Invalid operation: string * string");
    }

    public static boolean n(h hVar, h hVar2) {
        return hVar.f34724a == null ? hVar2.e() == null || hVar.e().doubleValue() != hVar2.e().doubleValue() : !hVar.f().equals(hVar2.f());
    }

    public static h o(h hVar, h hVar2) {
        if (hVar.f34724a == null) {
            return new h(hVar.e().subtract(hVar2.e()));
        }
        throw new IllegalArgumentException("Invalid operation: string - string");
    }

    public static h p() {
        return new h(new BigDecimal(1));
    }

    public BigDecimal e() {
        return this.f34725b;
    }

    public String f() {
        return this.f34724a;
    }

    public boolean i() {
        if (this.f34724a == null) {
            return e().doubleValue() == 0.0d;
        }
        throw new IllegalArgumentException("Invalid operation: isFalse(" + f() + ")");
    }

    public boolean j() {
        if (this.f34724a == null) {
            return e().doubleValue() != 0.0d;
        }
        throw new IllegalArgumentException("Invalid operation: isTrue(" + f() + ")");
    }

    public h(BigDecimal bigDecimal) {
        this.f34725b = bigDecimal;
    }
}
