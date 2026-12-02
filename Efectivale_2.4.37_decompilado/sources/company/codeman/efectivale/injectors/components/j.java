package company.codeman.efectivale.injectors.components;

import dagger.internal.Factory;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11178a;

    private j(ConnectionModule connectionModule) {
        this.f11178a = connectionModule;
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
        return c(this.f11178a);
    }
}
