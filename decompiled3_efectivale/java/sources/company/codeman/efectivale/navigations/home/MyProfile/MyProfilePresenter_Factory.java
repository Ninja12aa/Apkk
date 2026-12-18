package company.codeman.efectivale.navigations.home.MyProfile;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.i0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class MyProfilePresenter_Factory implements Factory<MyProfilePresenter> {
    private final Provider<i0> accessInteractorProvider;

    private MyProfilePresenter_Factory(Provider<i0> provider) {
        this.accessInteractorProvider = provider;
    }

    public static MyProfilePresenter_Factory create(Provider<i0> provider) {
        return new MyProfilePresenter_Factory(provider);
    }

    public static MyProfilePresenter newInstance(i0 i0Var) {
        return new MyProfilePresenter(i0Var);
    }

    @Override // javax.inject.Provider
    public MyProfilePresenter get() {
        return newInstance((i0) this.accessInteractorProvider.get());
    }
}
