package company.codeman.efectivale.injectors.components;

import dagger.internal.Factory;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class j implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11179a;

    private j(ConnectionModule connectionModule) {
        this.f11179a = connectionModule;
    }

    public static j a(ConnectionModule connectionModule) {
        return new j(connectionModule);
    }

    public static u4.a c(ConnectionModule connectionModule) {
        return (u4.a) dagger.internal.c.e(connectionModule.providesDataConfiguration());
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u4.a get() {
        return c(this.f11179a);
    }
}
