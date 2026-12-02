package x5;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f15507a = new q0();

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f15508b = new ThreadLocal();

    private q0() {
    }

    public final c0 a() {
        ThreadLocal threadLocal = f15508b;
        c0 c0Var = (c0) threadLocal.get();
        if (c0Var == null) {
            c0 a7 = f0.a();
            threadLocal.set(a7);
            return a7;
        }
        return c0Var;
    }

    public final void b() {
        f15508b.set(null);
    }

    public final void c(c0 c0Var) {
        f15508b.set(c0Var);
    }
}
