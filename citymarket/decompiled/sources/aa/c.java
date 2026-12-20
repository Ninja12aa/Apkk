package aa;

import java.io.Serializable;

/* loaded from: classes3.dex */
public abstract class c implements fa.a, Serializable {

    /* renamed from: g, reason: collision with root package name */
    public static final Object f523g = a.f530a;

    /* renamed from: a, reason: collision with root package name */
    private transient fa.a f524a;

    /* renamed from: b, reason: collision with root package name */
    protected final Object f525b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f526c;

    /* renamed from: d, reason: collision with root package name */
    private final String f527d;

    /* renamed from: e, reason: collision with root package name */
    private final String f528e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f529f;

    private static class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        private static final a f530a = new a();

        private a() {
        }
    }

    protected c(Object obj, Class cls, String str, String str2, boolean z10) {
        this.f525b = obj;
        this.f526c = cls;
        this.f527d = str;
        this.f528e = str2;
        this.f529f = z10;
    }

    public fa.a a() {
        fa.a aVar = this.f524a;
        if (aVar != null) {
            return aVar;
        }
        fa.a d10 = d();
        this.f524a = d10;
        return d10;
    }

    protected abstract fa.a d();

    public Object e() {
        return this.f525b;
    }

    public fa.c f() {
        Class cls = this.f526c;
        if (cls == null) {
            return null;
        }
        return this.f529f ? v.c(cls) : v.b(cls);
    }

    protected fa.a g() {
        fa.a a10 = a();
        if (a10 != this) {
            return a10;
        }
        throw new y9.b();
    }

    public String getName() {
        return this.f527d;
    }

    public String i() {
        return this.f528e;
    }
}
