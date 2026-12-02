package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class ChatProvidersModule_ObservableAccountFactory implements Factory<ObservableData<Account>> {
    private static final ChatProvidersModule_ObservableAccountFactory INSTANCE = new ChatProvidersModule_ObservableAccountFactory();

    @Override // javax.inject.Provider
    public ObservableData<Account> get() {
        return observableAccount();
    }

    public static ChatProvidersModule_ObservableAccountFactory create() {
        return INSTANCE;
    }

    public static ObservableData<Account> observableAccount() {
        return (ObservableData) Preconditions.checkNotNull(ChatProvidersModule.observableAccount(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
