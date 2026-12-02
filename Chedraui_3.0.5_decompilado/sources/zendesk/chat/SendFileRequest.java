package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.util.FileUtils;
import java.io.File;
import java.util.Arrays;
import zendesk.chat.DeliveryStatusMonitor;
import zendesk.chat.DnModels;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class SendFileRequest implements Request, DeliveryStatusMonitor.Listener, CompletionCallback<DeliveryStatus> {
    private static final String LOG_TAG = "SendFileRequest";
    private final DataNode dataNode;
    private final DeliveryStatusMonitor deliveryStatusMonitor;
    private final CompletionCallback<DeliveryStatus> externalCompletion;
    private final File file;
    private final FileUploadListener fileUploadListener;
    private final FileUploader fileUploader;
    private final CompletionCallback<DeliveryStatus> internalCompletion;
    private final long ts;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SendFileRequest(long j, File file, FileUploadListener fileUploadListener, CompletionCallback<DeliveryStatus> completionCallback, CompletionCallback<DeliveryStatus> completionCallback2, FileUploader fileUploader, DataNode dataNode, DeliveryStatusMonitor deliveryStatusMonitor) {
        this.ts = j;
        this.file = file;
        this.fileUploadListener = fileUploadListener;
        this.externalCompletion = completionCallback;
        this.internalCompletion = completionCallback2;
        this.fileUploader = fileUploader;
        this.dataNode = dataNode;
        this.deliveryStatusMonitor = deliveryStatusMonitor;
    }

    @Override // zendesk.chat.Request
    public void execute() {
        Logger.d(LOG_TAG, "Sending an attachment(%d)... ", Long.valueOf(this.ts));
        if (validateFileSending(DnConverterUtils.chatSettings((DnModels.Settings) this.dataNode.getValue(Arrays.asList("livechat", "settings"), DnModels.Settings.class)))) {
            this.fileUploader.send(String.valueOf(this.ts), this.file, this.fileUploadListener, this);
        }
    }

    @Override // zendesk.chat.Request
    public void cancel() {
        this.deliveryStatusMonitor.unregisterListener(this.ts);
        this.externalCompletion.onCompleted(DeliveryStatus.CANCELLED);
    }

    @Override // zendesk.chat.CompletionCallback
    public void onCompleted(DeliveryStatus deliveryStatus) {
        if (deliveryStatus == DeliveryStatus.DELIVERED) {
            this.deliveryStatusMonitor.registerListener(this.ts, this);
        } else {
            this.externalCompletion.onCompleted(deliveryStatus);
            this.internalCompletion.onCompleted(deliveryStatus);
        }
    }

    boolean validateFileSending(ChatSettings chatSettings) {
        if (chatSettings == null) {
            this.externalCompletion.onCompleted(DeliveryStatus.CANCELLED);
            this.internalCompletion.onCompleted(DeliveryStatus.CANCELLED);
            return false;
        }
        if (!chatSettings.isFileSendingEnabled()) {
            this.externalCompletion.onCompleted(DeliveryStatus.FAILED_FILE_SENDING_DISABLED);
            this.internalCompletion.onCompleted(DeliveryStatus.FAILED_FILE_SENDING_DISABLED);
            return false;
        }
        if (!chatSettings.getAllowedFileTypes().contains(FileUtils.getFileExtension(this.file.getName()))) {
            this.externalCompletion.onCompleted(DeliveryStatus.FAILED_UNSUPPORTED_FILE_TYPE);
            this.internalCompletion.onCompleted(DeliveryStatus.FAILED_UNSUPPORTED_FILE_TYPE);
            return false;
        }
        if (this.file.length() <= chatSettings.getMaxFileSize()) {
            return true;
        }
        this.externalCompletion.onCompleted(DeliveryStatus.FAILED_FILE_SIZE_TOO_LARGE);
        this.internalCompletion.onCompleted(DeliveryStatus.FAILED_FILE_SIZE_TOO_LARGE);
        return false;
    }

    @Override // zendesk.chat.DeliveryStatusMonitor.Listener
    public void onDeliveryStatusChanged(DeliveryStatus deliveryStatus) {
        if (deliveryStatus == DeliveryStatus.PENDING) {
            return;
        }
        this.deliveryStatusMonitor.unregisterListener(this.ts);
        this.externalCompletion.onCompleted(deliveryStatus);
        this.internalCompletion.onCompleted(deliveryStatus);
    }
}
