package company.codeman.efectivale.injectors.components;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;
import okhttp3.Interceptor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l implements Factory {

    /* renamed from: a, reason: collision with root package name */
    private final ConnectionModule f11181a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f11182b;

    private l(ConnectionModule connectionModule, Provider provider) {
        this.f11181a = connectionModule;
        this.f11182b = provider;
    }

    public static l a(ConnectionModule connectionModule, Provider provider) {
        return new l(connectionModule, provider);
    }

    public static Interceptor c(ConnectionModule connectionModule, Context context) {
        return (Interceptor) dagger.internal.c.e(connectionModule.providesInterceptor(context));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Interceptor get() {
        return c(this.f11181a, (Context) this.f11182b.get());
    }
}
