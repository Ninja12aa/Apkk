package Z4;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f10210c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile d<T> f10211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f10212b = f10210c;

    private a(d<T> dVar) {
        this.f10211a = dVar;
    }

    public static d a(b bVar) {
        bVar.getClass();
        return bVar instanceof a ? bVar : new a(bVar);
    }

    @Override // Yc.a
    public final T get() {
        T t10 = (T) this.f10212b;
        Object obj = f10210c;
        if (t10 == obj) {
            synchronized (this) {
                t10 = (T) this.f10212b;
                if (t10 == obj) {
                    t10 = this.f10211a.get();
                    Object obj2 = this.f10212b;
                    if (obj2 != obj && obj2 != t10) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t10 + ". This is likely due to a circular dependency.");
                    }
                    this.f10212b = t10;
                    this.f10211a = null;
                }
            }
        }
        return t10;
    }
}
