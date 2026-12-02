package zendesk.chat;

import android.content.Context;
import dagger.Module;
import dagger.Provides;
import java.util.concurrent.ScheduledExecutorService;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import zendesk.chat.ChatVisitorClient;

@Module
/* loaded from: classes3.dex */
abstract class ChatNetworkModule {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    public static ChatVisitorClient getChatVisitorClient(ChatConfig chatConfig, OkHttpClient okHttpClient, ScheduledExecutorService scheduledExecutorService, NetworkConnectivity networkConnectivity, ChatProvidersStorage chatProvidersStorage, Context context) {
        return new ChatVisitorClient.Builder().withBaseUrl(chatConfig.getBaseUrl()).withOkHttpClient(okHttpClient).withScheduledExecutorService(scheduledExecutorService).withNetworkConnectivity(networkConnectivity).withSdkInfo("Chat", "3.1.0").withMachineIdStorage(chatProvidersStorage).withAuthenticationStorage(chatProvidersStorage).withAppInfo(context.getPackageName(), AndroidUtils.getVersionName(context)).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    public static ChatService chatService(Retrofit retrofit) {
        return (ChatService) retrofit.create(ChatService.class);
    }

    private ChatNetworkModule() {
    }
}
