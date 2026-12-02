package zendesk.messaging.ui;

import dagger.internal.Factory;
import javax.inject.Provider;
import zendesk.messaging.EventFactory;
import zendesk.messaging.EventListener;
import zendesk.messaging.components.DateProvider;

/* loaded from: classes3.dex */
public final class MessagingCellFactory_Factory implements Factory<MessagingCellFactory> {
    private final Provider<AvatarStateFactory> avatarStateFactoryProvider;
    private final Provider<AvatarStateRenderer> avatarStateRendererProvider;
    private final Provider<MessagingCellPropsFactory> cellPropsFactoryProvider;
    private final Provider<DateProvider> dateProvider;
    private final Provider<EventFactory> eventFactoryProvider;
    private final Provider<EventListener> eventListenerProvider;
    private final Provider<Boolean> multilineResponseOptionsEnabledProvider;

    public MessagingCellFactory_Factory(Provider<MessagingCellPropsFactory> provider, Provider<DateProvider> provider2, Provider<EventListener> provider3, Provider<EventFactory> provider4, Provider<AvatarStateRenderer> provider5, Provider<AvatarStateFactory> provider6, Provider<Boolean> provider7) {
        this.cellPropsFactoryProvider = provider;
        this.dateProvider = provider2;
        this.eventListenerProvider = provider3;
        this.eventFactoryProvider = provider4;
        this.avatarStateRendererProvider = provider5;
        this.avatarStateFactoryProvider = provider6;
        this.multilineResponseOptionsEnabledProvider = provider7;
    }

    @Override // javax.inject.Provider
    public MessagingCellFactory get() {
        return new MessagingCellFactory(this.cellPropsFactoryProvider.get(), this.dateProvider.get(), this.eventListenerProvider.get(), this.eventFactoryProvider.get(), this.avatarStateRendererProvider.get(), this.avatarStateFactoryProvider.get(), this.multilineResponseOptionsEnabledProvider.get().booleanValue());
    }

    public static MessagingCellFactory_Factory create(Provider<MessagingCellPropsFactory> provider, Provider<DateProvider> provider2, Provider<EventListener> provider3, Provider<EventFactory> provider4, Provider<AvatarStateRenderer> provider5, Provider<AvatarStateFactory> provider6, Provider<Boolean> provider7) {
        return new MessagingCellFactory_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MessagingCellFactory newInstance(MessagingCellPropsFactory messagingCellPropsFactory, DateProvider dateProvider, EventListener eventListener, EventFactory eventFactory, Object obj, Object obj2, boolean z) {
        return new MessagingCellFactory(messagingCellPropsFactory, dateProvider, eventListener, eventFactory, (AvatarStateRenderer) obj, (AvatarStateFactory) obj2, z);
    }
}
