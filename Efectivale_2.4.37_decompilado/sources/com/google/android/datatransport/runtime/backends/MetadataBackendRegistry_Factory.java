package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import javax.inject.Provider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
