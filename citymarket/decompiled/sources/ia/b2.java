package ia;

/* loaded from: classes3.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    public static final b2 f29373a = new b2();

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f29374b = new ThreadLocal();

    private b2() {
    }

    public final x0 a() {
        return (x0) f29374b.get();
    }

    public final x0 b() {
        ThreadLocal threadLocal = f29374b;
        x0 x0Var = (x0) threadLocal.get();
        if (x0Var != null) {
            return x0Var;
        }
        x0 a10 = a1.a();
        threadLocal.set(a10);
        return a10;
    }

    public final void c() {
        f29374b.set(null);
    }

    public final void d(x0 x0Var) {
        f29374b.set(x0Var);
    }
}
