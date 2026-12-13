package D6;

/* loaded from: classes.dex */
public interface h {
    void a(f fVar);

    void b();

    default void c(e eVar, Runnable runnable) {
        a(new f(eVar == null ? null : new L5.c(eVar), runnable));
    }

    void start();
}
