package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.CardManagementEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class i implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11177a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11178b;

    private i(ConnectionModule connectionModule, Provider provider) {
        this.f11177a = connectionModule;
        this.f11178b = provider;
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
        return c(this.f11177a, (Retrofit) this.f11178b.get());
    }
}
