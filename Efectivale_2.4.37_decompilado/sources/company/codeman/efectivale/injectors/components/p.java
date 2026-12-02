package company.codeman.efectivale.injectors.components;

import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11189a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11190b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f11191c;

    private p(ConnectionModule connectionModule, Provider provider, Provider provider2) {
        this.f11189a = connectionModule;
        this.f11190b = provider;
        this.f11191c = provider2;
    }

    public static p a(ConnectionModule connectionModule, Provider provider, Provider provider2) {
        return new p(connectionModule, provider, provider2);
    }

    public static Retrofit c(ConnectionModule connectionModule, okhttp3.a aVar, u4.a aVar2) {
        return (Retrofit) dagger.internal.c.e(connectionModule.providesRetrofit(aVar, aVar2));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Retrofit get() {
        return c(this.f11189a, (okhttp3.a) this.f11190b.get(), (u4.a) this.f11191c.get());
    }
}
