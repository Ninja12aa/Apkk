package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.ReceiptsEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11187a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11188b;

    private o(ConnectionModule connectionModule, Provider provider) {
        this.f11187a = connectionModule;
        this.f11188b = provider;
    }

    public static o a(ConnectionModule connectionModule, Provider provider) {
        return new o(connectionModule, provider);
    }

    public static ReceiptsEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (ReceiptsEntity) dagger.internal.c.e(connectionModule.providesReceiptsEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ReceiptsEntity get() {
        return c(this.f11187a, (Retrofit) this.f11188b.get());
    }
}
