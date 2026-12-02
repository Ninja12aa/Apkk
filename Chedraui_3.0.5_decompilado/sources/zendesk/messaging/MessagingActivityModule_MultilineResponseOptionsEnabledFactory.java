package zendesk.messaging;

import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class MessagingActivityModule_MultilineResponseOptionsEnabledFactory implements Factory<Boolean> {
    private final Provider<MessagingComponent> messagingComponentProvider;

    public MessagingActivityModule_MultilineResponseOptionsEnabledFactory(Provider<MessagingComponent> provider) {
        this.messagingComponentProvider = provider;
    }

    @Override // javax.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(multilineResponseOptionsEnabled(this.messagingComponentProvider.get()));
    }

    public static MessagingActivityModule_MultilineResponseOptionsEnabledFactory create(Provider<MessagingComponent> provider) {
        return new MessagingActivityModule_MultilineResponseOptionsEnabledFactory(provider);
    }

    public static boolean multilineResponseOptionsEnabled(Object obj) {
        return MessagingActivityModule.multilineResponseOptionsEnabled((MessagingComponent) obj);
    }
}
