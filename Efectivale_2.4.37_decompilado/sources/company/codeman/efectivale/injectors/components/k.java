package company.codeman.efectivale.injectors.components;

import company.codeman.efectivale.connection.entities.ExpensesEntity;
import dagger.internal.Factory;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11179a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11180b;

    private k(ConnectionModule connectionModule, Provider provider) {
        this.f11179a = connectionModule;
        this.f11180b = provider;
    }

    public static k a(ConnectionModule connectionModule, Provider provider) {
        return new k(connectionModule, provider);
    }

    public static ExpensesEntity c(ConnectionModule connectionModule, Retrofit retrofit) {
        return (ExpensesEntity) dagger.internal.c.e(connectionModule.providesExpensesEntity(retrofit));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExpensesEntity get() {
        return c(this.f11179a, (Retrofit) this.f11180b.get());
    }
}
