package dagger.internal;

import dagger.Lazy;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b implements Provider, Lazy {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f11628c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Provider f11629a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f11630b = f11628c;

    private b(Provider provider) {
        this.f11629a = provider;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.f11630b;
        if (obj == f11628c) {
            obj = this.f11629a.get();
            this.f11630b = c(this.f11630b, obj);
            this.f11629a = null;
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
        if (obj != f11628c) {
            if (obj == obj2) {
                return obj2;
            }
            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
        }
        return obj2;
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj = this.f11630b;
        if (obj == f11628c) {
            return a();
        }
        return obj;
    }
}
