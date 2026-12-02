package zendesk.chat;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* loaded from: classes3.dex */
public final class ChatNetworkModule_GetChatVisitorClientFactory implements Factory<ChatVisitorClient> {
    private final Provider<ChatConfig> chatConfigProvider;
    private final Provider<ChatProvidersStorage> chatProvidersStorageProvider;
    private final Provider<Context> contextProvider;
    private final Provider<NetworkConnectivity> networkConnectivityProvider;
    private final Provider<OkHttpClient> okHttpClientProvider;
    private final Provider<ScheduledExecutorService> scheduledExecutorServiceProvider;

    public ChatNetworkModule_GetChatVisitorClientFactory(Provider<ChatConfig> provider, Provider<OkHttpClient> provider2, Provider<ScheduledExecutorService> provider3, Provider<NetworkConnectivity> provider4, Provider<ChatProvidersStorage> provider5, Provider<Context> provider6) {
        this.chatConfigProvider = provider;
        this.okHttpClientProvider = provider2;
        this.scheduledExecutorServiceProvider = provider3;
        this.networkConnectivityProvider = provider4;
        this.chatProvidersStorageProvider = provider5;
        this.contextProvider = provider6;
    }

    @Override // javax.inject.Provider
    public ChatVisitorClient get() {
        return getChatVisitorClient(this.chatConfigProvider.get(), this.okHttpClientProvider.get(), this.scheduledExecutorServiceProvider.get(), this.networkConnectivityProvider.get(), this.chatProvidersStorageProvider.get(), this.contextProvider.get());
    }

    public static ChatNetworkModule_GetChatVisitorClientFactory create(Provider<ChatConfig> provider, Provider<OkHttpClient> provider2, Provider<ScheduledExecutorService> provider3, Provider<NetworkConnectivity> provider4, Provider<ChatProvidersStorage> provider5, Provider<Context> provider6) {
        return new ChatNetworkModule_GetChatVisitorClientFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static ChatVisitorClient getChatVisitorClient(Object obj, OkHttpClient okHttpClient, ScheduledExecutorService scheduledExecutorService, NetworkConnectivity networkConnectivity, Object obj2, Context context) {
        return (ChatVisitorClient) Preconditions.checkNotNull(ChatNetworkModule.getChatVisitorClient((ChatConfig) obj, okHttpClient, scheduledExecutorService, networkConnectivity, (ChatProvidersStorage) obj2, context), "Cannot return null from a non-@Nullable @Provides method");
    }
}
