package zendesk.messaging;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.zendesk.util.CollectionUtils;
import com.zendesk.util.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: Access modifiers changed from: package-private */
@MessagingScope
/* loaded from: classes3.dex */
public class MessagingConversationLog implements ConversationLog {
    private static final Comparator<MessagingEvent> TIMESTAMP_COMPARATOR = new Comparator<MessagingEvent>() { // from class: zendesk.messaging.MessagingConversationLog.1
        @Override // java.util.Comparator
        public int compare(MessagingEvent messagingEvent, MessagingEvent messagingEvent2) {
            return messagingEvent.getTimestamp().compareTo(messagingEvent2.getTimestamp());
        }
    };
    private final MessagingEventSerializer messagingEventSerializer;
    private final List<MessagingItem> messagingItems = new ArrayList();
    private final List<Event> events = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public MessagingConversationLog(MessagingEventSerializer messagingEventSerializer) {
        this.messagingEventSerializer = messagingEventSerializer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setMessagingItems(List<MessagingItem> list) {
        this.messagingItems.clear();
        if (CollectionUtils.isNotEmpty(list)) {
            this.messagingItems.addAll(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addEvent(Event event) {
        this.events.add(event);
    }

    @Override // zendesk.messaging.ConversationLog
    public String getLog() {
        ArrayList arrayList = new ArrayList(this.messagingItems.size() + this.events.size());
        arrayList.addAll(this.messagingItems);
        arrayList.addAll(this.events);
        if (CollectionUtils.isEmpty(arrayList)) {
            return "";
        }
        Collections.sort(arrayList, TIMESTAMP_COMPARATOR);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            String serialize = this.messagingEventSerializer.serialize((MessagingEvent) arrayList.get(i));
            if (StringUtils.hasLength(serialize)) {
                sb.append(serialize);
                if (i < arrayList.size() - 1) {
                    sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                }
            }
        }
        return sb.toString();
    }
}
