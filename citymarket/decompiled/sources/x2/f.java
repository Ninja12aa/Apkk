package x2;

/* loaded from: classes.dex */
public abstract class f {
    static e3.b a(e3.a aVar) {
        return e(aVar, "@assignVariable", "assignExpression");
    }

    static e3.b b(e3.a aVar) {
        return e(aVar, "@assignValue", "expression");
    }

    static e3.b c(String str, e3.a aVar) {
        return l3.m.o("", "", (t3.b) n5.d.a(t3.b.class, aVar.a(str)));
    }

    static boolean d(e3.a aVar, String... strArr) {
        for (String str : strArr) {
            if (aVar.a(str) == null) {
                return false;
            }
        }
        return true;
    }

    static e3.b e(e3.a aVar, String str, String str2) {
        return l3.m.o("", aVar.k(str), (t3.b) n5.d.a(t3.b.class, aVar.a(str2)));
    }
}
