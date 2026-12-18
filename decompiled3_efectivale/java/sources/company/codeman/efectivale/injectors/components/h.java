package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.AdministrationEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class h implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11175a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11176b;

    private h(ConnectionModule connectionModule, Provider provider) {
        this.f11175a = connectionModule;
        this.f11176b = provider;
    }

    public static h a(ConnectionModule connectionModule, Provider provider) {
        return new h(connectionModule, provider);
    }

    public static AdministrationEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (AdministrationEntity) dagger.internal.c.e(connectionModule.providesAdministrationEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AdministrationEntity get() {
        return c(this.f11175a, (Retrofit) this.f11176b.get());
    }
}
