package zendesk.messaging.components;

import java.util.UUID;

/* loaded from: classes3.dex */
public interface IdProvider {
    public static final IdProvider UUID_PROVIDER = new IdProvider() { // from class: zendesk.messaging.components.IdProvider.1
        @Override // zendesk.messaging.components.IdProvider
        public String getNewId() {
            return UUID.randomUUID().toString();
        }
    };

    String getNewId();
}
