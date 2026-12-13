package F2;

import J2.N;
import java.util.Set;
import q2.s;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f2240a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f2241b = t2.c.A("fb_mobile_purchase", "StartTrial", "Subscribe");

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean a() {
        Boolean bool;
        boolean booleanValue;
        f fVar = f.f2245a;
        if (O2.a.b(c.class)) {
            return false;
        }
        try {
            if (s.f(s.a()) || N.A()) {
                return false;
            }
            if (!O2.a.b(f.class)) {
                try {
                    if (f.f2246b == null) {
                        f.f2246b = Boolean.valueOf(fVar.a(s.a()) != null);
                    }
                    bool = f.f2246b;
                } catch (Throwable th) {
                    O2.a.a(th, f.class);
                }
                if (bool != null) {
                    booleanValue = bool.booleanValue();
                    return !booleanValue;
                }
            }
            booleanValue = false;
            if (!booleanValue) {
            }
        } catch (Throwable th2) {
            O2.a.a(th2, c.class);
            return false;
        }
    }
}
