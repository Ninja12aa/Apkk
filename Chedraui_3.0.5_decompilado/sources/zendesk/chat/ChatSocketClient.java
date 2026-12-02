package zendesk.chat;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import okhttp3.OkHttpClient;
import zendesk.chat.ChatSocketConnection;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class ChatSocketClient {
    private final OkHttpClient client;
    private final Executor executor;
    private final Gson gson;
    private final MediatorEndpoint mediatorEndpoint;
    private final ScheduledExecutorService scheduledExecutorService;

    private ChatSocketClient(Builder builder) {
        this.mediatorEndpoint = builder.mediatorEndpoint;
        this.client = builder.client;
        this.executor = builder.executor;
        this.scheduledExecutorService = builder.scheduledExecutorService;
        this.gson = builder.gson;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ChatSocketConnection newConnection(LoginDetails loginDetails, final ChatSocketListener chatSocketListener) {
        final DefaultChatSocketConnection defaultChatSocketConnection = new DefaultChatSocketConnection(this.gson, chatSocketListener, loginDetails, this.scheduledExecutorService);
        this.executor.execute(new Runnable() { // from class: zendesk.chat.ChatSocketClient.1
            @Override // java.lang.Runnable
            public void run() {
                chatSocketListener.onStateUpdate(ChatSocketConnection.State.CONNECTING);
                defaultChatSocketConnection.openConnection(ChatSocketClient.this.client, ChatSocketClient.this.mediatorEndpoint);
            }
        });
        return defaultChatSocketConnection;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OkHttpClient getOkHttpClient() {
        return this.client;
    }

    Executor getExecutor() {
        return this.executor;
    }

    ScheduledExecutorService getScheduledExecutorService() {
        return this.scheduledExecutorService;
    }

    Gson getGson() {
        return this.gson;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class Builder {
        private final MediatorEndpoint mediatorEndpoint;
        private final Gson gson = new GsonBuilder().registerTypeAdapter(PathUpdate.class, PathUpdate.GSON_DESERIALIZER).create();
        private OkHttpClient client = new OkHttpClient();
        private Executor executor = Executors.newCachedThreadPool();
        private ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder(MediatorEndpoint mediatorEndpoint) {
            this.mediatorEndpoint = mediatorEndpoint;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder withOkHttpClient(OkHttpClient okHttpClient) {
            this.client = okHttpClient;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder withExecutor(Executor executor) {
            this.executor = executor;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder withScheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
            this.scheduledExecutorService = scheduledExecutorService;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public ChatSocketClient build() {
            return new ChatSocketClient(this);
        }
    }
}
