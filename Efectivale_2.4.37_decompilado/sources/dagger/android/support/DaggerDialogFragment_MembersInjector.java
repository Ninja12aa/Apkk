package dagger.android.support;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
