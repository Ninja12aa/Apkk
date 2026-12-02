package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.p2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class VerCvvPresenter_Factory implements Factory<VerCvvPresenter> {
    private final Provider<p2> vercvvInteractorProvider;

    private VerCvvPresenter_Factory(Provider<p2> provider) {
        this.vercvvInteractorProvider = provider;
    }

    public static VerCvvPresenter_Factory create(Provider<p2> provider) {
        return new VerCvvPresenter_Factory(provider);
    }

    public static VerCvvPresenter newInstance(p2 p2Var) {
        return new VerCvvPresenter(p2Var);
    }

    @Override // javax.inject.Provider
    public VerCvvPresenter get() {
        return newInstance((p2) this.vercvvInteractorProvider.get());
    }
}
