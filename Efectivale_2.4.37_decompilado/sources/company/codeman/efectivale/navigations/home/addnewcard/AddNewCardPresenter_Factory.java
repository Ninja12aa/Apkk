package company.codeman.efectivale.navigations.home.addnewcard;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.s1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class AddNewCardPresenter_Factory implements Factory<AddNewCardPresenter> {
    private final Provider<s1> cardManagementInteractorProvider;

    private AddNewCardPresenter_Factory(Provider<s1> provider) {
        this.cardManagementInteractorProvider = provider;
    }

    public static AddNewCardPresenter_Factory create(Provider<s1> provider) {
        return new AddNewCardPresenter_Factory(provider);
    }

    public static AddNewCardPresenter newInstance(s1 s1Var) {
        return new AddNewCardPresenter(s1Var);
    }

    @Override // javax.inject.Provider
    public AddNewCardPresenter get() {
        return newInstance((s1) this.cardManagementInteractorProvider.get());
    }
}
