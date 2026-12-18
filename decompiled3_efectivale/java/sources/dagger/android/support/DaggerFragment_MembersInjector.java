package dagger.android.support;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class DaggerFragment_MembersInjector implements MembersInjector<e> {
    private final Provider<dagger.android.e> androidInjectorProvider;

    private DaggerFragment_MembersInjector(Provider<dagger.android.e> provider) {
        this.androidInjectorProvider = provider;
    }

    public static MembersInjector<e> create(Provider<dagger.android.e> provider) {
        return new DaggerFragment_MembersInjector(provider);
    }

    @InjectedFieldSignature
    public static void injectAndroidInjector(e eVar, dagger.android.e eVar2) {
        eVar.androidInjector = eVar2;
    }

    public void injectMembers(e eVar) {
        injectAndroidInjector(eVar, (dagger.android.e) this.androidInjectorProvider.get());
    }
}
