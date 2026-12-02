package company.codeman.efectivale.base;

import b5.f;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import io.appflate.droidmvp.DroidMVPPresenter;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class BaseFragmentMVP_MembersInjector<M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> implements MembersInjector<BaseFragmentMVP<M, V, P>> {
    private final Provider<f> preferencesHelperProvider;
    private final Provider<P> presenterProvider;

    private BaseFragmentMVP_MembersInjector(Provider<P> provider, Provider<f> provider2) {
        this.presenterProvider = provider;
        this.preferencesHelperProvider = provider2;
    }

    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> MembersInjector<BaseFragmentMVP<M, V, P>> create(Provider<P> provider, Provider<f> provider2) {
        return new BaseFragmentMVP_MembersInjector(provider, provider2);
    }

    @InjectedFieldSignature
    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> void injectPreferencesHelper(BaseFragmentMVP<M, V, P> baseFragmentMVP, f fVar) {
        baseFragmentMVP.preferencesHelper = fVar;
    }

    @InjectedFieldSignature
    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> void injectPresenter(BaseFragmentMVP<M, V, P> baseFragmentMVP, P p6) {
        baseFragmentMVP.presenter = p6;
    }

    public void injectMembers(BaseFragmentMVP<M, V, P> baseFragmentMVP) {
        injectPresenter(baseFragmentMVP, (DroidMVPPresenter) this.presenterProvider.get());
        injectPreferencesHelper(baseFragmentMVP, (f) this.preferencesHelperProvider.get());
    }
}
