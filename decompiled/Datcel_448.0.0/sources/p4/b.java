package p4;

/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f14916c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile c f14917a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f14918b;

    public static c a(c cVar) {
        if (cVar instanceof b) {
            return cVar;
        }
        b bVar = new b();
        bVar.f14918b = f14916c;
        bVar.f14917a = cVar;
        return bVar;
    }

    @Override // p4.c
    public final Object zza() {
        Object obj;
        Object obj2 = this.f14918b;
        Object obj3 = f14916c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f14918b;
                if (obj == obj3) {
                    obj = this.f14917a.zza();
                    Object obj4 = this.f14918b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f14918b = obj;
                    this.f14917a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
