package zendesk.chat;

import com.zendesk.logger.Logger;
import java.util.List;

/* loaded from: classes3.dex */
class MessageIdGenerator implements Observer<ChatState> {
    private static final String LOG_TAG = "MessageIdGenerator";
    private final Clock clock = Clock.SYSTEM_CLOCK;
    private long lastMillis;

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long newId() {
        long nowMillis;
        nowMillis = this.clock.nowMillis();
        if (nowMillis <= this.lastMillis) {
            Logger.d(LOG_TAG, "Collision detected, regenerating id...", new Object[0]);
            nowMillis = this.lastMillis + 1;
        }
        this.lastMillis = nowMillis;
        return nowMillis;
    }

    @Override // zendesk.chat.Observer
    public synchronized void update(ChatState chatState) {
        List<ChatLog> chatLogs = chatState.getChatLogs();
        if (chatLogs.isEmpty()) {
            return;
        }
        long lastModifiedTimestamp = chatLogs.get(chatLogs.size() - 1).getLastModifiedTimestamp();
        if (lastModifiedTimestamp > this.lastMillis) {
            this.lastMillis = lastModifiedTimestamp;
        }
    }
}
