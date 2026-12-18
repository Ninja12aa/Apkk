package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.LocationEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class l implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11182a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11183b;

    private l(ConnectionModule connectionModule, Provider provider) {
        this.f11182a = connectionModule;
        this.f11183b = provider;
    }

    public static l a(ConnectionModule connectionModule, Provider provider) {
        return new l(connectionModule, provider);
    }

    public static LocationEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (LocationEntity) dagger.internal.c.e(connectionModule.providesLocationEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationEntity get() {
        return c(this.f11182a, (Retrofit) this.f11183b.get());
    }
}
