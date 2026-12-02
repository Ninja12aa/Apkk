package zendesk.chat;

import java.util.List;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.Update;

/* loaded from: classes3.dex */
abstract class FormField {
    static final String SKIP_OPTION_ID = "skip_field";
    private String id;
    private Status status;
    private String value;

    /* loaded from: classes3.dex */
    enum Status {
        REQUIRED,
        OPTIONAL,
        HIDDEN,
        UNKNOWN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Update.State.UpdateInputFieldState getInputFieldState();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract List<MessagingItem> getMessagingItems(String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    public FormField(Status status, String str) {
        this.status = status;
        this.id = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isComplete() {
        return this.value != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setValue(String str) {
        this.value = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getValue() {
        return this.value;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Status getStatus() {
        return this.status;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getId() {
        return this.id;
    }
}
