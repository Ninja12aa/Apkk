package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.AccessEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class g implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11173a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11174b;

    private g(ConnectionModule connectionModule, Provider provider) {
        this.f11173a = connectionModule;
        this.f11174b = provider;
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
        return c(this.f11173a, (Retrofit) this.f11174b.get());
    }
}
