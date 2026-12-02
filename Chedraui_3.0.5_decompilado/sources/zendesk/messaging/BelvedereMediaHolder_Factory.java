package zendesk.messaging;

import dagger.internal.Factory;

/* loaded from: classes3.dex */
public final class BelvedereMediaHolder_Factory implements Factory<BelvedereMediaHolder> {
    private static final BelvedereMediaHolder_Factory INSTANCE = new BelvedereMediaHolder_Factory();

    @Override // javax.inject.Provider
    public BelvedereMediaHolder get() {
        return new BelvedereMediaHolder();
    }

    public static BelvedereMediaHolder_Factory create() {
        return INSTANCE;
    }

    public static BelvedereMediaHolder newInstance() {
        return new BelvedereMediaHolder();
    }
}
