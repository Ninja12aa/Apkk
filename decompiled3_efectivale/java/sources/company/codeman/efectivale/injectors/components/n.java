package company.codeman.efectivale.injectors.components;

import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class n implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11186a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11187b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f11188c;

    private n(ConnectionModule connectionModule, Provider provider, Provider provider2) {
        this.f11186a = connectionModule;
        this.f11187b = provider;
        this.f11188c = provider2;
    }

    public static n a(ConnectionModule connectionModule, Provider provider, Provider provider2) {
        return new n(connectionModule, provider, provider2);
    }

    public static Retrofit c(ConnectionModule connectionModule, okhttp3.a aVar, u4.a aVar2) {
        return (Retrofit) dagger.internal.c.e(connectionModule.providesRetrofit(aVar, aVar2));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f11186a, (okhttp3.a) this.f11187b.get(), (u4.a) this.f11188c.get());
    }
}
