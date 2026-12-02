package zendesk.messaging;

/* loaded from: classes3.dex */
public interface Engine {

    /* loaded from: classes3.dex */
    public interface ConversationOnGoingCallback {
        void onConversationOngoing(Engine engine, boolean z);
    }

    /* loaded from: classes3.dex */
    public interface UpdateObserver {
        void update(Update update);
    }

    String getId();

    TransferOptionDescription getTransferOptionDescription();

    void isConversationOngoing(ConversationOnGoingCallback conversationOnGoingCallback);

    @Deprecated
    boolean isConversationOngoing();

    void notifyObservers(Update update);

    void onEvent(Event event);

    boolean registerObserver(UpdateObserver updateObserver);

    void start(MessagingApi messagingApi);

    void stop();

    boolean unregisterObserver(UpdateObserver updateObserver);

    /* loaded from: classes3.dex */
    public static class TransferOptionDescription {
        private final String displayName;
        private final String engineId;

        public TransferOptionDescription(String str, String str2) {
            this.engineId = str;
            this.displayName = str2;
        }

        public String getEngineId() {
            return this.engineId;
        }

        public String getDisplayName() {
            return this.displayName;
        }
    }
}
