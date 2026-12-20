package fe;

/* loaded from: classes3.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f27992a = new ge.b();

    /* renamed from: b, reason: collision with root package name */
    private final ge.a f27993b = new ge.b();

    /* renamed from: c, reason: collision with root package name */
    private final z f27994c;

    public i0(z zVar) {
        this.f27994c = new p(zVar);
    }

    private g0 a(Class cls) {
        if (this.f27993b.contains(cls)) {
            return null;
        }
        g0 g0Var = (g0) this.f27992a.a(cls);
        return g0Var != null ? g0Var : b(cls);
    }

    private g0 b(Class cls) {
        g0 a10 = this.f27994c.a(cls);
        if (a10 != null) {
            this.f27992a.b(cls, a10);
        } else {
            this.f27993b.b(cls, this);
        }
        return a10;
    }

    public Object c(String str, Class cls) {
        g0 a10 = a(cls);
        if (a10 != null) {
            return a10.a(str);
        }
        throw new h0("Transform of %s not supported", cls);
    }

    public boolean d(Class cls) {
        return a(cls) != null;
    }
}
