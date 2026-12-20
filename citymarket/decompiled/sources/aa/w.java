package aa;

/* loaded from: classes3.dex */
public class w {
    public fa.d a(j jVar) {
        return jVar;
    }

    public fa.b b(Class cls) {
        return new e(cls);
    }

    public fa.c c(Class cls, String str) {
        return new m(cls, str);
    }

    public fa.e d(n nVar) {
        return nVar;
    }

    public fa.f e(p pVar) {
        return pVar;
    }

    public String f(i iVar) {
        String obj = iVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String g(l lVar) {
        return f(lVar);
    }
}
