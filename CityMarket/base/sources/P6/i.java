package P6;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f5941c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile l f5942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f5943b = f5941c;

    private i(l lVar) {
        this.f5942a = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static i b(j jVar) {
        return jVar instanceof i ? (i) jVar : new i(jVar);
    }

    @Override // P6.l
    public final Object a() {
        Object objA = this.f5943b;
        Object obj = f5941c;
        if (objA == obj) {
            synchronized (this) {
                try {
                    objA = this.f5943b;
                    if (objA == obj) {
                        objA = this.f5942a.a();
                        Object obj2 = this.f5943b;
                        if (obj2 != obj && obj2 != objA) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + objA + ". This is likely due to a circular dependency.");
                        }
                        this.f5943b = objA;
                        this.f5942a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return objA;
    }
}
