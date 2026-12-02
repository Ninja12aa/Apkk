package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import zendesk.messaging.Update;
import zendesk.messaging.components.CompositeActionListener;

/* loaded from: classes3.dex */
public final class ChatEngineModule_ProvideCompositeUpdateListenerFactory implements Factory<CompositeActionListener<Update>> {
    private static final ChatEngineModule_ProvideCompositeUpdateListenerFactory INSTANCE = new ChatEngineModule_ProvideCompositeUpdateListenerFactory();

    @Override // javax.inject.Provider
    public CompositeActionListener<Update> get() {
        return provideCompositeUpdateListener();
    }

    public static ChatEngineModule_ProvideCompositeUpdateListenerFactory create() {
        return INSTANCE;
    }

    public static CompositeActionListener<Update> provideCompositeUpdateListener() {
        return (CompositeActionListener) Preconditions.checkNotNull(ChatEngineModule.provideCompositeUpdateListener(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
