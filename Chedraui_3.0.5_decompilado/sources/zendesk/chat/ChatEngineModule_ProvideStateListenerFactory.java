package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.components.ActionListener;
import zendesk.messaging.components.CompositeActionListener;
import zendesk.messaging.components.bot.BotMessageDispatcher;

/* loaded from: classes3.dex */
public final class ChatEngineModule_ProvideStateListenerFactory implements Factory<ActionListener<BotMessageDispatcher.ConversationState<MessagingItem>>> {
    private final Provider<CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>>> observerProvider;

    public ChatEngineModule_ProvideStateListenerFactory(Provider<CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>>> provider) {
        this.observerProvider = provider;
    }

    @Override // javax.inject.Provider
    public ActionListener<BotMessageDispatcher.ConversationState<MessagingItem>> get() {
        return provideStateListener(this.observerProvider.get());
    }

    public static ChatEngineModule_ProvideStateListenerFactory create(Provider<CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>>> provider) {
        return new ChatEngineModule_ProvideStateListenerFactory(provider);
    }

    public static ActionListener<BotMessageDispatcher.ConversationState<MessagingItem>> provideStateListener(CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>> compositeActionListener) {
        return (ActionListener) Preconditions.checkNotNull(ChatEngineModule.provideStateListener(compositeActionListener), "Cannot return null from a non-@Nullable @Provides method");
    }
}
