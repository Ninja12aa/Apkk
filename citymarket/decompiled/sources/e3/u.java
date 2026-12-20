package e3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class u implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final u f27216c = c(0);

    /* renamed from: d, reason: collision with root package name */
    public static final u f27217d = b(100.0f);

    /* renamed from: a, reason: collision with root package name */
    public final a f27218a;

    /* renamed from: b, reason: collision with root package name */
    public final float f27219b;

    public enum a {
        PERCENT,
        PIXELS
    }

    private u(a aVar, float f10) {
        this.f27218a = aVar;
        this.f27219b = f10;
    }

    public static u a(String str) {
        String trim;
        if (!x3.v.d(str)) {
            return null;
        }
        if (str.endsWith("%")) {
            trim = str.replace("%", "").trim();
            Float j10 = u3.g0.f34473r.j(trim);
            if (j10 != null) {
                return b(j10.floatValue());
            }
        } else {
            trim = str.replace("dip", "").trim();
            Integer o10 = u3.g0.f34473r.o(trim);
            if (o10 != null) {
                return c(u3.g0.f34458c.f(o10.intValue()));
            }
        }
        u3.g0.f34465j.d(String.format("Could not parse dimension value '%s'.", trim));
        return null;
    }

    public static u b(float f10) {
        return new u(a.PERCENT, f10);
    }

    public static u c(int i10) {
        return new u(a.PIXELS, i10);
    }

    public static float d(u uVar, float f10) {
        a aVar = uVar.f27218a;
        a aVar2 = a.PIXELS;
        float f11 = uVar.f27219b;
        return aVar == aVar2 ? f11 : x3.h.b(f10, f11);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f27218a == uVar.f27218a && this.f27219b == uVar.f27219b;
    }

    public int hashCode() {
        return this.f27218a.hashCode() ^ Float.valueOf(this.f27219b).hashCode();
    }

    public String toString() {
        return this.f27218a == a.PERCENT ? String.format("%s%%", Integer.valueOf((int) this.f27219b)) : String.format("%spx", Integer.valueOf((int) this.f27219b));
    }
}
