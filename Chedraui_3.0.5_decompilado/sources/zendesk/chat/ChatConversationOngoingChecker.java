package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.ZendeskCallback;
import javax.inject.Inject;
import zendesk.messaging.Engine;

/* loaded from: classes3.dex */
class ChatConversationOngoingChecker {
    private static final String LOG_TAG = "ChatConversationOngoing";
    private final ChatProvider chatProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public ChatConversationOngoingChecker(ChatProvider chatProvider) {
        this.chatProvider = chatProvider;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void isConversationOngoing(final Engine.ConversationOnGoingCallback conversationOnGoingCallback, final Engine engine) {
        this.chatProvider.getChatInfo(new ZendeskCallback<ChatInfo>() { // from class: zendesk.chat.ChatConversationOngoingChecker.1
            @Override // com.zendesk.service.ZendeskCallback
            public void onSuccess(ChatInfo chatInfo) {
                conversationOnGoingCallback.onConversationOngoing(engine, chatInfo.isChatting());
            }

            @Override // com.zendesk.service.ZendeskCallback
            public void onError(ErrorResponse errorResponse) {
                Logger.e(ChatConversationOngoingChecker.LOG_TAG, "Failed to check if we are already chatting.", errorResponse);
                conversationOnGoingCallback.onConversationOngoing(engine, false);
            }
        });
    }
}
