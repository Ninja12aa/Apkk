package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.AdministrationEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11174a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11175b;

    private h(ConnectionModule connectionModule, Provider provider) {
        this.f11174a = connectionModule;
        this.f11175b = provider;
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
        return c(this.f11174a, (Retrofit) this.f11175b.get());
    }
}
