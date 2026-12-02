package e1;

import com.google.android.datatransport.runtime.dagger.Lazy;
import javax.inject.Provider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements Provider, Lazy {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f11695c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Provider f11696a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f11697b = f11695c;

    private a(Provider provider) {
        this.f11696a = provider;
    }

    public static Provider a(Provider provider) {
        c.b(provider);
        if (provider instanceof a) {
            return provider;
        }
        return new a(provider);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj != f11695c) {
            if (obj == obj2) {
                return obj2;
            }
            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
        }
        return obj2;
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj;
        Object obj2 = this.f11697b;
        Object obj3 = f11695c;
        if (obj2 == obj3) {
            synchronized (this) {
                try {
                    obj = this.f11697b;
                    if (obj == obj3) {
                        obj = this.f11696a.get();
                        this.f11697b = b(this.f11697b, obj);
                        this.f11696a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return obj;
        }
        return obj2;
    }
}
