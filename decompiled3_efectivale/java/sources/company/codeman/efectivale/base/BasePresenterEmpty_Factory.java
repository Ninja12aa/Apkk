package company.codeman.efectivale.base;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class BasePresenterEmpty_Factory implements Factory<BasePresenterEmpty> {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static final class InstanceHolder {
        static final BasePresenterEmpty_Factory INSTANCE = new BasePresenterEmpty_Factory();

        private InstanceHolder() {
        }
    }

    public static BasePresenterEmpty_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BasePresenterEmpty newInstance() {
        return new BasePresenterEmpty();
    }

    @Override // javax.inject.Provider
    public BasePresenterEmpty get() {
        return newInstance();
    }
}
