package P5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f3800a = new ThreadLocal();

    public static K a() {
        ThreadLocal threadLocal = f3800a;
        K k6 = (K) threadLocal.get();
        if (k6 == null) {
            C0584d c0584d = new C0584d(Thread.currentThread());
            threadLocal.set(c0584d);
            return c0584d;
        }
        return k6;
    }
}
