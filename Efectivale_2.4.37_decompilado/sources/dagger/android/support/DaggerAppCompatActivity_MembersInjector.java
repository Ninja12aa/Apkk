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
public final class DaggerAppCompatActivity_MembersInjector implements MembersInjector<b> {
    private final Provider<dagger.android.e> androidInjectorProvider;

    private DaggerAppCompatActivity_MembersInjector(Provider<dagger.android.e> provider) {
        this.androidInjectorProvider = provider;
    }

    public static MembersInjector<b> create(Provider<dagger.android.e> provider) {
        return new DaggerAppCompatActivity_MembersInjector(provider);
    }

    @InjectedFieldSignature
    public static void injectAndroidInjector(b bVar, dagger.android.e eVar) {
        throw null;
    }

    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        android.support.v4.media.session.a.a(obj);
        injectMembers((b) null);
    }

    public void injectMembers(b bVar) {
        injectAndroidInjector(bVar, (dagger.android.e) this.androidInjectorProvider.get());
    }
}
