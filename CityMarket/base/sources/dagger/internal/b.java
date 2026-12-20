package dagger.internal;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T> implements d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f26580c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile d<T> f26581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f26582b = f26580c;

    private b(d<T> dVar) {
        this.f26581a = dVar;
    }

    public static <T> d<T> a(d<T> dVar) {
        return dVar instanceof b ? dVar : new b(dVar);
    }

    @Deprecated
    public static d b(d dVar) {
        dVar.getClass();
        return a(dVar);
    }

    @Override // Yc.a
    public final T get() {
        T t10 = (T) this.f26582b;
        Object obj = f26580c;
        if (t10 == obj) {
            synchronized (this) {
                t10 = (T) this.f26582b;
                if (t10 == obj) {
                    t10 = this.f26581a.get();
                    Object obj2 = this.f26582b;
                    if (obj2 != obj && obj2 != t10) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t10 + ". This is likely due to a circular dependency.");
                    }
                    this.f26582b = t10;
                    this.f26581a = null;
                }
            }
        }
        return t10;
    }
}
