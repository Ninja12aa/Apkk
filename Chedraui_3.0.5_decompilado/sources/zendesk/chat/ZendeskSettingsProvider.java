package zendesk.chat;

import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class ZendeskSettingsProvider implements SettingsProvider, Observer<ChatSession> {
    private final MainThreadPoster mainThreadPoster;
    private final ObservableData<ChatSettings> observableChatSettings;
    private final AtomicReference<ObservationScope> observationScopeReference = new AtomicReference<>(new ObservationScope());

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public ZendeskSettingsProvider(ChatSessionManager chatSessionManager, MainThreadPoster mainThreadPoster, ObservableData<ChatSettings> observableData) {
        this.mainThreadPoster = mainThreadPoster;
        this.observableChatSettings = observableData;
        chatSessionManager.observe(new ObservationScope(), this);
    }

    @Override // zendesk.chat.SettingsProvider
    public void observeChatSettings(ObservationScope observationScope, Observer<ChatSettings> observer) {
        this.observableChatSettings.observe(observationScope, observer);
    }

    @Override // zendesk.chat.SettingsProvider
    public ChatSettings getChatSettings() {
        return this.observableChatSettings.getData();
    }

    @Override // zendesk.chat.Observer
    public void update(ChatSession chatSession) {
        ObservationScope observationScope = new ObservationScope();
        this.observationScopeReference.getAndSet(observationScope).cancel();
        chatSession.observeChatSettings(observationScope, this.mainThreadPoster.wrapObserver(new Observer<ChatSettings>() { // from class: zendesk.chat.ZendeskSettingsProvider.1
            @Override // zendesk.chat.Observer
            public void update(ChatSettings chatSettings) {
                ZendeskSettingsProvider.this.observableChatSettings.setData(chatSettings);
            }
        }));
    }
}
