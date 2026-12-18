package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import javax.inject.Provider;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class MetadataBackendRegistry_Factory implements Factory<h> {
    private final Provider<Context> applicationContextProvider;
    private final Provider<g> creationContextFactoryProvider;

    public MetadataBackendRegistry_Factory(Provider<Context> provider, Provider<g> provider2) {
        this.applicationContextProvider = provider;
        this.creationContextFactoryProvider = provider2;
    }

    public static MetadataBackendRegistry_Factory create(Provider<Context> provider, Provider<g> provider2) {
        return new MetadataBackendRegistry_Factory(provider, provider2);
    }

    public static h newInstance(Context context, Object obj) {
        return new h(context, (g) obj);
    }

    @Override // javax.inject.Provider
    public h get() {
        return newInstance((Context) this.applicationContextProvider.get(), this.creationContextFactoryProvider.get());
    }
}
