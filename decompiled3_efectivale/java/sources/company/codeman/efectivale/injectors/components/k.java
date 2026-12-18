package company.codeman.efectivale.injectors.components;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class k implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11180a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11181b;

    private k(ConnectionModule connectionModule, Provider provider) {
        this.f11180a = connectionModule;
        this.f11181b = provider;
    }

    public static k a(ConnectionModule connectionModule, Provider provider) {
        return new k(connectionModule, provider);
    }

    public static Interceptor c(ConnectionModule connectionModule, Context context) {
        return (Interceptor) dagger.internal.c.e(connectionModule.providesInterceptor(context));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Interceptor get() {
        return c(this.f11180a, (Context) this.f11181b.get());
    }
}
