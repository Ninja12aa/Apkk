package p8;

import aa.k;
import m8.a;
import n9.l;

/* loaded from: classes3.dex */
public abstract class a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final m8.a a(String str) {
        k.g(str, "receiver$0");
        switch (str.hashCode()) {
            case 109935:
                if (str.equals("off")) {
                    return a.d.f31233a;
                }
                return null;
            case 1628397:
                if (str.equals("50hz")) {
                    return a.b.f31231a;
                }
                return null;
            case 1658188:
                if (str.equals("60hz")) {
                    return a.c.f31232a;
                }
                return null;
            case 3005871:
                if (str.equals("auto")) {
                    return a.C0258a.f31230a;
                }
                return null;
            default:
                return null;
        }
    }

    public static final String b(m8.a aVar) {
        k.g(aVar, "receiver$0");
        if (k.a(aVar, a.C0258a.f31230a)) {
            return "auto";
        }
        if (k.a(aVar, a.b.f31231a)) {
            return "50hz";
        }
        if (k.a(aVar, a.c.f31232a)) {
            return "60hz";
        }
        if (k.a(aVar, a.d.f31233a)) {
            return "off";
        }
        throw new l();
    }
}
