package zendesk.messaging;

import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class MessagingConversationLog_Factory implements Factory<MessagingConversationLog> {
    private final Provider<MessagingEventSerializer> messagingEventSerializerProvider;

    public MessagingConversationLog_Factory(Provider<MessagingEventSerializer> provider) {
        this.messagingEventSerializerProvider = provider;
    }

    @Override // javax.inject.Provider
    public MessagingConversationLog get() {
        return new MessagingConversationLog(this.messagingEventSerializerProvider.get());
    }

    public static MessagingConversationLog_Factory create(Provider<MessagingEventSerializer> provider) {
        return new MessagingConversationLog_Factory(provider);
    }

    public static MessagingConversationLog newInstance(Object obj) {
        return new MessagingConversationLog((MessagingEventSerializer) obj);
    }
}
