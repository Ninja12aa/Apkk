package company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.x1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class EfectiMapsPresenter_Factory implements Factory<EfectiMapsPresenter> {
    private final Provider<x1> locationInteractorProvider;

    private EfectiMapsPresenter_Factory(Provider<x1> provider) {
        this.locationInteractorProvider = provider;
    }

    public static EfectiMapsPresenter_Factory create(Provider<x1> provider) {
        return new EfectiMapsPresenter_Factory(provider);
    }

    public static EfectiMapsPresenter newInstance(x1 x1Var) {
        return new EfectiMapsPresenter(x1Var);
    }

    @Override // javax.inject.Provider
    public EfectiMapsPresenter get() {
        return newInstance((x1) this.locationInteractorProvider.get());
    }
}
