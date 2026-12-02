package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.RetrofitZendeskCallbackAdapter;
import com.zendesk.service.ZendeskCallback;
import com.zendesk.util.StringUtils;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import zendesk.chat.ChatLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class ZendeskChatProvider implements ChatProvider, Observer<ChatSession> {
    private static final String LOG_TAG = "ChatProvider";
    private final ChatConfig chatConfig;
    private final ChatProvidersStorage chatProvidersStorage;
    private final ChatService chatService;
    private final ChatSessionManager chatSessionManager;
    private final MainThreadPoster mainThreadPoster;
    private final ObservableData<JwtAuthenticator> observableAuthenticator;
    private final ObservableData<ChatState> observableChatState;
    private final AtomicReference<ObservationScope> observationScopeReference = new AtomicReference<>(new ObservationScope());

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public ZendeskChatProvider(ChatSessionManager chatSessionManager, MainThreadPoster mainThreadPoster, ObservableData<ChatState> observableData, ObservableData<JwtAuthenticator> observableData2, ChatService chatService, ChatProvidersStorage chatProvidersStorage, ChatConfig chatConfig) {
        this.chatSessionManager = chatSessionManager;
        this.mainThreadPoster = mainThreadPoster;
        this.observableChatState = observableData;
        this.observableAuthenticator = observableData2;
        this.chatService = chatService;
        this.chatProvidersStorage = chatProvidersStorage;
        this.chatConfig = chatConfig;
        chatSessionManager.observe(new ObservationScope(), this);
    }

    @Override // zendesk.chat.ChatProvider
    public void requestChat() {
        this.chatSessionManager.getData().requestChat();
    }

    @Override // zendesk.chat.ChatProvider
    public void sendChatRating(ChatRating chatRating, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().sendChatRating(chatRating, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ChatProvider
    public void sendChatComment(String str, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().sendChatComment(str, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ChatProvider
    public void sendEmailTranscript(String str, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().sendEmailTranscript(str, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ChatProvider
    public void setDepartment(String str, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().setDepartment(str, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ChatProvider
    public void setDepartment(long j, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().setDepartment(j, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ChatProvider
    public void clearDepartment(ZendeskCallback<Void> zendeskCallback) {
        setDepartment("", zendeskCallback);
    }

    @Override // zendesk.chat.ChatProvider
    public void endChat(final ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().endChat(new ZendeskCallback<Void>() { // from class: zendesk.chat.ZendeskChatProvider.1
            @Override // com.zendesk.service.ZendeskCallback
            public void onSuccess(Void r2) {
                ZendeskChatProvider.this.chatSessionManager.reset();
                if (zendeskCallback != null) {
                    ZendeskChatProvider.this.mainThreadPoster.wrapCallback(zendeskCallback).onSuccess(null);
                }
            }

            @Override // com.zendesk.service.ZendeskCallback
            public void onError(ErrorResponse errorResponse) {
                Logger.e(ZendeskChatProvider.LOG_TAG, "Failed to end chat. Reason: " + errorResponse.getReason(), new Object[0]);
                ZendeskChatProvider.this.chatSessionManager.reset();
                if (zendeskCallback != null) {
                    ZendeskChatProvider.this.mainThreadPoster.wrapCallback(zendeskCallback).onError(errorResponse);
                }
            }
        });
    }

    @Override // zendesk.chat.ChatProvider
    public void setTyping(boolean z) {
        this.chatSessionManager.getData().sendTyping(z);
    }

    @Override // zendesk.chat.ChatProvider
    public void sendOfflineForm(OfflineForm offlineForm, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().sendOfflineForm(offlineForm, zendeskCallback);
    }

    @Override // zendesk.chat.ChatProvider
    public ChatLog.AttachmentMessage sendFile(File file, FileUploadListener fileUploadListener) {
        return this.chatSessionManager.getData().sendFile(file, null, this.mainThreadPoster.wrapFileUploadListener(fileUploadListener));
    }

    @Override // zendesk.chat.ChatProvider
    public ChatLog.Message sendMessage(String str) {
        return this.chatSessionManager.getData().sendMessage(str, null);
    }

    @Override // zendesk.chat.ChatProvider
    public ChatLog.Message resendFailedMessage(String str) {
        return this.chatSessionManager.getData().resendFailedMessage(str, null);
    }

    @Override // zendesk.chat.ChatProvider
    public ChatLog.AttachmentMessage resendFailedFile(String str, FileUploadListener fileUploadListener) {
        return this.chatSessionManager.getData().resendFailedFile(str, null, fileUploadListener);
    }

    @Override // zendesk.chat.ChatProvider
    public boolean deleteFailedMessage(String str) {
        return this.chatSessionManager.getData().deleteFailedChatLog(str);
    }

    @Override // zendesk.chat.ChatProvider
    public void observeChatState(ObservationScope observationScope, Observer<ChatState> observer) {
        this.observableChatState.observe(observationScope, observer);
    }

    @Override // zendesk.chat.ChatProvider
    public ChatState getChatState() {
        return this.observableChatState.getData();
    }

    @Override // zendesk.chat.Observer
    public void update(ChatSession chatSession) {
        ObservationScope observationScope = new ObservationScope();
        this.observationScopeReference.getAndSet(observationScope).cancel();
        chatSession.observeChatState(observationScope, this.mainThreadPoster.wrapObserver(new Observer<ChatState>() { // from class: zendesk.chat.ZendeskChatProvider.2
            @Override // zendesk.chat.Observer
            public void update(ChatState chatState) {
                ZendeskChatProvider.this.observableChatState.setData(chatState);
            }
        }));
    }

    @Override // zendesk.chat.ChatProvider
    public void getChatInfo(final ZendeskCallback<ChatInfo> zendeskCallback) {
        JwtAuthenticator data = this.observableAuthenticator.getData();
        String loadMachineId = this.chatProvidersStorage.loadMachineId();
        if (this.chatSessionManager.getData().getConnectionStatus() == ConnectionStatus.CONNECTED && getChatState() != null) {
            zendeskCallback.onSuccess(new ChatInfo(getChatState().isChatting()));
            return;
        }
        if (StringUtils.hasLength(loadMachineId)) {
            this.chatService.getChatInfo(this.chatProvidersStorage.loadMachineId(), this.chatConfig.getAccountKey()).enqueue(new RetrofitZendeskCallbackAdapter(zendeskCallback));
            return;
        }
        if (data != null) {
            final ObservationScope observationScope = new ObservationScope();
            this.observableChatState.observe(observationScope, new Observer<ChatState>() { // from class: zendesk.chat.ZendeskChatProvider.3
                @Override // zendesk.chat.Observer
                public void update(ChatState chatState) {
                    if (chatState != null) {
                        observationScope.cancel();
                        zendeskCallback.onSuccess(new ChatInfo(chatState.isChatting()));
                        ChatSessionStatus chatSessionStatus = chatState.getChatSessionStatus();
                        if (chatSessionStatus == ChatSessionStatus.ENDED || chatSessionStatus == ChatSessionStatus.ENDING) {
                            Logger.d(ZendeskChatProvider.LOG_TAG, "JWT has been setup - chat ended, auto-disconnecting...", new Object[0]);
                            ZendeskChatProvider.this.chatSessionManager.getData().disconnect();
                        }
                    }
                }
            });
            Logger.d(LOG_TAG, "JWT has been setup - opening WS to get Chat Info", new Object[0]);
            this.chatSessionManager.getData().connect();
            return;
        }
        zendeskCallback.onSuccess(new ChatInfo(false));
    }
}
