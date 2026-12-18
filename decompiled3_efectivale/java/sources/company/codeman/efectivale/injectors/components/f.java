package company.codeman.efectivale.injectors.components;

import dagger.internal.Factory;
import dagger.internal.Provider;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11170a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11171b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f11172c;

    private f(ConnectionModule connectionModule, Provider provider, Provider provider2) {
        this.f11170a = connectionModule;
        this.f11171b = provider;
        this.f11172c = provider2;
    }

    public static f a(ConnectionModule connectionModule, Provider provider, Provider provider2) {
        return new f(connectionModule, provider, provider2);
    }

    public static okhttp3.a c(ConnectionModule connectionModule, a6.b bVar, Interceptor interceptor) {
        return (okhttp3.a) dagger.internal.c.e(connectionModule.provideOkHttpClient(bVar, interceptor));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public okhttp3.a get() {
        return c(this.f11170a, (a6.b) this.f11171b.get(), (Interceptor) this.f11172c.get());
    }
}
