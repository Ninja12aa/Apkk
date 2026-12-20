package p8;

import aa.k;
import m8.b;
import n9.l;

/* loaded from: classes3.dex */
public abstract class b {
    public static final String a(m8.b bVar) {
        k.g(bVar, "receiver$0");
        if (k.a(bVar, b.d.f31237a)) {
            return "on";
        }
        if (k.a(bVar, b.c.f31236a)) {
            return "off";
        }
        if (k.a(bVar, b.a.f31234a)) {
            return "auto";
        }
        if (k.a(bVar, b.e.f31238a)) {
            return "torch";
        }
        if (k.a(bVar, b.C0259b.f31235a)) {
            return "red-eye";
        }
        throw new l();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final m8.b b(String str) {
        k.g(str, "receiver$0");
        switch (str.hashCode()) {
            case 3551:
                if (str.equals("on")) {
                    return b.d.f31237a;
                }
                return null;
            case 109935:
                if (str.equals("off")) {
                    return b.c.f31236a;
                }
                return null;
            case 3005871:
                if (str.equals("auto")) {
                    return b.a.f31234a;
                }
                return null;
            case 110547964:
                if (str.equals("torch")) {
                    return b.e.f31238a;
                }
                return null;
            case 1081542389:
                if (str.equals("red-eye")) {
                    return b.C0259b.f31235a;
                }
                return null;
            default:
                return null;
        }
    }
}
