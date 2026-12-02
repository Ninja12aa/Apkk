package zendesk.chat;

import com.zendesk.util.ObjectUtils;
import com.zendesk.util.StringUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import zendesk.chat.DnModels;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class DeliveryStatusMonitor implements Observer<Map<String, DnModels.ChatLog>> {
    private final Map<String, Listener> listenerByTimestampId = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface Listener {
        void onDeliveryStatusChanged(DeliveryStatus deliveryStatus);
    }

    DeliveryStatusMonitor() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DeliveryStatusMonitor install(DataNode dataNode) {
        DeliveryStatusMonitor deliveryStatusMonitor = new DeliveryStatusMonitor();
        dataNode.observe(DnModels.PATH_LIVE_CHAT, DnModels.LiveChat.class, new Observer<DnModels.LiveChat>() { // from class: zendesk.chat.DeliveryStatusMonitor.1
            @Override // zendesk.chat.Observer
            public void update(DnModels.LiveChat liveChat) {
                if (liveChat == null || liveChat.getChannel() == null || liveChat.getChannel().getLog() == null) {
                    return;
                }
                DeliveryStatusMonitor.this.update(liveChat.getChannel().getLog());
            }
        });
        return deliveryStatusMonitor;
    }

    @Override // zendesk.chat.Observer
    public void update(Map<String, DnModels.ChatLog> map) {
        for (Map.Entry<String, DnModels.ChatLog> entry : map.entrySet()) {
            String logId = logId(entry);
            if (this.listenerByTimestampId.containsKey(logId)) {
                this.listenerByTimestampId.remove(logId).onDeliveryStatusChanged(deliveryStatus(entry.getValue()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void registerListener(long j, Listener listener) {
        this.listenerByTimestampId.put(String.valueOf(j), listener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void unregisterListener(long j) {
        this.listenerByTimestampId.remove(String.valueOf(j));
    }

    private static String logId(Map.Entry<String, DnModels.ChatLog> entry) {
        DnModels.ChatLog value = entry.getValue();
        if (value.messageId != null) {
            return String.valueOf(value.messageId);
        }
        return entry.getKey();
    }

    private static DeliveryStatus deliveryStatus(DnModels.ChatLog chatLog) {
        if (StringUtils.hasLength(chatLog.chatId)) {
            return DeliveryStatus.DELIVERED;
        }
        if (ObjectUtils.equals(chatLog.failed, true)) {
            return DeliveryStatus.FAILED_UNKNOWN_REASON;
        }
        if (ObjectUtils.equals(chatLog.unverified, false)) {
            return DeliveryStatus.DELIVERED;
        }
        return DeliveryStatus.PENDING;
    }
}
