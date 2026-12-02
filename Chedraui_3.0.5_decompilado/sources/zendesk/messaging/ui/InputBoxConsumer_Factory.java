package zendesk.messaging.ui;

import dagger.internal.Factory;
import javax.inject.Provider;
import zendesk.belvedere.Belvedere;
import zendesk.belvedere.ImageStream;
import zendesk.messaging.BelvedereMediaHolder;
import zendesk.messaging.BelvedereMediaResolverCallback;
import zendesk.messaging.EventFactory;
import zendesk.messaging.EventListener;

/* loaded from: classes3.dex */
public final class InputBoxConsumer_Factory implements Factory<InputBoxConsumer> {
    private final Provider<BelvedereMediaHolder> belvedereMediaHolderProvider;
    private final Provider<BelvedereMediaResolverCallback> belvedereMediaResolverCallbackProvider;
    private final Provider<Belvedere> belvedereProvider;
    private final Provider<EventFactory> eventFactoryProvider;
    private final Provider<EventListener> eventListenerProvider;
    private final Provider<ImageStream> imageStreamProvider;

    public InputBoxConsumer_Factory(Provider<EventListener> provider, Provider<EventFactory> provider2, Provider<ImageStream> provider3, Provider<Belvedere> provider4, Provider<BelvedereMediaHolder> provider5, Provider<BelvedereMediaResolverCallback> provider6) {
        this.eventListenerProvider = provider;
        this.eventFactoryProvider = provider2;
        this.imageStreamProvider = provider3;
        this.belvedereProvider = provider4;
        this.belvedereMediaHolderProvider = provider5;
        this.belvedereMediaResolverCallbackProvider = provider6;
    }

    @Override // javax.inject.Provider
    public InputBoxConsumer get() {
        return new InputBoxConsumer(this.eventListenerProvider.get(), this.eventFactoryProvider.get(), this.imageStreamProvider.get(), this.belvedereProvider.get(), this.belvedereMediaHolderProvider.get(), this.belvedereMediaResolverCallbackProvider.get());
    }

    public static InputBoxConsumer_Factory create(Provider<EventListener> provider, Provider<EventFactory> provider2, Provider<ImageStream> provider3, Provider<Belvedere> provider4, Provider<BelvedereMediaHolder> provider5, Provider<BelvedereMediaResolverCallback> provider6) {
        return new InputBoxConsumer_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static InputBoxConsumer newInstance(EventListener eventListener, EventFactory eventFactory, ImageStream imageStream, Belvedere belvedere, BelvedereMediaHolder belvedereMediaHolder, BelvedereMediaResolverCallback belvedereMediaResolverCallback) {
        return new InputBoxConsumer(eventListener, eventFactory, imageStream, belvedere, belvedereMediaHolder, belvedereMediaResolverCallback);
    }
}
