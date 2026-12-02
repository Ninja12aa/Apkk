package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import zendesk.messaging.components.DateProvider;

/* loaded from: classes3.dex */
public final class ChatEngineModule_ProvideDateProviderFactory implements Factory<DateProvider> {
    private static final ChatEngineModule_ProvideDateProviderFactory INSTANCE = new ChatEngineModule_ProvideDateProviderFactory();

    @Override // javax.inject.Provider
    public DateProvider get() {
        return provideDateProvider();
    }

    public static ChatEngineModule_ProvideDateProviderFactory create() {
        return INSTANCE;
    }

    public static DateProvider provideDateProvider() {
        return (DateProvider) Preconditions.checkNotNull(ChatEngineModule.provideDateProvider(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
