package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* loaded from: classes3.dex */
public final class ChatNetworkModule_ChatServiceFactory implements Factory<ChatService> {
    private final Provider<Retrofit> retrofitProvider;

    public ChatNetworkModule_ChatServiceFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider
    public ChatService get() {
        return chatService(this.retrofitProvider.get());
    }

    public static ChatNetworkModule_ChatServiceFactory create(Provider<Retrofit> provider) {
        return new ChatNetworkModule_ChatServiceFactory(provider);
    }

    public static ChatService chatService(Retrofit retrofit) {
        return (ChatService) Preconditions.checkNotNull(ChatNetworkModule.chatService(retrofit), "Cannot return null from a non-@Nullable @Provides method");
    }
}
