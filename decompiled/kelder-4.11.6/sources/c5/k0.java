package c5;

/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f6617a = new ThreadLocal();

    public static L a() {
        ThreadLocal threadLocal = f6617a;
        L l6 = (L) threadLocal.get();
        if (l6 != null) {
            return l6;
        }
        C0750d c0750d = new C0750d(Thread.currentThread());
        threadLocal.set(c0750d);
        return c0750d;
    }
}
