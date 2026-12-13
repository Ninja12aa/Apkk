package Z4;

/* loaded from: classes.dex */
public final class l implements B5.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f8155c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f8156a = f8155c;

    /* renamed from: b, reason: collision with root package name */
    public volatile B5.b f8157b;

    public l(B5.b bVar) {
        this.f8157b = bVar;
    }

    @Override // B5.b
    public final Object get() {
        Object obj;
        Object obj2 = this.f8156a;
        Object obj3 = f8155c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f8156a;
                if (obj == obj3) {
                    obj = this.f8157b.get();
                    this.f8156a = obj;
                    this.f8157b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
