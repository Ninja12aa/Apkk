package dagger.android;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class DaggerFragment_MembersInjector implements MembersInjector<d> {
    private final Provider<e> androidInjectorProvider;

    private DaggerFragment_MembersInjector(Provider<e> provider) {
        this.androidInjectorProvider = provider;
    }

    public static MembersInjector<d> create(Provider<e> provider) {
        return new DaggerFragment_MembersInjector(provider);
    }

    @InjectedFieldSignature
    public static void injectAndroidInjector(d dVar, e eVar) {
        throw null;
    }

    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        android.support.v4.media.session.a.a(obj);
        injectMembers((d) null);
    }

    public void injectMembers(d dVar) {
        injectAndroidInjector(dVar, (e) this.androidInjectorProvider.get());
    }
}
