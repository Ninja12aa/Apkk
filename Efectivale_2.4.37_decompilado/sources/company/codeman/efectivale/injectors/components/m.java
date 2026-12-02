package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.LocationEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class m implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11183a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11184b;

    private m(ConnectionModule connectionModule, Provider provider) {
        this.f11183a = connectionModule;
        this.f11184b = provider;
    }

    public static m a(ConnectionModule connectionModule, Provider provider) {
        return new m(connectionModule, provider);
    }

    public static LocationEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (LocationEntity) dagger.internal.c.e(connectionModule.providesLocationEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationEntity get() {
        return c(this.f11183a, (Retrofit) this.f11184b.get());
    }
}
