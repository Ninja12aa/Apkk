package v4;

/* loaded from: classes.dex */
public final class g implements i {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f17128c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile h f17129a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f17130b;

    /* JADX WARN: Multi-variable type inference failed */
    public static g b(h hVar) {
        if (hVar instanceof g) {
            return (g) hVar;
        }
        g gVar = new g();
        gVar.f17130b = f17128c;
        gVar.f17129a = hVar;
        return gVar;
    }

    @Override // v4.i
    public final Object a() {
        Object obj;
        Object obj2 = this.f17130b;
        Object obj3 = f17128c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f17130b;
                if (obj == obj3) {
                    obj = this.f17129a.a();
                    Object obj4 = this.f17130b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f17130b = obj;
                    this.f17129a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
