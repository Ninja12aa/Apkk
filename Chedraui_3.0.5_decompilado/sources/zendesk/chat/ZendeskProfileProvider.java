package zendesk.chat;

import com.zendesk.service.ZendeskCallback;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class ZendeskProfileProvider implements ProfileProvider, Observer<ChatSession> {
    private final ChatSessionManager chatSessionManager;
    private final MainThreadPoster mainThreadPoster;
    private final ObservableData<VisitorInfo> observableVisitorInfo;
    private final AtomicReference<ObservationScope> observationScopeReference = new AtomicReference<>(new ObservationScope());

    @Inject
    public ZendeskProfileProvider(ChatSessionManager chatSessionManager, MainThreadPoster mainThreadPoster, ObservableData<VisitorInfo> observableData) {
        this.chatSessionManager = chatSessionManager;
        this.mainThreadPoster = mainThreadPoster;
        this.observableVisitorInfo = observableData;
        chatSessionManager.observe(new ObservationScope(), this);
    }

    @Override // zendesk.chat.ProfileProvider
    public void trackVisitorPath(VisitorPath visitorPath, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().sendVisitorPath(visitorPath, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ProfileProvider
    public void setVisitorInfo(VisitorInfo visitorInfo, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().setVisitorInfo(visitorInfo, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ProfileProvider
    public VisitorInfo getVisitorInfo() {
        return this.observableVisitorInfo.getData();
    }

    @Override // zendesk.chat.ProfileProvider
    public void addVisitorTags(List<String> list, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().addVisitorTags(list, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ProfileProvider
    public void removeVisitorTags(List<String> list, ZendeskCallback<Void> zendeskCallback) {
        this.chatSessionManager.getData().removeVisitorTags(list, this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ProfileProvider
    public void setVisitorNote(String str, ZendeskCallback<Void> zendeskCallback) {
        setVisitorNote(str);
    }

    @Override // zendesk.chat.ProfileProvider
    public void setVisitorNote(String str) {
        this.chatSessionManager.getData().setVisitorNote(str, null);
    }

    @Override // zendesk.chat.ProfileProvider
    public void appendVisitorNote(String str, ZendeskCallback<Void> zendeskCallback) {
        appendVisitorNote(str);
    }

    @Override // zendesk.chat.ProfileProvider
    public void appendVisitorNote(String str) {
        this.chatSessionManager.getData().appendVisitorNote(str, null);
    }

    @Override // zendesk.chat.ProfileProvider
    public void clearVisitorNotes(ZendeskCallback<Void> zendeskCallback) {
        setVisitorNote("", this.mainThreadPoster.wrapCallback(zendeskCallback));
    }

    @Override // zendesk.chat.ProfileProvider
    public void observeVisitorInfo(ObservationScope observationScope, Observer<VisitorInfo> observer) {
        this.observableVisitorInfo.observe(observationScope, observer);
    }

    @Override // zendesk.chat.Observer
    public void update(ChatSession chatSession) {
        ObservationScope observationScope = new ObservationScope();
        this.observationScopeReference.getAndSet(observationScope).cancel();
        chatSession.observeVisitorInfo(observationScope, this.mainThreadPoster.wrapObserver(new Observer<VisitorInfo>() { // from class: zendesk.chat.ZendeskProfileProvider.1
            @Override // zendesk.chat.Observer
            public void update(VisitorInfo visitorInfo) {
                ZendeskProfileProvider.this.observableVisitorInfo.setData(visitorInfo);
            }
        }));
    }
}
