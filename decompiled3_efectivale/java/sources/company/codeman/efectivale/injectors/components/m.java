package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.MovementsEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class m implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11184a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11185b;

    private m(ConnectionModule connectionModule, Provider provider) {
        this.f11184a = connectionModule;
        this.f11185b = provider;
    }

    public static m a(ConnectionModule connectionModule, Provider provider) {
        return new m(connectionModule, provider);
    }

    public static MovementsEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (MovementsEntity) dagger.internal.c.e(connectionModule.providesMovementsEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MovementsEntity get() {
        return c(this.f11184a, (Retrofit) this.f11185b.get());
    }
}
