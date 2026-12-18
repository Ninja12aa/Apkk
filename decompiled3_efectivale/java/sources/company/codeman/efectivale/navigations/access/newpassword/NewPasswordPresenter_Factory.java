package company.codeman.efectivale.navigations.access.newpassword;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.i0;
import t4.s1;
import y4.d;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class NewPasswordPresenter_Factory implements Factory<d> {
    private final Provider<i0> accessInteractorProvider;
    private final Provider<s1> cardManagementInteractorProvider;

    private NewPasswordPresenter_Factory(Provider<i0> provider, Provider<s1> provider2) {
        this.accessInteractorProvider = provider;
        this.cardManagementInteractorProvider = provider2;
    }

    public static NewPasswordPresenter_Factory create(Provider<i0> provider, Provider<s1> provider2) {
        return new NewPasswordPresenter_Factory(provider, provider2);
    }

    public static d newInstance(i0 i0Var, s1 s1Var) {
        return new d(i0Var, s1Var);
    }

    @Override // javax.inject.Provider
    public d get() {
        return newInstance((i0) this.accessInteractorProvider.get(), (s1) this.cardManagementInteractorProvider.get());
    }
}
