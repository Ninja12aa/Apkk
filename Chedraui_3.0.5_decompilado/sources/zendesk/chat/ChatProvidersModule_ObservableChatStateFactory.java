package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class ChatProvidersModule_ObservableChatStateFactory implements Factory<ObservableData<ChatState>> {
    private static final ChatProvidersModule_ObservableChatStateFactory INSTANCE = new ChatProvidersModule_ObservableChatStateFactory();

    @Override // javax.inject.Provider
    public ObservableData<ChatState> get() {
        return observableChatState();
    }

    public static ChatProvidersModule_ObservableChatStateFactory create() {
        return INSTANCE;
    }

    public static ObservableData<ChatState> observableChatState() {
        return (ObservableData) Preconditions.checkNotNull(ChatProvidersModule.observableChatState(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
