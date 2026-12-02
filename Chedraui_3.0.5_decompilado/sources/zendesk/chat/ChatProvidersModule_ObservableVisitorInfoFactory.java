package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class ChatProvidersModule_ObservableVisitorInfoFactory implements Factory<ObservableData<VisitorInfo>> {
    private static final ChatProvidersModule_ObservableVisitorInfoFactory INSTANCE = new ChatProvidersModule_ObservableVisitorInfoFactory();

    @Override // javax.inject.Provider
    public ObservableData<VisitorInfo> get() {
        return observableVisitorInfo();
    }

    public static ChatProvidersModule_ObservableVisitorInfoFactory create() {
        return INSTANCE;
    }

    public static ObservableData<VisitorInfo> observableVisitorInfo() {
        return (ObservableData) Preconditions.checkNotNull(ChatProvidersModule.observableVisitorInfo(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
