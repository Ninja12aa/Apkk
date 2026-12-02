package dagger.internal;

import dagger.Lazy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements Provider, Lazy {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f11631c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Provider f11632a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f11633b = f11631c;

    private b(Provider provider) {
        this.f11632a = provider;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.f11633b;
        if (obj == f11631c) {
            obj = this.f11632a.get();
            this.f11633b = c(this.f11633b, obj);
            this.f11632a = null;
        }
        return obj;
    }

    public static Provider b(Provider provider) {
        c.b(provider);
        if (provider instanceof b) {
            return provider;
        }
        return new b(provider);
    }

    private static Object c(Object obj, Object obj2) {
        if (obj != f11631c) {
            if (obj == obj2) {
                return obj2;
            }
            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
        }
        return obj2;
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj = this.f11633b;
        if (obj == f11631c) {
            return a();
        }
        return obj;
    }
}
