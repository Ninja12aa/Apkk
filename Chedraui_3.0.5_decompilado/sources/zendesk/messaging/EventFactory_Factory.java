package zendesk.messaging;

import dagger.internal.Factory;
import javax.inject.Provider;
import zendesk.messaging.components.DateProvider;

/* loaded from: classes3.dex */
public final class EventFactory_Factory implements Factory<EventFactory> {
    private final Provider<DateProvider> dateProvider;

    public EventFactory_Factory(Provider<DateProvider> provider) {
        this.dateProvider = provider;
    }

    @Override // javax.inject.Provider
    public EventFactory get() {
        return new EventFactory(this.dateProvider.get());
    }

    public static EventFactory_Factory create(Provider<DateProvider> provider) {
        return new EventFactory_Factory(provider);
    }

    public static EventFactory newInstance(DateProvider dateProvider) {
        return new EventFactory(dateProvider);
    }
}
