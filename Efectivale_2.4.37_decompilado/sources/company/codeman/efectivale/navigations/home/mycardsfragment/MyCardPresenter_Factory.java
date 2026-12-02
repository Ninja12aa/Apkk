package company.codeman.efectivale.navigations.home.mycardsfragment;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.h2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class MyCardPresenter_Factory implements Factory<MyCardPresenter> {
    private final Provider<h2> movementsInteractorProvider;

    private MyCardPresenter_Factory(Provider<h2> provider) {
        this.movementsInteractorProvider = provider;
    }

    public static MyCardPresenter_Factory create(Provider<h2> provider) {
        return new MyCardPresenter_Factory(provider);
    }

    public static MyCardPresenter newInstance(h2 h2Var) {
        return new MyCardPresenter(h2Var);
    }

    @Override // javax.inject.Provider
    public MyCardPresenter get() {
        return newInstance((h2) this.movementsInteractorProvider.get());
    }
}
