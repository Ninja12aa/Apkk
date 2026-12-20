package v4;

import com.artech.base.synchronization.GXOfflineDatabase;
import h2.y;
import h2.z;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public abstract class d {
    public static String a(String str) {
        if (h2.b.o() == null || h2.b.o().h() == null || !g0.f34473r.i(h2.b.o().h().c())) {
            return str;
        }
        return h2.b.o().h().c() + "." + str;
    }

    private static Object b(Class cls, String str) {
        return x3.q.a(x3.q.b(cls, a(str)), true);
    }

    private static Object c(Class cls, String str) {
        return x3.q.a(x3.q.b(cls, a(str)), false);
    }

    private static Object d(Class cls, String str, boolean z10) {
        if (z10) {
            str = a(str);
        }
        return x3.q.a(x3.q.b(cls, str), false);
    }

    public static b2.f e(String str) {
        String str2;
        if (str.contains(".")) {
            int lastIndexOf = str.lastIndexOf(".");
            StringBuilder sb2 = new StringBuilder();
            int i10 = lastIndexOf + 1;
            sb2.append(str.substring(0, i10).toLowerCase());
            sb2.append("Sdt");
            sb2.append(str.substring(i10));
            str2 = sb2.toString();
        } else {
            str2 = "Sdt" + str;
        }
        return (b2.f) c(b2.f.class, str2);
    }

    public static y f(String str) {
        return (y) c(y.class, str.toLowerCase() + "");
    }

    public static b2.g g(String str) {
        return h("", str);
    }

    public static b2.g h(String str, String str2) {
        boolean z10;
        String lowerCase = str2.toLowerCase();
        if (v.d(str)) {
            lowerCase = str + "." + lowerCase;
            z10 = false;
        } else {
            z10 = true;
        }
        return (b2.g) d(b2.g.class, lowerCase, z10);
    }

    public static z i() {
        String I = g0.f34456a.get().I();
        if (I != null && I.contains(".")) {
            int lastIndexOf = I.lastIndexOf(".");
            StringBuilder sb2 = new StringBuilder();
            int i10 = lastIndexOf + 1;
            sb2.append(I.substring(0, i10).toLowerCase());
            sb2.append(I.substring(i10));
            I = sb2.toString();
        }
        String str = I + "_Reorganization";
        g0.f34465j.b("trying to create " + str);
        z zVar = (z) b(z.class, str);
        if (zVar != null) {
            return zVar;
        }
        g0.f34465j.b("trying to create Reorganization");
        return (z) b(z.class, "Reorganization");
    }

    public static GXOfflineDatabase j(String str) {
        return (GXOfflineDatabase) c(GXOfflineDatabase.class, str);
    }
}
