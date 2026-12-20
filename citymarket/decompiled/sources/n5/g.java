package n5;

/* loaded from: classes.dex */
abstract class g {
    static h2.p a(String str, String str2, String str3, int i10) {
        Class b10 = x3.q.b(Object.class, str);
        if (b10 != null) {
            return new h2.p(b10, str2, str3, i10);
        }
        throw new IllegalStateException(String.format("%s class could not be loaded", str));
    }

    static com.genexus.xml.c b(String str, boolean z10) {
        Class b10 = x3.q.b(Object.class, str);
        if (b10 == null) {
            throw new IllegalStateException(String.format("%s class could not be loaded", str));
        }
        Object a10 = x3.q.a(b10, z10);
        if (a10 != null) {
            return (com.genexus.xml.c) a10;
        }
        throw new IllegalStateException(String.format("%s class could not be instantiated", str));
    }
}
