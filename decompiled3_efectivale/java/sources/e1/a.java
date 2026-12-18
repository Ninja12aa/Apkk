package e1;

import com.google.android.datatransport.runtime.dagger.Lazy;
import javax.inject.Provider;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a implements Provider, Lazy {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f11692c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Provider f11693a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f11694b = f11692c;

    private a(Provider provider) {
        this.f11693a = provider;
    }

    public static Provider a(Provider provider) {
        c.b(provider);
        if (provider instanceof a) {
            return provider;
        }
        return new a(provider);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj != f11692c) {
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
        Object obj2 = this.f11694b;
        Object obj3 = f11692c;
        if (obj2 == obj3) {
            synchronized (this) {
                try {
                    obj = this.f11694b;
                    if (obj == obj3) {
                        obj = this.f11693a.get();
                        this.f11694b = b(this.f11694b, obj);
                        this.f11693a = null;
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
