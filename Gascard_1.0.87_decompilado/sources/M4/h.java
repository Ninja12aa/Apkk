package M4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface h {
    void a(f fVar);

    void b();

    default void c(e eVar, Runnable runnable) {
        A2.f fVar;
        if (eVar == null) {
            fVar = null;
        } else {
            fVar = new A2.f(12, eVar);
        }
        a(new f(fVar, runnable));
    }

    void start();
}
