package company.codeman.efectivale.navigations.home.mycardsfragment;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.e2;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class MyCardPresenter_Factory implements Factory<MyCardPresenter> {
    private final Provider<e2> movementsInteractorProvider;

    private MyCardPresenter_Factory(Provider<e2> provider) {
        this.movementsInteractorProvider = provider;
    }

    public static MyCardPresenter_Factory create(Provider<e2> provider) {
        return new MyCardPresenter_Factory(provider);
    }

    public static MyCardPresenter newInstance(e2 e2Var) {
        return new MyCardPresenter(e2Var);
    }

    @Override // javax.inject.Provider
    public MyCardPresenter get() {
        return newInstance((e2) this.movementsInteractorProvider.get());
    }
}
