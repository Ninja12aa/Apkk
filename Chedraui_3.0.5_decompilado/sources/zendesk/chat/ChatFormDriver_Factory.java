package zendesk.chat;

import dagger.internal.Factory;
import javax.inject.Provider;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.components.DateProvider;
import zendesk.messaging.components.IdProvider;
import zendesk.messaging.components.bot.BotMessageDispatcher;

/* loaded from: classes3.dex */
public final class ChatFormDriver_Factory implements Factory<ChatFormDriver> {
    private final Provider<BotMessageDispatcher<MessagingItem>> botMessageDispatcherProvider;
    private final Provider<ChatStringProvider> chatStringProvider;
    private final Provider<DateProvider> dateProvider;
    private final Provider<EmailInputValidator> emailInputValidatorProvider;
    private final Provider<IdProvider> idProvider;

    public ChatFormDriver_Factory(Provider<BotMessageDispatcher<MessagingItem>> provider, Provider<DateProvider> provider2, Provider<IdProvider> provider3, Provider<ChatStringProvider> provider4, Provider<EmailInputValidator> provider5) {
        this.botMessageDispatcherProvider = provider;
        this.dateProvider = provider2;
        this.idProvider = provider3;
        this.chatStringProvider = provider4;
        this.emailInputValidatorProvider = provider5;
    }

    @Override // javax.inject.Provider
    public ChatFormDriver get() {
        return new ChatFormDriver(this.botMessageDispatcherProvider.get(), this.dateProvider.get(), this.idProvider.get(), this.chatStringProvider.get(), this.emailInputValidatorProvider.get());
    }

    public static ChatFormDriver_Factory create(Provider<BotMessageDispatcher<MessagingItem>> provider, Provider<DateProvider> provider2, Provider<IdProvider> provider3, Provider<ChatStringProvider> provider4, Provider<EmailInputValidator> provider5) {
        return new ChatFormDriver_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static ChatFormDriver newInstance(BotMessageDispatcher<MessagingItem> botMessageDispatcher, DateProvider dateProvider, IdProvider idProvider, ChatStringProvider chatStringProvider, Object obj) {
        return new ChatFormDriver(botMessageDispatcher, dateProvider, idProvider, chatStringProvider, (EmailInputValidator) obj);
    }
}
