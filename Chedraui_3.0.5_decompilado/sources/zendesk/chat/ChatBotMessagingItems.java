package zendesk.chat;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Provider;
import zendesk.messaging.MessagingItem;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ChatBotMessagingItems implements Provider<List<MessagingItem>> {
    private final AtomicReference<List<MessagingItem>> botMessagingItemsRef = new AtomicReference<>(Collections.emptyList());

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public ChatBotMessagingItems() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBotMessagingItems(List<MessagingItem> list) {
        this.botMessagingItemsRef.set(list);
    }

    @Override // javax.inject.Provider
    public List<MessagingItem> get() {
        return this.botMessagingItemsRef.get();
    }
}
