package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.components.CompositeActionListener;
import zendesk.messaging.components.bot.BotMessageDispatcher;

/* loaded from: classes3.dex */
public final class ChatEngineModule_CompositeActionListenerFactory implements Factory<CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>>> {
    private static final ChatEngineModule_CompositeActionListenerFactory INSTANCE = new ChatEngineModule_CompositeActionListenerFactory();

    @Override // javax.inject.Provider
    public CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>> get() {
        return compositeActionListener();
    }

    public static ChatEngineModule_CompositeActionListenerFactory create() {
        return INSTANCE;
    }

    public static CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>> compositeActionListener() {
        return (CompositeActionListener) Preconditions.checkNotNull(ChatEngineModule.compositeActionListener(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
