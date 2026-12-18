package company.codeman.efectivale.navigations.home.administratorscards.home;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.b1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class HomeAdminPresenter_Factory implements Factory<HomeAdminPresenter> {
    private final Provider<b1> administrationInteractorProvider;

    private HomeAdminPresenter_Factory(Provider<b1> provider) {
        this.administrationInteractorProvider = provider;
    }

    public static HomeAdminPresenter_Factory create(Provider<b1> provider) {
        return new HomeAdminPresenter_Factory(provider);
    }

    public static HomeAdminPresenter newInstance(b1 b1Var) {
        return new HomeAdminPresenter(b1Var);
    }

    @Override // javax.inject.Provider
    public HomeAdminPresenter get() {
        return newInstance((b1) this.administrationInteractorProvider.get());
    }
}
