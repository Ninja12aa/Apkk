package company.codeman.efectivale.injectors.components;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11167a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11168b;

    private e(ConnectionModule connectionModule, Provider provider) {
        this.f11167a = connectionModule;
        this.f11168b = provider;
    }

    public static e a(ConnectionModule connectionModule, Provider provider) {
        return new e(connectionModule, provider);
    }

    public static a6.b c(ConnectionModule connectionModule, Application application) {
        return (a6.b) dagger.internal.c.e(connectionModule.provideOkHttpCache(application));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a6.b get() {
        return c(this.f11167a, (Application) this.f11168b.get());
    }
}
