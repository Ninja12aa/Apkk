package company.codeman.efectivale.navigations.home.cardmanagement;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.s1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class CardManagementPresenter_Factory implements Factory<CardManagementPresenter> {
    private final Provider<s1> cardManagementInteractorProvider;

    private CardManagementPresenter_Factory(Provider<s1> provider) {
        this.cardManagementInteractorProvider = provider;
    }

    public static CardManagementPresenter_Factory create(Provider<s1> provider) {
        return new CardManagementPresenter_Factory(provider);
    }

    public static CardManagementPresenter newInstance(s1 s1Var) {
        return new CardManagementPresenter(s1Var);
    }

    @Override // javax.inject.Provider
    public CardManagementPresenter get() {
        return newInstance((s1) this.cardManagementInteractorProvider.get());
    }
}
