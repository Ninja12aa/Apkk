package x5;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f15493a = new q0();

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f15494b = new ThreadLocal();

    private q0() {
    }

    public final c0 a() {
        ThreadLocal threadLocal = f15494b;
        c0 c0Var = (c0) threadLocal.get();
        if (c0Var == null) {
            c0 a7 = f0.a();
            threadLocal.set(a7);
            return a7;
        }
        return c0Var;
    }

    public final void b() {
        f15494b.set(null);
    }

    public final void c(c0 c0Var) {
        f15494b.set(c0Var);
    }
}
