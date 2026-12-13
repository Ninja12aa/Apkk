package Q7;

/* loaded from: classes.dex */
public abstract class C0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f5505a = new ThreadLocal();

    public static X a() {
        ThreadLocal threadLocal = f5505a;
        X x8 = (X) threadLocal.get();
        if (x8 != null) {
            return x8;
        }
        C0229i c0229i = new C0229i(Thread.currentThread());
        threadLocal.set(c0229i);
        return c0229i;
    }
}
