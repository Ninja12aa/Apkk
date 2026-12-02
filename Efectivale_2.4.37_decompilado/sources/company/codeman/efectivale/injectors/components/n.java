package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.MovementsEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11185a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11186b;

    private n(ConnectionModule connectionModule, Provider provider) {
        this.f11185a = connectionModule;
        this.f11186b = provider;
    }

    public static n a(ConnectionModule connectionModule, Provider provider) {
        return new n(connectionModule, provider);
    }

    public static MovementsEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (MovementsEntity) dagger.internal.c.e(connectionModule.providesMovementsEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MovementsEntity get() {
        return c(this.f11185a, (Retrofit) this.f11186b.get());
    }
}
