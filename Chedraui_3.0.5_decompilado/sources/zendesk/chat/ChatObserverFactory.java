package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.util.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import zendesk.chat.ChatLog;
import zendesk.messaging.AttachmentSettings;
import zendesk.messaging.ConnectionState;
import zendesk.messaging.Engine;
import zendesk.messaging.MenuItem;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.Update;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ChatObserverFactory {
    private static Map<ConnectionStatus, Update.State.UpdateConnectionState> connectionStateMappings;
    private final ChatConnectionSupervisor chatConnectionSupervisor;
    private final ChatLogMapper chatLogMapper;
    private final ChatProvider chatProvider;

    static {
        EnumMap enumMap = new EnumMap(ConnectionStatus.class);
        connectionStateMappings = enumMap;
        enumMap.put((EnumMap) ConnectionStatus.DISCONNECTED, (ConnectionStatus) new Update.State.UpdateConnectionState(ConnectionState.DISCONNECTED));
        connectionStateMappings.put(ConnectionStatus.CONNECTING, new Update.State.UpdateConnectionState(ConnectionState.CONNECTING));
        connectionStateMappings.put(ConnectionStatus.CONNECTED, new Update.State.UpdateConnectionState(ConnectionState.CONNECTED));
        connectionStateMappings.put(ConnectionStatus.RECONNECTING, new Update.State.UpdateConnectionState(ConnectionState.RECONNECTING));
        connectionStateMappings.put(ConnectionStatus.FAILED, new Update.State.UpdateConnectionState(ConnectionState.FAILED));
        connectionStateMappings.put(ConnectionStatus.UNREACHABLE, new Update.State.UpdateConnectionState(ConnectionState.UNREACHABLE));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public ChatObserverFactory(ChatLogMapper chatLogMapper, ChatProvider chatProvider, ChatConnectionSupervisor chatConnectionSupervisor) {
        this.chatLogMapper = chatLogMapper;
        this.chatProvider = chatProvider;
        this.chatConnectionSupervisor = chatConnectionSupervisor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Observer<ChatState> chatStateObserver(final ChatContext chatContext, final Provider<List<MessagingItem>> provider) {
        return new Observer<ChatState>() { // from class: zendesk.chat.ChatObserverFactory.1
            private static final String LOG_TAG = "ChatStateObserver";
            private String boundChatId;
            private boolean hasNonTriggerMessage;

            @Override // zendesk.chat.Observer
            public void update(ChatState chatState) {
                String chatId = chatState.getChatId();
                Engine.UpdateObserver updateObserver = chatContext.updateObserver;
                if (StringUtils.hasLength(this.boundChatId) && !this.boundChatId.equals(chatId) && this.hasNonTriggerMessage) {
                    Logger.d(LOG_TAG, "Chat ended, updating UI...", new Object[0]);
                    updateObserver.update(new Update.ApplyMenuItems(new MenuItem[0]));
                    updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(false));
                    ChatObserverFactory.this.chatConnectionSupervisor.deactivate();
                    return;
                }
                if (StringUtils.hasLength(this.boundChatId) && !this.boundChatId.equals(chatId) && !this.hasNonTriggerMessage) {
                    this.boundChatId = chatId;
                    Logger.d(LOG_TAG, "Engine rebound to chat with id=%s", chatId);
                    return;
                }
                this.boundChatId = chatId;
                this.hasNonTriggerMessage = ChatObserverFactory.hasNonTriggerMessage(chatState.getChatLogs());
                Logger.d(LOG_TAG, "Engine bound to chat with id=%s", this.boundChatId);
                ChatSessionStatus chatSessionStatus = chatState.getChatSessionStatus();
                ArrayList arrayList = new ArrayList((Collection) provider.get());
                arrayList.addAll(ChatObserverFactory.this.chatLogMapper.convert(chatState, chatContext.messagingApi.getBotAgentDetails()));
                ArrayList arrayList2 = new ArrayList();
                Iterator<ChatMenuAction> it = chatContext.chatConfiguration.getChatMenuActions().iterator();
                while (it.hasNext()) {
                    int i = AnonymousClass4.$SwitchMap$zendesk$chat$ChatMenuAction[it.next().ordinal()];
                    if (i == 1) {
                        arrayList2.add(ChatEngine.MENU_ITEM_END_CHAT);
                    } else if (i == 2) {
                        arrayList2.add(ChatEngine.MENU_ITEM_CHAT_TRANSCRIPT);
                    }
                }
                updateObserver.update(new Update.State.ApplyMessagingItems(arrayList));
                updateObserver.update(ChatObserverFactory.this.chatLogMapper.getTypingUpdate(chatState));
                if (chatSessionStatus == ChatSessionStatus.ENDING || chatSessionStatus == ChatSessionStatus.ENDED) {
                    updateObserver.update(new Update.ApplyMenuItems(new MenuItem[0]));
                    updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(false));
                    ChatObserverFactory.this.chatConnectionSupervisor.deactivate();
                } else if (chatSessionStatus == ChatSessionStatus.STARTED) {
                    updateObserver.update(new Update.ApplyMenuItems(arrayList2));
                    updateObserver.update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(true));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.chat.ChatObserverFactory$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$ChatMenuAction;

        static {
            int[] iArr = new int[ChatMenuAction.values().length];
            $SwitchMap$zendesk$chat$ChatMenuAction = iArr;
            try {
                iArr[ChatMenuAction.END_CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$chat$ChatMenuAction[ChatMenuAction.CHAT_TRANSCRIPT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Observer<ChatSettings> chatSettingsObserver(final ChatContext chatContext) {
        return new Observer<ChatSettings>() { // from class: zendesk.chat.ChatObserverFactory.2
            @Override // zendesk.chat.Observer
            public void update(ChatSettings chatSettings) {
                AttachmentSettings attachmentSettings = new AttachmentSettings(chatSettings.getMaxFileSize(), chatSettings.isFileSendingEnabled());
                ChatState chatState = ChatObserverFactory.this.chatProvider.getChatState();
                chatContext.updateObserver.update(new Update.State.UpdateInputFieldState(null, Boolean.valueOf((chatState != null && chatState.getChatSessionStatus() == ChatSessionStatus.ENDING && chatState.getChatSessionStatus() == ChatSessionStatus.ENDED) ? false : true), attachmentSettings, null));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Observer<ConnectionStatus> connectionStatusObserver(final ChatContext chatContext) {
        return new Observer<ConnectionStatus>() { // from class: zendesk.chat.ChatObserverFactory.3
            @Override // zendesk.chat.Observer
            public void update(ConnectionStatus connectionStatus) {
                chatContext.updateObserver.update((Update) ChatObserverFactory.connectionStateMappings.get(connectionStatus));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasNonTriggerMessage(List<ChatLog> list) {
        for (ChatLog chatLog : list) {
            ChatLog.Type type = chatLog.getType();
            if (chatLog.getChatParticipant() != ChatParticipant.TRIGGER && (type == ChatLog.Type.MESSAGE || type == ChatLog.Type.ATTACHMENT_MESSAGE)) {
                return true;
            }
        }
        return false;
    }
}
