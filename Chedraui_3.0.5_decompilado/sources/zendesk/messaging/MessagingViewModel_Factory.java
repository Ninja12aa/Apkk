package zendesk.messaging;

import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class MessagingViewModel_Factory implements Factory<MessagingViewModel> {
    private final Provider<MessagingModel> messagingModelProvider;

    public MessagingViewModel_Factory(Provider<MessagingModel> provider) {
        this.messagingModelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MessagingViewModel get() {
        return new MessagingViewModel(this.messagingModelProvider.get());
    }

    public static MessagingViewModel_Factory create(Provider<MessagingModel> provider) {
        return new MessagingViewModel_Factory(provider);
    }

    public static MessagingViewModel newInstance(Object obj) {
        return new MessagingViewModel((MessagingModel) obj);
    }
}
