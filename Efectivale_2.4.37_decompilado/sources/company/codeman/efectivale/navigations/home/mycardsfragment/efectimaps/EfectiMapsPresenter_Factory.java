package company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.a2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class EfectiMapsPresenter_Factory implements Factory<EfectiMapsPresenter> {
    private final Provider<a2> locationInteractorProvider;

    private EfectiMapsPresenter_Factory(Provider<a2> provider) {
        this.locationInteractorProvider = provider;
    }

    public static EfectiMapsPresenter_Factory create(Provider<a2> provider) {
        return new EfectiMapsPresenter_Factory(provider);
    }

    public static EfectiMapsPresenter newInstance(a2 a2Var) {
        return new EfectiMapsPresenter(a2Var);
    }

    @Override // javax.inject.Provider
    public EfectiMapsPresenter get() {
        return newInstance((a2) this.locationInteractorProvider.get());
    }
}
