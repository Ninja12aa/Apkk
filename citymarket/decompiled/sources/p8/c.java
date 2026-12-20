package p8;

import aa.k;
import m8.c;
import n9.l;

/* loaded from: classes3.dex */
public abstract class c {
    public static final String a(m8.c cVar) {
        k.g(cVar, "receiver$0");
        if (k.a(cVar, c.d.f31242a)) {
            return "edof";
        }
        if (k.a(cVar, c.a.f31239a)) {
            return "auto";
        }
        if (k.a(cVar, c.g.f31245a)) {
            return "macro";
        }
        if (k.a(cVar, c.e.f31243a)) {
            return "fixed";
        }
        if (k.a(cVar, c.f.f31244a)) {
            return "infinity";
        }
        if (k.a(cVar, c.C0260c.f31241a)) {
            return "continuous-video";
        }
        if (k.a(cVar, c.b.f31240a)) {
            return "continuous-picture";
        }
        throw new l();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final m8.c b(String str) {
        k.g(str, "receiver$0");
        switch (str.hashCode()) {
            case -194628547:
                if (str.equals("continuous-video")) {
                    return c.C0260c.f31241a;
                }
                return null;
            case 3005871:
                if (str.equals("auto")) {
                    return c.a.f31239a;
                }
                return null;
            case 3108534:
                if (str.equals("edof")) {
                    return c.d.f31242a;
                }
                return null;
            case 97445748:
                if (str.equals("fixed")) {
                    return c.e.f31243a;
                }
                return null;
            case 103652300:
                if (str.equals("macro")) {
                    return c.g.f31245a;
                }
                return null;
            case 173173288:
                if (str.equals("infinity")) {
                    return c.f.f31244a;
                }
                return null;
            case 910005312:
                if (str.equals("continuous-picture")) {
                    return c.b.f31240a;
                }
                return null;
            default:
                return null;
        }
    }
}
