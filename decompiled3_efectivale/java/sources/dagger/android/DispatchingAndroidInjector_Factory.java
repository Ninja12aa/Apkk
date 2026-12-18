package dagger.android;

import dagger.android.AndroidInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class DispatchingAndroidInjector_Factory<T> implements Factory<e> {
    private final Provider<Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>>> injectorFactoriesWithClassKeysProvider;
    private final Provider<Map<String, javax.inject.Provider<AndroidInjector.Factory<?>>>> injectorFactoriesWithStringKeysProvider;

    private DispatchingAndroidInjector_Factory(Provider<Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>>> provider, Provider<Map<String, javax.inject.Provider<AndroidInjector.Factory<?>>>> provider2) {
        this.injectorFactoriesWithClassKeysProvider = provider;
        this.injectorFactoriesWithStringKeysProvider = provider2;
    }

    public static <T> DispatchingAndroidInjector_Factory<T> create(Provider<Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>>> provider, Provider<Map<String, javax.inject.Provider<AndroidInjector.Factory<?>>>> provider2) {
        return new DispatchingAndroidInjector_Factory<>(provider, provider2);
    }

    public static <T> e newInstance(Map<Class<?>, javax.inject.Provider<AndroidInjector.Factory<?>>> map, Map<String, javax.inject.Provider<AndroidInjector.Factory<?>>> map2) {
        return new e(map, map2);
    }

    @Override // javax.inject.Provider
    public e get() {
        return newInstance((Map) this.injectorFactoriesWithClassKeysProvider.get(), (Map) this.injectorFactoriesWithStringKeysProvider.get());
    }
}
