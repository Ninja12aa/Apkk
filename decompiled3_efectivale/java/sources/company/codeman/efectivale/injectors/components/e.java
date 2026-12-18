package company.codeman.efectivale.injectors.components;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class e implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11168a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11169b;

    private e(ConnectionModule connectionModule, Provider provider) {
        this.f11168a = connectionModule;
        this.f11169b = provider;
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
        return c(this.f11168a, (Application) this.f11169b.get());
    }
}
