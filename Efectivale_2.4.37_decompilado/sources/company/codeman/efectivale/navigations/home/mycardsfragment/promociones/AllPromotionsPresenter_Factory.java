package company.codeman.efectivale.navigations.home.mycardsfragment.promociones;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class AllPromotionsPresenter_Factory implements Factory<AllPromotionsPresenter> {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class InstanceHolder {
        static final AllPromotionsPresenter_Factory INSTANCE = new AllPromotionsPresenter_Factory();

        private InstanceHolder() {
        }
    }

    public static AllPromotionsPresenter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AllPromotionsPresenter newInstance() {
        return new AllPromotionsPresenter();
    }

    @Override // javax.inject.Provider
    public AllPromotionsPresenter get() {
        return newInstance();
    }
}
