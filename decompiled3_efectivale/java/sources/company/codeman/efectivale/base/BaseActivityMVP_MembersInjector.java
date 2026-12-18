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
public final class BaseActivityMVP_MembersInjector<M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> implements MembersInjector<BaseActivityMVP<M, V, P>> {
    private final Provider<h> preferencesHelperProvider;
    private final Provider<P> presenterProvider;

    private BaseActivityMVP_MembersInjector(Provider<P> provider, Provider<h> provider2) {
        this.presenterProvider = provider;
        this.preferencesHelperProvider = provider2;
    }

    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> MembersInjector<BaseActivityMVP<M, V, P>> create(Provider<P> provider, Provider<h> provider2) {
        return new BaseActivityMVP_MembersInjector(provider, provider2);
    }

    @InjectedFieldSignature
    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> void injectPreferencesHelper(BaseActivityMVP<M, V, P> baseActivityMVP, h hVar) {
        baseActivityMVP.preferencesHelper = hVar;
    }

    @InjectedFieldSignature
    public static <M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> void injectPresenter(BaseActivityMVP<M, V, P> baseActivityMVP, P p6) {
        baseActivityMVP.presenter = p6;
    }

    public void injectMembers(BaseActivityMVP<M, V, P> baseActivityMVP) {
        injectPresenter(baseActivityMVP, (DroidMVPPresenter) this.presenterProvider.get());
        injectPreferencesHelper(baseActivityMVP, (h) this.preferencesHelperProvider.get());
    }
}
