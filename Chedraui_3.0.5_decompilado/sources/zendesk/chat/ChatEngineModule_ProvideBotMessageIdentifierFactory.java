package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.components.bot.BotMessageDispatcher;

/* loaded from: classes3.dex */
public final class ChatEngineModule_ProvideBotMessageIdentifierFactory implements Factory<BotMessageDispatcher.MessageIdentifier<MessagingItem>> {
    private static final ChatEngineModule_ProvideBotMessageIdentifierFactory INSTANCE = new ChatEngineModule_ProvideBotMessageIdentifierFactory();

    @Override // javax.inject.Provider
    public BotMessageDispatcher.MessageIdentifier<MessagingItem> get() {
        return provideBotMessageIdentifier();
    }

    public static ChatEngineModule_ProvideBotMessageIdentifierFactory create() {
        return INSTANCE;
    }

    public static BotMessageDispatcher.MessageIdentifier<MessagingItem> provideBotMessageIdentifier() {
        return (BotMessageDispatcher.MessageIdentifier) Preconditions.checkNotNull(ChatEngineModule.provideBotMessageIdentifier(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
