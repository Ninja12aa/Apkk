package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.util.CollectionUtils;
import java.io.File;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class RequestSender implements CompletionCallback<DeliveryStatus>, Observer<ConnectionStatus> {
    private static final String LOG_TAG = "RequestSender";
    private final ConnectionStateMachine connectionStateMachine;
    private final DataNode dataNode;
    private final DeliveryStatusMonitor deliveryStatusMonitor;
    private final FileUploader fileUploader;
    private final PathValueSender pathValueSender;
    private final Queue<Request> requestQueue = new ConcurrentLinkedQueue();
    private final AtomicBoolean processing = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestSender(DataNode dataNode, PathValueSender pathValueSender, FileUploader fileUploader, ConnectionStateMachine connectionStateMachine) {
        this.dataNode = dataNode;
        this.pathValueSender = pathValueSender;
        this.fileUploader = fileUploader;
        this.deliveryStatusMonitor = DeliveryStatusMonitor.install(dataNode);
        this.connectionStateMachine = connectionStateMachine;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendFile(long j, File file, FileUploadListener fileUploadListener, CompletionCallback<DeliveryStatus> completionCallback) {
        enqueue(new SendFileRequest(j, file, fileUploadListener, completionCallback, this, this.fileUploader, this.dataNode, this.deliveryStatusMonitor));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendMessage(long j, String str, CompletionCallback<DeliveryStatus> completionCallback) {
        enqueue(new SendMessageRequest(j, str, this.pathValueSender, completionCallback, this, this.deliveryStatusMonitor));
    }

    void enqueue(Request request) {
        ConnectionStatus data = this.connectionStateMachine.getData();
        if (!this.processing.get() && (data == ConnectionStatus.FAILED || data == ConnectionStatus.UNREACHABLE)) {
            Logger.d(LOG_TAG, "enqueue: connectionStatus=%s | Cancelling incoming request...", data);
            request.cancel();
        } else if (this.processing.compareAndSet(false, true)) {
            request.execute();
        } else {
            this.requestQueue.add(request);
        }
    }

    @Override // zendesk.chat.CompletionCallback
    public void onCompleted(DeliveryStatus deliveryStatus) {
        if (deliveryStatus == DeliveryStatus.DELIVERED) {
            if (this.requestQueue.isEmpty()) {
                this.processing.set(false);
                return;
            } else {
                this.requestQueue.remove().execute();
                return;
            }
        }
        Logger.d(LOG_TAG, "onCompleted: deliveryStatus=%s | Current request failed, cancelling %d pending requests...", deliveryStatus, Integer.valueOf(this.requestQueue.size()));
        while (!this.requestQueue.isEmpty()) {
            this.requestQueue.remove().cancel();
        }
        this.processing.set(false);
    }

    @Override // zendesk.chat.Observer
    public void update(ConnectionStatus connectionStatus) {
        if (connectionStatus == ConnectionStatus.UNREACHABLE || (connectionStatus == ConnectionStatus.FAILED && CollectionUtils.isNotEmpty(this.requestQueue))) {
            Logger.d(LOG_TAG, "update: connectionStatus=%s | Cancelling %d pending requests...", connectionStatus, Integer.valueOf(this.requestQueue.size()));
            this.requestQueue.remove().cancel();
        }
    }
}
