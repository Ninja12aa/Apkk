package I1;

import M1.T;
import java.util.Set;
import t1.s;
import t5.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f1462a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f1463b = v.c("fb_mobile_purchase", "StartTrial", "Subscribe");

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean a() {
        Boolean bool;
        boolean booleanValue;
        boolean z3;
        g gVar = g.f1467a;
        if (R1.a.b(b.class)) {
            return false;
        }
        try {
            if (s.f(s.a()) || T.w()) {
                return false;
            }
            if (!R1.a.b(g.class)) {
                try {
                    if (g.f1468b == null) {
                        if (gVar.a(s.a()) != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        g.f1468b = Boolean.valueOf(z3);
                    }
                    bool = g.f1468b;
                } catch (Throwable th) {
                    R1.a.a(th, g.class);
                }
                if (bool != null) {
                    booleanValue = bool.booleanValue();
                    if (booleanValue) {
                        return false;
                    }
                    return true;
                }
            }
            booleanValue = false;
            if (booleanValue) {
            }
        } catch (Throwable th2) {
            R1.a.a(th2, b.class);
            return false;
        }
    }
}
