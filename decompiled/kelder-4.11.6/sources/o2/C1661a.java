package o2;

/* renamed from: o2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1661a implements E4.a {

    /* renamed from: U, reason: collision with root package name */
    public static final Object f11418U = new Object();

    /* renamed from: S, reason: collision with root package name */
    public volatile InterfaceC1662b f11419S;

    /* renamed from: T, reason: collision with root package name */
    public volatile Object f11420T;

    public static E4.a a(InterfaceC1662b interfaceC1662b) {
        if (interfaceC1662b instanceof C1661a) {
            return interfaceC1662b;
        }
        C1661a c1661a = new C1661a();
        c1661a.f11420T = f11418U;
        c1661a.f11419S = interfaceC1662b;
        return c1661a;
    }

    @Override // E4.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f11420T;
        Object obj3 = f11418U;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f11420T;
                if (obj == obj3) {
                    obj = this.f11419S.get();
                    Object obj4 = this.f11420T;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f11420T = obj;
                    this.f11419S = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
