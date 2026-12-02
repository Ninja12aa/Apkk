package zendesk.chat;

import android.content.Context;
import com.zendesk.logger.Logger;
import com.zendesk.util.StringUtils;

/* loaded from: classes3.dex */
public enum Chat {
    INSTANCE;

    private static final String BASE_URL = "https://widget-mediator.zopim.com";
    static final String LOG_TAG = "Chat";
    static final String NOT_INITIALIZED_LOG = "Chat SDK needs to be initialized first. Call Chat.INSTANCE.init(...)";
    static final String SDK_VARIANT = "Chat";
    static final VisitorPath VISITOR_PATH = VisitorPath.create("Mobile Chat - Android", "Zendesk Chat SDK v3.1.0");
    private ChatProvidersComponent chatProvidersComponent;

    public void init(Context context, String str) {
        init(context, str, "");
    }

    public void init(Context context, String str, String str2) {
        if (context == null) {
            Logger.e("Chat", "Chat cannot be initialized without providing a context", new Object[0]);
        } else if (StringUtils.isEmpty(str)) {
            Logger.e("Chat", "Chat cannot be initialized without providing an account key", new Object[0]);
        } else {
            init(DaggerChatProvidersComponent.builder().chatConfig(new ChatConfig(str, str2, VISITOR_PATH, BASE_URL)).context(context.getApplicationContext()).build());
        }
    }

    void init(ChatProvidersComponent chatProvidersComponent) {
        this.chatProvidersComponent = chatProvidersComponent;
    }

    void reset() {
        this.chatProvidersComponent = null;
    }

    public Providers providers() {
        return component();
    }

    public void setIdentity(JwtAuthenticator jwtAuthenticator, CompletionCallback<Void> completionCallback) {
        ChatProvidersComponent chatProvidersComponent = this.chatProvidersComponent;
        if (chatProvidersComponent == null) {
            Logger.e("Chat", NOT_INITIALIZED_LOG, new Object[0]);
        } else {
            chatProvidersComponent.identityManager().setIdentity(jwtAuthenticator, completionCallback);
        }
    }

    public void setIdentity(JwtAuthenticator jwtAuthenticator) {
        setIdentity(jwtAuthenticator, null);
    }

    public void resetIdentity(CompletionCallback<Void> completionCallback) {
        setIdentity(null, completionCallback);
    }

    public void resetIdentity() {
        setIdentity(null, null);
    }

    public boolean hasIdentity() {
        ChatProvidersComponent chatProvidersComponent = this.chatProvidersComponent;
        if (chatProvidersComponent == null) {
            Logger.e("Chat", NOT_INITIALIZED_LOG, new Object[0]);
            return false;
        }
        return chatProvidersComponent.identityManager().hasIdentity();
    }

    public void clearCache() {
        ChatProvidersComponent chatProvidersComponent = this.chatProvidersComponent;
        if (chatProvidersComponent == null) {
            Logger.e("Chat", NOT_INITIALIZED_LOG, new Object[0]);
        } else {
            chatProvidersComponent.cacheManager().clearCache();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ChatProvidersComponent component() {
        ChatProvidersComponent chatProvidersComponent = this.chatProvidersComponent;
        if (chatProvidersComponent != null) {
            return chatProvidersComponent;
        }
        Logger.e("Chat", NOT_INITIALIZED_LOG, new Object[0]);
        return null;
    }
}
