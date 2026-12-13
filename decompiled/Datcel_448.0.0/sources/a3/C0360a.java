package a3;

/* renamed from: a3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0360a implements w7.a {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f8416c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile InterfaceC0361b f8417a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f8418b;

    public static w7.a a(InterfaceC0361b interfaceC0361b) {
        if (interfaceC0361b instanceof C0360a) {
            return interfaceC0361b;
        }
        C0360a c0360a = new C0360a();
        c0360a.f8418b = f8416c;
        c0360a.f8417a = interfaceC0361b;
        return c0360a;
    }

    @Override // w7.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f8418b;
        Object obj3 = f8416c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f8418b;
                if (obj == obj3) {
                    obj = this.f8417a.get();
                    Object obj4 = this.f8418b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f8418b = obj;
                    this.f8417a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
