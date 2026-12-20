package p008a8;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements e<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f10599c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile e<T> f10600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f10601b = f10599c;

    private a(e<T> eVar) {
        this.f10600a = eVar;
    }

    public static e a(b bVar) {
        bVar.getClass();
        return bVar instanceof a ? bVar : new a(bVar);
    }

    @Override // Yc.a
    public final T get() {
        T t10 = (T) this.f10601b;
        Object obj = f10599c;
        if (t10 == obj) {
            synchronized (this) {
                t10 = (T) this.f10601b;
                if (t10 == obj) {
                    t10 = this.f10600a.get();
                    Object obj2 = this.f10601b;
                    if (obj2 != obj && obj2 != t10) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t10 + ". This is likely due to a circular dependency.");
                    }
                    this.f10601b = t10;
                    this.f10600a = null;
                }
            }
        }
        return t10;
    }
}
