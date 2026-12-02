package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponseAdapter;
import com.zendesk.service.ZendeskCallback;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import zendesk.chat.MessageAck;

/* loaded from: classes3.dex */
class SendCallbackManager {
    private static final long ACK_RECEIVE_TIMEOUT = TimeUnit.SECONDS.toMillis(15);
    private static final String ERROR_ACK_TIMEOUT = "error_ack_timeout";
    private static final String LOG_TAG = "SendCallbackManager";
    private final long ackReceiveTimeout;
    private final Map<String, Transmission> indexedTransactions = new HashMap();
    private final ScheduledExecutorService scheduledExecutorService;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SendCallbackManager create(ScheduledExecutorService scheduledExecutorService) {
        return new SendCallbackManager(scheduledExecutorService, ACK_RECEIVE_TIMEOUT);
    }

    SendCallbackManager(ScheduledExecutorService scheduledExecutorService, long j) {
        this.scheduledExecutorService = scheduledExecutorService;
        this.ackReceiveTimeout = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onMessageSent(final PathValue pathValue, final ZendeskCallback<PathValue> zendeskCallback) {
        this.indexedTransactions.put(pathValue.getId(), new Transmission(pathValue, this.scheduledExecutorService.schedule(new Runnable() { // from class: zendesk.chat.SendCallbackManager.1
            @Override // java.lang.Runnable
            public void run() {
                SendCallbackManager.this.indexedTransactions.remove(pathValue.getId());
                Logger.d(SendCallbackManager.LOG_TAG, "ACK timeout reached, id=" + pathValue.getId(), new Object[0]);
                zendeskCallback.onError(new ErrorResponseAdapter(SendCallbackManager.ERROR_ACK_TIMEOUT));
            }
        }, this.ackReceiveTimeout, TimeUnit.MILLISECONDS), zendeskCallback));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onMessageAcksReceived(List<MessageAck> list) {
        for (MessageAck messageAck : list) {
            Logger.d(LOG_TAG, "Message received: id = %s, status = %s", messageAck.getId(), messageAck.getStatus());
            onMessageAckReceived(messageAck);
        }
    }

    void onMessageAckReceived(MessageAck messageAck) {
        if (!this.indexedTransactions.containsKey(messageAck.getId())) {
            Logger.d(LOG_TAG, "ACK for untracked request received, id=" + messageAck.getId(), new Object[0]);
            return;
        }
        Transmission remove = this.indexedTransactions.remove(messageAck.getId());
        remove.scheduledTimeout.cancel(true);
        if (messageAck.getStatus() != MessageAck.Status.OK) {
            Logger.e(LOG_TAG, "ACK-FAILURE received, id=%s, status code=%d, error=%s", messageAck.getId(), messageAck.getStatusCode(), messageAck.getError());
            remove.callback.onError(new ErrorResponseAdapter(messageAck.getError()));
        } else {
            remove.callback.onSuccess(remove.pathValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class Transmission {
        private final ZendeskCallback<PathValue> callback;
        private final PathValue pathValue;
        private final ScheduledFuture scheduledTimeout;

        private Transmission(PathValue pathValue, ScheduledFuture scheduledFuture, ZendeskCallback<PathValue> zendeskCallback) {
            this.pathValue = pathValue;
            this.scheduledTimeout = scheduledFuture;
            this.callback = zendeskCallback;
        }
    }
}
