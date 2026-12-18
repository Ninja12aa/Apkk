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
public final class DaggerDialogFragment_MembersInjector implements MembersInjector<d> {
    private final Provider<dagger.android.e> androidInjectorProvider;

    private DaggerDialogFragment_MembersInjector(Provider<dagger.android.e> provider) {
        this.androidInjectorProvider = provider;
    }

    public static MembersInjector<d> create(Provider<dagger.android.e> provider) {
        return new DaggerDialogFragment_MembersInjector(provider);
    }

    @InjectedFieldSignature
    public static void injectAndroidInjector(d dVar, dagger.android.e eVar) {
        dVar.androidInjector = eVar;
    }

    public void injectMembers(d dVar) {
        injectAndroidInjector(dVar, (dagger.android.e) this.androidInjectorProvider.get());
    }
}
