package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class ChatEngineModule_GetChatAgentAvailabilityStageFactory implements Factory<ChatAgentAvailabilityStage> {
    private final Provider<AccountProvider> accountProvider;
    private final Provider<ChatFormStage> chatFormStageProvider;
    private final Provider<ChatModel> chatModelProvider;

    public ChatEngineModule_GetChatAgentAvailabilityStageFactory(Provider<AccountProvider> provider, Provider<ChatModel> provider2, Provider<ChatFormStage> provider3) {
        this.accountProvider = provider;
        this.chatModelProvider = provider2;
        this.chatFormStageProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ChatAgentAvailabilityStage get() {
        return getChatAgentAvailabilityStage(this.accountProvider.get(), this.chatModelProvider.get(), this.chatFormStageProvider.get());
    }

    public static ChatEngineModule_GetChatAgentAvailabilityStageFactory create(Provider<AccountProvider> provider, Provider<ChatModel> provider2, Provider<ChatFormStage> provider3) {
        return new ChatEngineModule_GetChatAgentAvailabilityStageFactory(provider, provider2, provider3);
    }

    public static ChatAgentAvailabilityStage getChatAgentAvailabilityStage(AccountProvider accountProvider, Object obj, Object obj2) {
        return (ChatAgentAvailabilityStage) Preconditions.checkNotNull(ChatEngineModule.getChatAgentAvailabilityStage(accountProvider, (ChatModel) obj, (ChatFormStage) obj2), "Cannot return null from a non-@Nullable @Provides method");
    }
}
