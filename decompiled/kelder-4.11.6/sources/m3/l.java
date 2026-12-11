package m3;

/* loaded from: classes.dex */
public final class l implements j {

    /* renamed from: V, reason: collision with root package name */
    public static final com.google.firebase.c f10940V = new com.google.firebase.c(15);

    /* renamed from: S, reason: collision with root package name */
    public final Object f10941S = new Object();

    /* renamed from: T, reason: collision with root package name */
    public volatile j f10942T;

    /* renamed from: U, reason: collision with root package name */
    public Object f10943U;

    public l(j jVar) {
        jVar.getClass();
        this.f10942T = jVar;
    }

    @Override // m3.j
    public final Object get() {
        j jVar = this.f10942T;
        com.google.firebase.c cVar = f10940V;
        if (jVar != cVar) {
            synchronized (this.f10941S) {
                try {
                    if (this.f10942T != cVar) {
                        Object obj = this.f10942T.get();
                        this.f10943U = obj;
                        this.f10942T = cVar;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f10943U;
    }

    public final String toString() {
        Object obj = this.f10942T;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f10940V) {
            obj = "<supplier that returned " + this.f10943U + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
