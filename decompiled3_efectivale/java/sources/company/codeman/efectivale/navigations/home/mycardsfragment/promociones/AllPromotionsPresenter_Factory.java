package company.codeman.efectivale.navigations.home.mycardsfragment.promociones;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class AllPromotionsPresenter_Factory implements Factory<AllPromotionsPresenter> {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
