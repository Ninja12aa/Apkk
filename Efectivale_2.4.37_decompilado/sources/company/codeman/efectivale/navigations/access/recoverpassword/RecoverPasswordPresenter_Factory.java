package company.codeman.efectivale.navigations.access.recoverpassword;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import t4.i0;
import z4.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class RecoverPasswordPresenter_Factory implements Factory<e> {
    private final Provider<i0> accessInteractorProvider;

    private RecoverPasswordPresenter_Factory(Provider<i0> provider) {
        this.accessInteractorProvider = provider;
    }

    public static RecoverPasswordPresenter_Factory create(Provider<i0> provider) {
        return new RecoverPasswordPresenter_Factory(provider);
    }

    public static e newInstance(i0 i0Var) {
        return new e(i0Var);
    }

    @Override // javax.inject.Provider
    public e get() {
        return newInstance((i0) this.accessInteractorProvider.get());
    }
}
