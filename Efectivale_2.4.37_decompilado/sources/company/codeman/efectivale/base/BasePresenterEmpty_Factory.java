package company.codeman.efectivale.base;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes.dex */
public final class BasePresenterEmpty_Factory implements Factory<BasePresenterEmpty> {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
