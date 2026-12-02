package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.CardManagementEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11176a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11177b;

    private i(ConnectionModule connectionModule, Provider provider) {
        this.f11176a = connectionModule;
        this.f11177b = provider;
    }

    public static i a(ConnectionModule connectionModule, Provider provider) {
        return new i(connectionModule, provider);
    }

    public static CardManagementEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (CardManagementEntity) dagger.internal.c.e(connectionModule.providesCardManagementEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardManagementEntity get() {
        return c(this.f11176a, (Retrofit) this.f11177b.get());
    }
}
