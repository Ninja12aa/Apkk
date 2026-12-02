package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import zendesk.messaging.Update;
import zendesk.messaging.components.ActionListener;
import zendesk.messaging.components.CompositeActionListener;

/* loaded from: classes3.dex */
public final class ChatEngineModule_ProvideUpdateActionListenerFactory implements Factory<ActionListener<Update>> {
    private final Provider<CompositeActionListener<Update>> observerProvider;

    public ChatEngineModule_ProvideUpdateActionListenerFactory(Provider<CompositeActionListener<Update>> provider) {
        this.observerProvider = provider;
    }

    @Override // javax.inject.Provider
    public ActionListener<Update> get() {
        return provideUpdateActionListener(this.observerProvider.get());
    }

    public static ChatEngineModule_ProvideUpdateActionListenerFactory create(Provider<CompositeActionListener<Update>> provider) {
        return new ChatEngineModule_ProvideUpdateActionListenerFactory(provider);
    }

    public static ActionListener<Update> provideUpdateActionListener(CompositeActionListener<Update> compositeActionListener) {
        return (ActionListener) Preconditions.checkNotNull(ChatEngineModule.provideUpdateActionListener(compositeActionListener), "Cannot return null from a non-@Nullable @Provides method");
    }
}
