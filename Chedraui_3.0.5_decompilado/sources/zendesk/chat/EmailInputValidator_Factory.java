package zendesk.chat;

import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class EmailInputValidator_Factory implements Factory<EmailInputValidator> {
    private final Provider<ChatStringProvider> chatStringProvider;

    public EmailInputValidator_Factory(Provider<ChatStringProvider> provider) {
        this.chatStringProvider = provider;
    }

    @Override // javax.inject.Provider
    public EmailInputValidator get() {
        return new EmailInputValidator(this.chatStringProvider.get());
    }

    public static EmailInputValidator_Factory create(Provider<ChatStringProvider> provider) {
        return new EmailInputValidator_Factory(provider);
    }

    public static EmailInputValidator newInstance(ChatStringProvider chatStringProvider) {
        return new EmailInputValidator(chatStringProvider);
    }
}
