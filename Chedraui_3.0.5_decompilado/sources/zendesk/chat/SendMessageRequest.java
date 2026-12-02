package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.ZendeskCallback;
import zendesk.chat.DeliveryStatusMonitor;

/* loaded from: classes3.dex */
final class SendMessageRequest extends ZendeskCallback<PathValue> implements Request, DeliveryStatusMonitor.Listener {
    private static final String LOG_TAG = "SendMessageRequest";
    private final DeliveryStatusMonitor deliveryStatusMonitor;
    private final CompletionCallback<DeliveryStatus> externalCompletion;
    private final CompletionCallback<DeliveryStatus> internalCompletion;
    private final String message;
    private final PathValueSender pathValueSender;
    private final long timestamp;

    @Override // com.zendesk.service.ZendeskCallback
    public void onSuccess(PathValue pathValue) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SendMessageRequest(long j, String str, PathValueSender pathValueSender, CompletionCallback<DeliveryStatus> completionCallback, CompletionCallback<DeliveryStatus> completionCallback2, DeliveryStatusMonitor deliveryStatusMonitor) {
        this.timestamp = j;
        this.message = str;
        this.pathValueSender = pathValueSender;
        this.externalCompletion = completionCallback;
        this.internalCompletion = completionCallback2;
        this.deliveryStatusMonitor = deliveryStatusMonitor;
    }

    @Override // zendesk.chat.Request
    public void execute() {
        Logger.d(LOG_TAG, "Sending a message(%d)...", Long.valueOf(this.timestamp));
        PathValue createChatMessage = DnUpdateModels.createChatMessage(this.timestamp, this.message);
        this.deliveryStatusMonitor.registerListener(this.timestamp, this);
        this.pathValueSender.enqueue(createChatMessage, this);
    }

    @Override // zendesk.chat.Request
    public void cancel() {
        this.deliveryStatusMonitor.unregisterListener(this.timestamp);
        this.externalCompletion.onCompleted(DeliveryStatus.CANCELLED);
    }

    @Override // com.zendesk.service.ZendeskCallback
    public void onError(ErrorResponse errorResponse) {
        this.deliveryStatusMonitor.unregisterListener(this.timestamp);
        DeliveryStatus fromHttpStatusCode = DeliveryStatus.fromHttpStatusCode(errorResponse.getStatus());
        this.externalCompletion.onCompleted(fromHttpStatusCode);
        this.internalCompletion.onCompleted(fromHttpStatusCode);
    }

    @Override // zendesk.chat.DeliveryStatusMonitor.Listener
    public void onDeliveryStatusChanged(DeliveryStatus deliveryStatus) {
        if (deliveryStatus == DeliveryStatus.PENDING) {
            return;
        }
        this.deliveryStatusMonitor.unregisterListener(this.timestamp);
        this.externalCompletion.onCompleted(deliveryStatus);
        this.internalCompletion.onCompleted(deliveryStatus);
    }
}
