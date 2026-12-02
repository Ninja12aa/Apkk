package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.ErrorResponseAdapter;
import com.zendesk.service.ZendeskCallback;
import com.zendesk.util.CollectionUtils;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class PathValueSender implements Observer<ConnectionStatus> {
    private static final String LOG_TAG = "PathValueSender";
    private final Connection connection;
    private final Queue<Request> requestQueue = new LinkedBlockingQueue();
    private final AtomicBoolean isProcessing = new AtomicBoolean(false);
    private final AtomicBoolean isConnected = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public PathValueSender(Connection connection) {
        this.connection = connection;
    }

    public void enqueue(PathValue pathValue, ZendeskCallback<PathValue> zendeskCallback) {
        Logger.d(LOG_TAG, "enqueue: pending path update(%s)", pathValue.getPath());
        this.requestQueue.add(new Request(pathValue, zendeskCallback));
        if (this.isProcessing.compareAndSet(false, true)) {
            processQueue();
        }
    }

    @Override // zendesk.chat.Observer
    public void update(ConnectionStatus connectionStatus) {
        Logger.d(LOG_TAG, "update: " + connectionStatus, new Object[0]);
        this.isConnected.set(connectionStatus == ConnectionStatus.CONNECTED);
        if (connectionStatus == ConnectionStatus.UNREACHABLE || connectionStatus == ConnectionStatus.FAILED) {
            failAll(new ErrorResponseAdapter("connectionStatus == " + connectionStatus));
            return;
        }
        if (this.isProcessing.compareAndSet(false, true)) {
            processQueue();
        }
    }

    private void failAll(ErrorResponse errorResponse) {
        Logger.d(LOG_TAG, "failAll: %s | Cancelling %d pending requests...", errorResponse.getReason(), Integer.valueOf(this.requestQueue.size()));
        while (CollectionUtils.isNotEmpty(this.requestQueue)) {
            ZendeskCallback zendeskCallback = this.requestQueue.remove().callback;
            if (zendeskCallback != null) {
                zendeskCallback.onError(errorResponse);
            }
        }
        this.isProcessing.set(false);
    }

    private void processQueue() {
        Logger.d(LOG_TAG, "processQueue: isConnected=%b, queueSize=%d", Boolean.valueOf(this.isConnected.get()), Integer.valueOf(this.requestQueue.size()));
        if (this.requestQueue.isEmpty()) {
            this.isProcessing.set(false);
            return;
        }
        if (!this.isConnected.get()) {
            this.isProcessing.set(false);
            return;
        }
        while (CollectionUtils.isNotEmpty(this.requestQueue)) {
            Request element = this.requestQueue.element();
            if (this.connection.send(element.pathValue, element.callback)) {
                this.requestQueue.remove();
            } else {
                this.isProcessing.set(false);
                return;
            }
        }
        this.isProcessing.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class Request {
        private final ZendeskCallback<PathValue> callback;
        private final PathValue pathValue;

        private Request(PathValue pathValue, ZendeskCallback<PathValue> zendeskCallback) {
            this.pathValue = pathValue;
            this.callback = zendeskCallback;
        }
    }
}
