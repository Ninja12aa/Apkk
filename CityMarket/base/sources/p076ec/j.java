package p076ec;

/* JADX INFO: compiled from: DatabaseWorkerPool.java */
/* JADX INFO: loaded from: classes3.dex */
public interface j {

    /* JADX INFO: compiled from: DatabaseWorkerPool.java */
    public class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f26946a;

        public a(j jVar, f fVar) {
            this.f26946a = fVar;
        }
    }

    void a(h hVar);

    default void b(f fVar, Runnable runnable) {
        a(new h(fVar == null ? null : new a(this, fVar), runnable));
    }

    void c();

    void start();
}
