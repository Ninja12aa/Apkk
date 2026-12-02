package zendesk.messaging;

import android.os.Handler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class TypingEventDispatcher_Factory implements Factory<TypingEventDispatcher> {
    private final Provider<EventFactory> eventFactoryProvider;
    private final Provider<EventListener> eventListenerProvider;
    private final Provider<Handler> handlerProvider;

    public TypingEventDispatcher_Factory(Provider<EventListener> provider, Provider<Handler> provider2, Provider<EventFactory> provider3) {
        this.eventListenerProvider = provider;
        this.handlerProvider = provider2;
        this.eventFactoryProvider = provider3;
    }

    @Override // javax.inject.Provider
    public TypingEventDispatcher get() {
        return new TypingEventDispatcher(this.eventListenerProvider.get(), this.handlerProvider.get(), this.eventFactoryProvider.get());
    }

    public static TypingEventDispatcher_Factory create(Provider<EventListener> provider, Provider<Handler> provider2, Provider<EventFactory> provider3) {
        return new TypingEventDispatcher_Factory(provider, provider2, provider3);
    }

    public static TypingEventDispatcher newInstance(EventListener eventListener, Handler handler, EventFactory eventFactory) {
        return new TypingEventDispatcher(eventListener, handler, eventFactory);
    }
}
