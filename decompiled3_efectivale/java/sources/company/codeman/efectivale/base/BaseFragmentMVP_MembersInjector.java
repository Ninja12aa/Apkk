package company.codeman.efectivale.base;

import b5.h;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import io.appflate.droidmvp.DroidMVPPresenter;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class BaseFragmentMVP_MembersInjector<M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> implements MembersInjector<BaseFragmentMVP<M, V, P>> {
    private final Provider<h> preferencesHelperProvider;
    private final Provider<P> presenterProvider;

    private BaseFragmentMVP_MembersInjector(Provider<P> provider, Provider<h> provider2) {
        this.presenterProvider = provider;
        this.preferencesHelperProvider = provider2;
    }

    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> MembersInjector<BaseFragmentMVP<M, V, P>> create(Provider<P> provider, Provider<h> provider2) {
        return new BaseFragmentMVP_MembersInjector(provider, provider2);
    }

    @InjectedFieldSignature
    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> void injectPreferencesHelper(BaseFragmentMVP<M, V, P> baseFragmentMVP, h hVar) {
        baseFragmentMVP.preferencesHelper = hVar;
    }

    @InjectedFieldSignature
    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> void injectPresenter(BaseFragmentMVP<M, V, P> baseFragmentMVP, P p6) {
        baseFragmentMVP.presenter = p6;
    }

    public void injectMembers(BaseFragmentMVP<M, V, P> baseFragmentMVP) {
        injectPresenter(baseFragmentMVP, (DroidMVPPresenter) this.presenterProvider.get());
        injectPreferencesHelper(baseFragmentMVP, (h) this.preferencesHelperProvider.get());
    }
}
