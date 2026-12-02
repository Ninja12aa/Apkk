package company.codeman.efectivale.injectors.components;

import dagger.internal.Factory;
import dagger.internal.Provider;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11169a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11170b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f11171c;

    private f(ConnectionModule connectionModule, Provider provider, Provider provider2) {
        this.f11169a = connectionModule;
        this.f11170b = provider;
        this.f11171c = provider2;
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
        return c(this.f11169a, (a6.b) this.f11170b.get(), (Interceptor) this.f11171c.get());
    }
}
