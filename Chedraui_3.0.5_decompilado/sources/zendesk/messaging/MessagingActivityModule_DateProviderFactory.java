package zendesk.messaging;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import zendesk.messaging.components.DateProvider;

/* loaded from: classes3.dex */
public final class MessagingActivityModule_DateProviderFactory implements Factory<DateProvider> {
    private static final MessagingActivityModule_DateProviderFactory INSTANCE = new MessagingActivityModule_DateProviderFactory();

    @Override // javax.inject.Provider
    public DateProvider get() {
        return dateProvider();
    }

    public static MessagingActivityModule_DateProviderFactory create() {
        return INSTANCE;
    }

    public static DateProvider dateProvider() {
        return (DateProvider) Preconditions.checkNotNull(MessagingActivityModule.dateProvider(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
