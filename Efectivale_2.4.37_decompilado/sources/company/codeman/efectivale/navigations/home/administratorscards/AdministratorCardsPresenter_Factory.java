package company.codeman.efectivale.navigations.home.administratorscards;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.b1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class AdministratorCardsPresenter_Factory implements Factory<AdministratorCardsPresenter> {
    private final Provider<b1> administrationInteractorProvider;

    private AdministratorCardsPresenter_Factory(Provider<b1> provider) {
        this.administrationInteractorProvider = provider;
    }

    public static AdministratorCardsPresenter_Factory create(Provider<b1> provider) {
        return new AdministratorCardsPresenter_Factory(provider);
    }

    public static AdministratorCardsPresenter newInstance(b1 b1Var) {
        return new AdministratorCardsPresenter(b1Var);
    }

    @Override // javax.inject.Provider
    public AdministratorCardsPresenter get() {
        return newInstance((b1) this.administrationInteractorProvider.get());
    }
}
