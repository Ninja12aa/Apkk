package zendesk.messaging.ui;

import dagger.internal.Factory;

/* loaded from: classes3.dex */
public final class AvatarStateFactory_Factory implements Factory<AvatarStateFactory> {
    private static final AvatarStateFactory_Factory INSTANCE = new AvatarStateFactory_Factory();

    @Override // javax.inject.Provider
    public AvatarStateFactory get() {
        return new AvatarStateFactory();
    }

    public static AvatarStateFactory_Factory create() {
        return INSTANCE;
    }

    public static AvatarStateFactory newInstance() {
        return new AvatarStateFactory();
    }
}
