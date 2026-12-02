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
public final class DaggerAppCompatDialogFragment_MembersInjector implements MembersInjector<c> {
    private final Provider<dagger.android.e> androidInjectorProvider;

    private DaggerAppCompatDialogFragment_MembersInjector(Provider<dagger.android.e> provider) {
        this.androidInjectorProvider = provider;
    }

    public static MembersInjector<c> create(Provider<dagger.android.e> provider) {
        return new DaggerAppCompatDialogFragment_MembersInjector(provider);
    }

    @InjectedFieldSignature
    public static void injectAndroidInjector(c cVar, dagger.android.e eVar) {
        cVar.androidInjector = eVar;
    }

    public void injectMembers(c cVar) {
        injectAndroidInjector(cVar, (dagger.android.e) this.androidInjectorProvider.get());
    }
}
