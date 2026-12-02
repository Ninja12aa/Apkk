package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.AccessEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11172a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11173b;

    private g(ConnectionModule connectionModule, Provider provider) {
        this.f11172a = connectionModule;
        this.f11173b = provider;
    }

    public static g a(ConnectionModule connectionModule, Provider provider) {
        return new g(connectionModule, provider);
    }

    public static AccessEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (AccessEntity) dagger.internal.c.e(connectionModule.providesAccessEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AccessEntity get() {
        return c(this.f11172a, (Retrofit) this.f11173b.get());
    }
}
