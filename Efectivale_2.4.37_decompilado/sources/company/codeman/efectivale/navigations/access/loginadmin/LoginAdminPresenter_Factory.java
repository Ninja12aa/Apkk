package company.codeman.efectivale.navigations.access.loginadmin;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.i0;
import x4.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class LoginAdminPresenter_Factory implements Factory<a> {
    private final Provider<i0> accessInteractorProvider;

    private LoginAdminPresenter_Factory(Provider<i0> provider) {
        this.accessInteractorProvider = provider;
    }

    public static LoginAdminPresenter_Factory create(Provider<i0> provider) {
        return new LoginAdminPresenter_Factory(provider);
    }

    public static a newInstance(i0 i0Var) {
        return new a(i0Var);
    }

    @Override // javax.inject.Provider
    public a get() {
        return newInstance((i0) this.accessInteractorProvider.get());
    }
}
