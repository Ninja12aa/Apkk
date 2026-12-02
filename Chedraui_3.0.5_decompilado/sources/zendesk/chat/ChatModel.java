package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.ZendeskCallback;
import com.zendesk.util.StringUtils;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Provider;
import zendesk.chat.ChatEngine;
import zendesk.chat.ChatFormStage;
import zendesk.chat.ChatStatusCheckStage;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.Update;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ChatModel implements ChatStatusCheckStage.ChatInitCompletion, ChatStatusCheckStage.ChatStartedCompletion, ChatStatusCheckStage.ChatEndedCompletion, ChatFormStage.PreChatFormCompletion, ChatFormStage.OfflineFormCompletion {
    private static final String LOG_TAG = "ChatModel";
    private final Provider<List<MessagingItem>> botMessagingItemProvider;
    private final CacheManager cacheManager;
    private final ChatConnectionSupervisor chatConnectionSupervisor;
    private final ChatLogBlacklister chatLogBlacklister;
    private final ChatObserverFactory chatProcessorFactory;
    private final ChatProvider chatProvider;
    private final ConnectionProvider connectionProvider;
    private final ObservableData<ChatEngine.Status> observableEngineStatus;
    private final ProfileProvider profileProvider;
    private final SettingsProvider settingsProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public ChatModel(ConnectionProvider connectionProvider, ProfileProvider profileProvider, SettingsProvider settingsProvider, ChatProvider chatProvider, ChatObserverFactory chatObserverFactory, ChatBotMessagingItems chatBotMessagingItems, ObservableData<ChatEngine.Status> observableData, ChatConnectionSupervisor chatConnectionSupervisor, ChatLogBlacklister chatLogBlacklister, CacheManager cacheManager) {
        this.connectionProvider = connectionProvider;
        this.profileProvider = profileProvider;
        this.settingsProvider = settingsProvider;
        this.chatProvider = chatProvider;
        this.chatProcessorFactory = chatObserverFactory;
        this.botMessagingItemProvider = chatBotMessagingItems;
        this.observableEngineStatus = observableData;
        this.chatConnectionSupervisor = chatConnectionSupervisor;
        this.chatLogBlacklister = chatLogBlacklister;
        this.cacheManager = cacheManager;
    }

    @Override // zendesk.chat.ChatStatusCheckStage.ChatInitCompletion
    public void onChatInit(ChatContext chatContext) {
        this.chatProvider.requestChat();
        if (chatContext.handedOverToChat) {
            sendInitialMessage(chatContext.messagingApi.getConversationLog().getLog());
        }
        onChatStarted(chatContext);
    }

    @Override // zendesk.chat.ChatStatusCheckStage.ChatStartedCompletion
    public void onChatStarted(ChatContext chatContext) {
        Observer<ChatSettings> chatSettingsObserver = this.chatProcessorFactory.chatSettingsObserver(chatContext);
        Observer<ChatState> chatStateObserver = this.chatProcessorFactory.chatStateObserver(chatContext, this.botMessagingItemProvider);
        Observer<ConnectionStatus> connectionStatusObserver = this.chatProcessorFactory.connectionStatusObserver(chatContext);
        final ObservationScope observationScope = new ObservationScope();
        this.connectionProvider.observeConnectionStatus(observationScope, connectionStatusObserver);
        this.settingsProvider.observeChatSettings(observationScope, chatSettingsObserver);
        this.chatProvider.observeChatState(observationScope, chatStateObserver);
        this.connectionProvider.connect();
        this.chatConnectionSupervisor.activate();
        this.observableEngineStatus.addObserver(new Observer<ChatEngine.Status>() { // from class: zendesk.chat.ChatModel.1
            @Override // zendesk.chat.Observer
            public void update(ChatEngine.Status status) {
                if (status != ChatEngine.Status.ENGINE_STOPPED) {
                    return;
                }
                ChatModel.this.observableEngineStatus.removeObserver(this);
                ChatModel.this.chatConnectionSupervisor.deactivate();
                ChatModel.this.connectionProvider.disconnect();
                ChatModel.this.cacheManager.clearCache();
                observationScope.cancel();
            }
        });
    }

    @Override // zendesk.chat.ChatStatusCheckStage.ChatEndedCompletion
    public void onChatEnded(ChatContext chatContext) {
        chatContext.updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(false));
        this.chatProcessorFactory.chatStateObserver(chatContext, this.botMessagingItemProvider).update(this.chatProvider.getChatState());
    }

    @Override // zendesk.chat.ChatFormStage.PreChatFormCompletion
    public void onPreChatFormCompleted(final ChatContext chatContext, VisitorInfo visitorInfo, final Department department, final String str) {
        Logger.d(LOG_TAG, "onPreChatFormCompleted: initializing session...", new Object[0]);
        chatContext.updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(false));
        chatContext.updateObserver.update(Update.State.UpdateInputFieldState.resetHintToDefault());
        this.profileProvider.setVisitorInfo(visitorInfo, null);
        if (department != null) {
            this.chatProvider.setDepartment(department.getName(), new ZendeskCallback<Void>() { // from class: zendesk.chat.ChatModel.2
                @Override // com.zendesk.service.ZendeskCallback
                public void onSuccess(Void r2) {
                    ChatModel.this.sendInitialMessage(str);
                    chatContext.updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(true));
                }

                @Override // com.zendesk.service.ZendeskCallback
                public void onError(ErrorResponse errorResponse) {
                    if (ChatModel.this.chatProvider.getChatState() != null && ChatModel.this.chatProvider.getChatState().isChatting()) {
                        Logger.d(ChatModel.LOG_TAG, "Setting the department %s has failed. Chat is already ongoing. Are you using a server side trigger to send a message?", department.getName());
                    } else {
                        Logger.d(ChatModel.LOG_TAG, "onPreChatFormCompleted: failed to set department. Department ID: %s, Failure Reason: %s", Long.valueOf(department.getId()), errorResponse.getReason());
                    }
                    ChatModel.this.sendInitialMessage(str);
                    chatContext.updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(true));
                }
            });
        } else {
            sendInitialMessage(str);
            chatContext.updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(true));
        }
        onChatInit(chatContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendInitialMessage(String str) {
        if (StringUtils.hasLength(str)) {
            this.chatLogBlacklister.blacklist(this.chatProvider.sendMessage(str));
        }
    }

    @Override // zendesk.chat.ChatFormStage.OfflineFormCompletion
    public void onOfflineFormCompleted(ChatContext chatContext, OfflineForm offlineForm) {
        Logger.d(LOG_TAG, "onOfflineFormCompleted: submitting form...", new Object[0]);
        chatContext.updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(false));
        this.connectionProvider.connect();
        this.chatConnectionSupervisor.deactivate();
        this.chatProvider.sendOfflineForm(offlineForm, new ZendeskCallback<Void>() { // from class: zendesk.chat.ChatModel.3
            @Override // com.zendesk.service.ZendeskCallback
            public void onSuccess(Void r3) {
                ChatModel.this.connectionProvider.disconnect();
                Logger.d(ChatModel.LOG_TAG, "onOfflineFormCompleted: submission completed", new Object[0]);
            }

            @Override // com.zendesk.service.ZendeskCallback
            public void onError(ErrorResponse errorResponse) {
                ChatModel.this.connectionProvider.disconnect();
                Logger.e(ChatModel.LOG_TAG, "onOfflineFormCompleted: submission failed, reason=%s", errorResponse.getReason());
            }
        });
    }
}
