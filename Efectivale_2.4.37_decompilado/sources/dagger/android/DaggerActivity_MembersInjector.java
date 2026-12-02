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
public final class DaggerActivity_MembersInjector implements MembersInjector<a> {
    private final Provider<e> androidInjectorProvider;

    private DaggerActivity_MembersInjector(Provider<e> provider) {
        this.androidInjectorProvider = provider;
    }

    public static MembersInjector<a> create(Provider<e> provider) {
        return new DaggerActivity_MembersInjector(provider);
    }

    @InjectedFieldSignature
    public static void injectAndroidInjector(a aVar, e eVar) {
        throw null;
    }

    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        android.support.v4.media.session.a.a(obj);
        injectMembers((a) null);
    }

    public void injectMembers(a aVar) {
        injectAndroidInjector(aVar, (e) this.androidInjectorProvider.get());
    }
}
