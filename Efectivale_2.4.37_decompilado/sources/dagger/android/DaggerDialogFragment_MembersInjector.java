package dagger.android;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class DaggerDialogFragment_MembersInjector implements MembersInjector<c> {
    private final Provider<e> androidInjectorProvider;

    private DaggerDialogFragment_MembersInjector(Provider<e> provider) {
        this.androidInjectorProvider = provider;
    }

    public static MembersInjector<c> create(Provider<e> provider) {
        return new DaggerDialogFragment_MembersInjector(provider);
    }

    @InjectedFieldSignature
    public static void injectAndroidInjector(c cVar, e eVar) {
        throw null;
    }

    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        android.support.v4.media.session.a.a(obj);
        injectMembers((c) null);
    }

    public void injectMembers(c cVar) {
        injectAndroidInjector(cVar, (e) this.androidInjectorProvider.get());
    }
}
