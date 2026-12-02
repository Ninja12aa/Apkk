package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class ChatProvidersModule_ObservableChatSettingsFactory implements Factory<ObservableData<ChatSettings>> {
    private static final ChatProvidersModule_ObservableChatSettingsFactory INSTANCE = new ChatProvidersModule_ObservableChatSettingsFactory();

    @Override // javax.inject.Provider
    public ObservableData<ChatSettings> get() {
        return observableChatSettings();
    }

    public static ChatProvidersModule_ObservableChatSettingsFactory create() {
        return INSTANCE;
    }

    public static ObservableData<ChatSettings> observableChatSettings() {
        return (ObservableData) Preconditions.checkNotNull(ChatProvidersModule.observableChatSettings(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
