package company.codeman.efectivale.navigations.home.mycardsfragment.attachproof;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.k2;
import t4.v1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class AttachProofPresenter_Factory implements Factory<AttachProofPresenter> {
    private final Provider<v1> expensesInteractorProvider;
    private final Provider<k2> receiptsInteractorProvider;

    private AttachProofPresenter_Factory(Provider<k2> provider, Provider<v1> provider2) {
        this.receiptsInteractorProvider = provider;
        this.expensesInteractorProvider = provider2;
    }

    public static AttachProofPresenter_Factory create(Provider<k2> provider, Provider<v1> provider2) {
        return new AttachProofPresenter_Factory(provider, provider2);
    }

    public static AttachProofPresenter newInstance(k2 k2Var, v1 v1Var) {
        return new AttachProofPresenter(k2Var, v1Var);
    }

    @Override // javax.inject.Provider
    public AttachProofPresenter get() {
        return newInstance((k2) this.receiptsInteractorProvider.get(), (v1) this.expensesInteractorProvider.get());
    }
}
