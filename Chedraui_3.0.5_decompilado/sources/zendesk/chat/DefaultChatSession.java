package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.ErrorResponseAdapter;
import com.zendesk.service.ZendeskCallback;
import com.zendesk.util.StringUtils;
import java.io.File;
import java.util.List;
import java.util.Queue;
import zendesk.chat.ChatLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class DefaultChatSession implements ChatSession, Observer<ChatPhase> {
    private static final String LOG_TAG = "ChatSession";
    private final Connection connection;
    private final DataStore dataStore;
    private final MessageIdGenerator messageIdGenerator;
    private final PathValueSender pathValueSender;
    private final Queue<Runnable> requestQueue;
    private final RequestSender requestSender;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultChatSession(DataStore dataStore, Connection connection, Queue<Runnable> queue, PathValueSender pathValueSender, RequestSender requestSender, MessageIdGenerator messageIdGenerator) {
        this.dataStore = dataStore;
        this.connection = connection;
        this.requestQueue = queue;
        this.pathValueSender = pathValueSender;
        this.requestSender = requestSender;
        this.messageIdGenerator = messageIdGenerator;
        dataStore.getConnectionStateMachine().addObserver(pathValueSender);
        dataStore.getChatStateStore().addObserver(messageIdGenerator);
        dataStore.getObservableChatPhase().addObserver(this);
    }

    @Override // zendesk.chat.ChatSession
    public void connect() {
        this.connection.open();
    }

    @Override // zendesk.chat.ChatSession
    public void disconnect() {
        this.connection.close();
    }

    @Override // zendesk.chat.ChatSession
    public void endChat(final ZendeskCallback<Void> zendeskCallback) {
        this.dataStore.getChatStateStore().updateChatStatus(ChatSessionStatus.ENDING);
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.1
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createEndChatFlag(), DefaultChatSession.errorCallback(new ZendeskCallback<Void>() { // from class: zendesk.chat.DefaultChatSession.1.1
                    @Override // com.zendesk.service.ZendeskCallback
                    public void onSuccess(Void r2) {
                        DefaultChatSession.this.disconnect();
                        if (zendeskCallback != null) {
                            zendeskCallback.onSuccess(null);
                        }
                    }

                    @Override // com.zendesk.service.ZendeskCallback
                    public void onError(ErrorResponse errorResponse) {
                        DefaultChatSession.this.disconnect();
                        if (zendeskCallback != null) {
                            zendeskCallback.onError(errorResponse);
                        }
                    }
                }, "Failed to end chat."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void sendChatRating(final ChatRating chatRating, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.2
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.chatRating(chatRating), DefaultChatSession.errorCallback(zendeskCallback, "Failed to rate the chat."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void sendChatComment(final String str, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.3
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.chatComment(str), DefaultChatSession.errorCallback(zendeskCallback, "Failed to comment the chat."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void sendEmailTranscript(final String str, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.4
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.chatTranscript(str), DefaultChatSession.errorCallback(zendeskCallback, "Failed to update transcript email"));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void setDepartment(final String str, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.5
            @Override // java.lang.Runnable
            public void run() {
                if (DefaultChatSession.this.dataStore.getObservableChatPhase().getData() == ChatPhase.ACTIVE) {
                    ErrorResponseAdapter errorResponseAdapter = new ErrorResponseAdapter("active chat");
                    Logger.e(DefaultChatSession.LOG_TAG, "Unable to set a department. | reason: %s", errorResponseAdapter.getReason());
                    ZendeskCallback zendeskCallback2 = zendeskCallback;
                    if (zendeskCallback2 != null) {
                        zendeskCallback2.onError(errorResponseAdapter);
                        return;
                    }
                    return;
                }
                if (StringUtils.isEmpty(str)) {
                    DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createDepartmentPref(null), DefaultChatSession.errorCallback(zendeskCallback, "Failed to clear a department."));
                    return;
                }
                for (Department department : DefaultChatSession.this.dataStore.getObservableAccount().getData().getDepartments()) {
                    if (department.getName().equals(str)) {
                        DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createDepartmentPref(Long.valueOf(department.getId())), DefaultChatSession.errorCallback(zendeskCallback, "Failed to set a department."));
                        return;
                    }
                }
                ErrorResponseAdapter errorResponseAdapter2 = new ErrorResponseAdapter("unknown department");
                Logger.e(DefaultChatSession.LOG_TAG, "Failed to set a department. | reason: %s", errorResponseAdapter2.getReason());
                ZendeskCallback zendeskCallback3 = zendeskCallback;
                if (zendeskCallback3 != null) {
                    zendeskCallback3.onError(errorResponseAdapter2);
                }
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void setDepartment(final long j, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.6
            @Override // java.lang.Runnable
            public void run() {
                if (DefaultChatSession.this.dataStore.getObservableChatPhase().getData() == ChatPhase.ACTIVE) {
                    ErrorResponseAdapter errorResponseAdapter = new ErrorResponseAdapter("active chat");
                    Logger.e(DefaultChatSession.LOG_TAG, "Unable to set a department. | reason: %s", errorResponseAdapter.getReason());
                    ZendeskCallback zendeskCallback2 = zendeskCallback;
                    if (zendeskCallback2 != null) {
                        zendeskCallback2.onError(errorResponseAdapter);
                    }
                }
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createDepartmentPref(Long.valueOf(j)), DefaultChatSession.errorCallback(zendeskCallback, "Failed to set a department."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void setVisitorInfo(final VisitorInfo visitorInfo, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.7
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createVisitorInfoUpdate(visitorInfo), DefaultChatSession.errorCallback(zendeskCallback, "Failed to set visitor info."));
                DefaultChatSession.this.dataStore.getObservableVisitorInfo().setData(visitorInfo);
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void requestChat() {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.8
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createRequestChat(), DefaultChatSession.errorCallback(null, "Failed to request chat."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void sendTyping(final boolean z) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.9
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createVisitorTypingStatus(z), DefaultChatSession.errorCallback(null, "Failed to send visitor typing."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void sendOfflineForm(final OfflineForm offlineForm, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.10
            @Override // java.lang.Runnable
            public void run() {
                if (StringUtils.isEmpty(offlineForm.getMessage())) {
                    ErrorResponseAdapter errorResponseAdapter = new ErrorResponseAdapter("Empty message");
                    Logger.e(DefaultChatSession.LOG_TAG, "Failed to send an offline form | reason: %s", errorResponseAdapter.getReason());
                    ZendeskCallback zendeskCallback2 = zendeskCallback;
                    if (zendeskCallback2 != null) {
                        zendeskCallback2.onError(errorResponseAdapter);
                        return;
                    }
                    return;
                }
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.offlineForm(offlineForm), DefaultChatSession.errorCallback(zendeskCallback, "Failed to send an offline form"));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void sendPushToken(final String str, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.11
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createPushTokenUpdate(str), DefaultChatSession.errorCallback(zendeskCallback, "Failed to send push token."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void sendVisitorPath(final VisitorPath visitorPath, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.12
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createVisitorPathUpdate(visitorPath), DefaultChatSession.errorCallback(zendeskCallback, "Failed to send visitor path."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void addVisitorTags(final List<String> list, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.13
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.createVisitorTags(list), DefaultChatSession.errorCallback(zendeskCallback, "Failed to add visitor tags."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void removeVisitorTags(final List<String> list, final ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.14
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.removeVisitorTags(list), DefaultChatSession.errorCallback(zendeskCallback, "Failed to remove visitor tags."));
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void setVisitorNote(final String str, ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.15
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.setNotes(str), null);
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public void appendVisitorNote(final String str, ZendeskCallback<Void> zendeskCallback) {
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.16
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.pathValueSender.enqueue(DnUpdateModels.appendNotes(str), null);
            }
        });
    }

    @Override // zendesk.chat.ChatSession
    public ChatLog.AttachmentMessage sendFile(final File file, final ZendeskCallback<ChatLog.AttachmentMessage> zendeskCallback, final FileUploadListener fileUploadListener) {
        final long newId = this.messageIdGenerator.newId();
        final ChatLog.AttachmentMessage attachmentMessage = DnConverterUtils.attachmentMessage(newId, file, this.dataStore, DeliveryStatus.PENDING);
        final ChatStateStore chatStateStore = this.dataStore.getChatStateStore();
        final CompletionCallback<DeliveryStatus> completionCallback = new CompletionCallback<DeliveryStatus>() { // from class: zendesk.chat.DefaultChatSession.17
            @Override // zendesk.chat.CompletionCallback
            public void onCompleted(DeliveryStatus deliveryStatus) {
                chatStateStore.insertLocalAttachmentMessageLog(DnConverterUtils.attachmentMessage(newId, file, DefaultChatSession.this.dataStore, deliveryStatus));
                if (zendeskCallback != null) {
                    if (DeliveryStatus.hasFailed(deliveryStatus)) {
                        Logger.w(DefaultChatSession.LOG_TAG, "Failed to send file. | reason: %s, id=%s", deliveryStatus, attachmentMessage.getId());
                        zendeskCallback.onError(DeliveryStatus.toErrorResponse(deliveryStatus));
                    } else {
                        zendeskCallback.onSuccess(chatStateStore.findChatLog(String.valueOf(newId)));
                    }
                }
            }
        };
        chatStateStore.insertLocalAttachmentMessageLog(attachmentMessage);
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.18
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.requestSender.sendFile(newId, file, fileUploadListener, completionCallback);
            }
        });
        return attachmentMessage;
    }

    @Override // zendesk.chat.ChatSession
    public ChatLog.Message sendMessage(final String str, final ZendeskCallback<ChatLog.Message> zendeskCallback) {
        final long newId = this.messageIdGenerator.newId();
        final ChatLog.Message message = DnConverterUtils.message(newId, str, this.dataStore, DeliveryStatus.PENDING);
        final ChatStateStore chatStateStore = this.dataStore.getChatStateStore();
        final CompletionCallback<DeliveryStatus> completionCallback = new CompletionCallback<DeliveryStatus>() { // from class: zendesk.chat.DefaultChatSession.19
            @Override // zendesk.chat.CompletionCallback
            public void onCompleted(DeliveryStatus deliveryStatus) {
                chatStateStore.insertLocalMessageLog(DnConverterUtils.message(newId, str, DefaultChatSession.this.dataStore, deliveryStatus));
                if (zendeskCallback != null) {
                    if (DeliveryStatus.hasFailed(deliveryStatus)) {
                        Logger.w(DefaultChatSession.LOG_TAG, "Failed to send message. | reason: %s, id=%s", deliveryStatus, message.getId());
                        zendeskCallback.onError(DeliveryStatus.toErrorResponse(deliveryStatus));
                    } else {
                        zendeskCallback.onSuccess(chatStateStore.findChatLog(String.valueOf(newId)));
                    }
                }
            }
        };
        chatStateStore.insertLocalMessageLog(message);
        enqueue(new Runnable() { // from class: zendesk.chat.DefaultChatSession.20
            @Override // java.lang.Runnable
            public void run() {
                DefaultChatSession.this.requestSender.sendMessage(newId, str, completionCallback);
            }
        });
        return message;
    }

    @Override // zendesk.chat.ChatSession
    public boolean deleteFailedChatLog(String str) {
        ChatStateStore chatStateStore = this.dataStore.getChatStateStore();
        if (chatStateStore.deleteLocalMessageLog(str) != null || chatStateStore.deleteLocalAttachmentMessageLog(str) != null) {
            return true;
        }
        Logger.w(LOG_TAG, "Unable to delete the failed message. Invalid chat log id=%s", str);
        return false;
    }

    @Override // zendesk.chat.ChatSession
    public ChatLog.Message resendFailedMessage(String str, ZendeskCallback<ChatLog.Message> zendeskCallback) {
        ChatLog.Message deleteLocalMessageLog = this.dataStore.getChatStateStore().deleteLocalMessageLog(str);
        if (deleteLocalMessageLog == null) {
            Logger.w(LOG_TAG, "Unable to resend the failed message. Invalid chat log id=%s", str);
            return null;
        }
        return sendMessage(deleteLocalMessageLog.getMessage(), zendeskCallback);
    }

    @Override // zendesk.chat.ChatSession
    public ChatLog.AttachmentMessage resendFailedFile(String str, ZendeskCallback<ChatLog.AttachmentMessage> zendeskCallback, FileUploadListener fileUploadListener) {
        ChatLog.AttachmentMessage deleteLocalAttachmentMessageLog = this.dataStore.getChatStateStore().deleteLocalAttachmentMessageLog(str);
        if (deleteLocalAttachmentMessageLog == null) {
            Logger.w(LOG_TAG, "Unable to resend the failed file. Invalid chat log id=%s", str);
            return null;
        }
        return sendFile(deleteLocalAttachmentMessageLog.getAttachment().getFile(), zendeskCallback, fileUploadListener);
    }

    @Override // zendesk.chat.ChatSession
    public ConnectionStatus getConnectionStatus() {
        return this.dataStore.getConnectionStateMachine().getData();
    }

    @Override // zendesk.chat.ChatSession
    public void observeConnectionStatus(ObservationScope observationScope, Observer<ConnectionStatus> observer) {
        this.dataStore.getConnectionStateMachine().observe(observationScope, observer);
    }

    @Override // zendesk.chat.ChatSession
    public void observeChatState(ObservationScope observationScope, Observer<ChatState> observer) {
        this.dataStore.getChatStateStore().observe(observationScope, observer);
    }

    @Override // zendesk.chat.ChatSession
    public void observeChatSettings(ObservationScope observationScope, Observer<ChatSettings> observer) {
        this.dataStore.getObservableChatSettings().observe(observationScope, observer);
    }

    @Override // zendesk.chat.ChatSession
    public void observeAccount(ObservationScope observationScope, Observer<Account> observer) {
        this.dataStore.getObservableAccount().observe(observationScope, observer);
    }

    @Override // zendesk.chat.ChatSession
    public void observeVisitorInfo(ObservationScope observationScope, Observer<VisitorInfo> observer) {
        this.dataStore.getObservableVisitorInfo().observe(observationScope, observer);
    }

    @Override // zendesk.chat.Observer
    public void update(ChatPhase chatPhase) {
        processQueue();
    }

    private void processQueue() {
        if (this.dataStore.getObservableChatPhase().getData() != ChatPhase.INIT) {
            while (!this.requestQueue.isEmpty()) {
                this.requestQueue.remove().run();
            }
        }
    }

    private void enqueue(Runnable runnable) {
        this.requestQueue.add(runnable);
        processQueue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ZendeskCallback<PathValue> errorCallback(final ZendeskCallback<Void> zendeskCallback, final String str) {
        return new ZendeskCallback<PathValue>() { // from class: zendesk.chat.DefaultChatSession.21
            @Override // com.zendesk.service.ZendeskCallback
            public void onSuccess(PathValue pathValue) {
                ZendeskCallback zendeskCallback2 = ZendeskCallback.this;
                if (zendeskCallback2 != null) {
                    zendeskCallback2.onSuccess(null);
                }
            }

            @Override // com.zendesk.service.ZendeskCallback
            public void onError(ErrorResponse errorResponse) {
                Logger.w(DefaultChatSession.LOG_TAG, "%s | reason: %s", str, errorResponse.getReason());
                ZendeskCallback zendeskCallback2 = ZendeskCallback.this;
                if (zendeskCallback2 != null) {
                    zendeskCallback2.onError(errorResponse);
                }
            }
        };
    }
}
