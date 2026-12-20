package aa;

/* loaded from: classes3.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private static final w f548a;

    /* renamed from: b, reason: collision with root package name */
    private static final fa.b[] f549b;

    static {
        w wVar = null;
        try {
            wVar = (w) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (wVar == null) {
            wVar = new w();
        }
        f548a = wVar;
        f549b = new fa.b[0];
    }

    public static fa.d a(j jVar) {
        return f548a.a(jVar);
    }

    public static fa.b b(Class cls) {
        return f548a.b(cls);
    }

    public static fa.c c(Class cls) {
        return f548a.c(cls, "");
    }

    public static fa.c d(Class cls, String str) {
        return f548a.c(cls, str);
    }

    public static fa.e e(n nVar) {
        return f548a.d(nVar);
    }

    public static fa.f f(p pVar) {
        return f548a.e(pVar);
    }

    public static String g(i iVar) {
        return f548a.f(iVar);
    }

    public static String h(l lVar) {
        return f548a.g(lVar);
    }
}
