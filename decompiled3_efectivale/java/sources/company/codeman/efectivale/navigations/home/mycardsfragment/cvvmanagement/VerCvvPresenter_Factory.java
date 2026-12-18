package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.j2;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class VerCvvPresenter_Factory implements Factory<VerCvvPresenter> {
    private final Provider<j2> vercvvInteractorProvider;

    private VerCvvPresenter_Factory(Provider<j2> provider) {
        this.vercvvInteractorProvider = provider;
    }

    public static VerCvvPresenter_Factory create(Provider<j2> provider) {
        return new VerCvvPresenter_Factory(provider);
    }

    public static VerCvvPresenter newInstance(j2 j2Var) {
        return new VerCvvPresenter(j2Var);
    }

    @Override // javax.inject.Provider
    public VerCvvPresenter get() {
        return newInstance((j2) this.vercvvInteractorProvider.get());
    }
}
