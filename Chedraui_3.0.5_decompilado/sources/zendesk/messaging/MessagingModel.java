package zendesk.messaging;

import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.zendesk.util.CollectionUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import zendesk.configurations.Configuration;
import zendesk.messaging.Engine;
import zendesk.messaging.Event;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.ObservableCounter;
import zendesk.messaging.Update;

/* JADX INFO: Access modifiers changed from: package-private */
@MessagingScope
/* loaded from: classes3.dex */
public class MessagingModel implements MessagingApi, EventListener, Engine.UpdateObserver {
    private static final boolean DEFAULT_ATTACHMENTS_ENABLED = false;
    private static final AttachmentSettings DEFAULT_ATTACHMENT_SETTINGS;
    private static final long DEFAULT_ATTACHMENT_SIZE = 0;
    private static final String DEFAULT_COMPOSER_HINT = "";
    private static final Update DEFAULT_INPUT_STATE_UPDATE;
    private static final Update DEFAULT_MENU_ITEMS;
    private final List<Configuration> configurations;
    private final MessagingConversationLog conversationLog;
    private Engine currentEngine;
    private final AgentDetails defaultAgentDetails;
    private final Map<Engine, List<MessagingItem>> engineItems;
    private final List<Engine> engines;
    private final MutableLiveData<AttachmentSettings> liveAttachmentSettings;
    private final MutableLiveData<Boolean> liveComposerEnabled;
    private final MutableLiveData<String> liveComposerHint;
    private final MutableLiveData<ConnectionState> liveConnection;
    private final SingleLiveEvent<DialogContent> liveDialogUpdates;
    private final SingleLiveEvent<Banner> liveInterfaceUpdates;
    private final MutableLiveData<Integer> liveKeyboardInputType;
    private final MutableLiveData<List<MenuItem>> liveMenuItems;
    private final MutableLiveData<List<MessagingItem>> liveMessagingItems;
    private final SingleLiveEvent<Update.Action.Navigation> liveNavigationUpdates;
    private final MutableLiveData<Typing> liveTyping;

    static {
        AttachmentSettings attachmentSettings = new AttachmentSettings(0L, false);
        DEFAULT_ATTACHMENT_SETTINGS = attachmentSettings;
        DEFAULT_INPUT_STATE_UPDATE = new Update.State.UpdateInputFieldState("", true, attachmentSettings, 131073);
        DEFAULT_MENU_ITEMS = new Update.ApplyMenuItems(new MenuItem[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public MessagingModel(Resources resources, List<Engine> list, MessagingConfiguration messagingConfiguration, MessagingConversationLog messagingConversationLog) {
        this.engines = new ArrayList(list.size());
        for (Engine engine : list) {
            if (engine != null) {
                this.engines.add(engine);
            }
        }
        this.conversationLog = messagingConversationLog;
        this.configurations = messagingConfiguration.getConfigurations();
        this.defaultAgentDetails = messagingConfiguration.getBotAgentDetails(resources);
        this.engineItems = new LinkedHashMap();
        this.liveMessagingItems = new MutableLiveData<>();
        this.liveMenuItems = new MutableLiveData<>();
        this.liveTyping = new MutableLiveData<>();
        this.liveConnection = new MutableLiveData<>();
        this.liveComposerHint = new MutableLiveData<>();
        this.liveKeyboardInputType = new MutableLiveData<>();
        this.liveComposerEnabled = new MutableLiveData<>();
        this.liveAttachmentSettings = new MutableLiveData<>();
        this.liveNavigationUpdates = new SingleLiveEvent<>();
        this.liveInterfaceUpdates = new SingleLiveEvent<>();
        this.liveDialogUpdates = new SingleLiveEvent<>();
    }

    @Override // zendesk.messaging.Engine.UpdateObserver
    public void update(Update update) {
        String type = update.getType();
        type.hashCode();
        char c = 65535;
        switch (type.hashCode()) {
            case -1524638175:
                if (type.equals(Update.UPDATE_INPUT_FIELD_STATE)) {
                    c = 0;
                    break;
                }
                break;
            case -358781964:
                if (type.equals(Update.APPLY_MESSAGING_ITEMS)) {
                    c = 1;
                    break;
                }
                break;
            case 35633838:
                if (type.equals(Update.SHOW_BANNER)) {
                    c = 2;
                    break;
                }
                break;
            case 64608020:
                if (type.equals(Update.HIDE_TYPING)) {
                    c = 3;
                    break;
                }
                break;
            case 99891402:
                if (type.equals(Update.SHOW_DIALOG)) {
                    c = 4;
                    break;
                }
                break;
            case 381787729:
                if (type.equals(Update.APPLY_MENU_ITEMS)) {
                    c = 5;
                    break;
                }
                break;
            case 573178105:
                if (type.equals(Update.SHOW_TYPING)) {
                    c = 6;
                    break;
                }
                break;
            case 1766276262:
                if (type.equals(Update.UPDATE_CONNECTION_STATE)) {
                    c = 7;
                    break;
                }
                break;
            case 1862666772:
                if (type.equals("navigation")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                Update.State.UpdateInputFieldState updateInputFieldState = (Update.State.UpdateInputFieldState) update;
                String hint = updateInputFieldState.getHint();
                if (hint != null) {
                    this.liveComposerHint.postValue(hint);
                }
                Boolean isEnabled = updateInputFieldState.isEnabled();
                if (isEnabled != null) {
                    this.liveComposerEnabled.postValue(isEnabled);
                }
                AttachmentSettings attachmentSettings = updateInputFieldState.getAttachmentSettings();
                if (attachmentSettings != null) {
                    this.liveAttachmentSettings.postValue(attachmentSettings);
                }
                Integer inputType = updateInputFieldState.getInputType();
                if (inputType != null) {
                    this.liveKeyboardInputType.postValue(inputType);
                    return;
                } else {
                    this.liveKeyboardInputType.postValue(131073);
                    return;
                }
            case 1:
                this.engineItems.put(this.currentEngine, ((Update.State.ApplyMessagingItems) update).getMessagingItems());
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<Engine, List<MessagingItem>> entry : this.engineItems.entrySet()) {
                    for (MessagingItem messagingItem : entry.getValue()) {
                        if (messagingItem instanceof MessagingItem.TransferResponse) {
                            Date timestamp = messagingItem.getTimestamp();
                            String id = messagingItem.getId();
                            MessagingItem.TransferResponse transferResponse = (MessagingItem.TransferResponse) messagingItem;
                            messagingItem = new MessagingItem.TransferResponse(timestamp, id, transferResponse.getAgentDetails(), transferResponse.getMessage(), transferResponse.getEngineOptions(), this.currentEngine != null && entry.getKey().equals(this.currentEngine));
                        }
                        arrayList.add(messagingItem);
                    }
                }
                this.liveMessagingItems.postValue(arrayList);
                this.conversationLog.setMessagingItems(arrayList);
                return;
            case 2:
                this.liveInterfaceUpdates.postValue(((Update.ShowBanner) update).getBanner());
                return;
            case 3:
                this.liveTyping.postValue(new Typing(false));
                return;
            case 4:
                this.liveDialogUpdates.postValue(((Update.ShowDialog) update).getDialogContent());
                return;
            case 5:
                this.liveMenuItems.postValue(((Update.ApplyMenuItems) update).getMenuItems());
                return;
            case 6:
                this.liveTyping.postValue(new Typing(true, ((Update.State.ShowTyping) update).getAgentDetails()));
                return;
            case 7:
                this.liveConnection.postValue(((Update.State.UpdateConnectionState) update).getConnectionState());
                return;
            case '\b':
                this.liveNavigationUpdates.postValue((Update.Action.Navigation) update);
                return;
            default:
                return;
        }
    }

    @Override // zendesk.messaging.EventListener
    public void onEvent(Event event) {
        this.conversationLog.addEvent(event);
        if (event.getType().equals(Event.TRANSFER_OPTION_CLICKED)) {
            Event.EngineSelection engineSelection = (Event.EngineSelection) event;
            for (Engine engine : this.engines) {
                if (engineSelection.getSelectedEngine().getEngineId().equals(engine.getId())) {
                    startEngine(engine);
                    return;
                }
            }
            return;
        }
        Engine engine2 = this.currentEngine;
        if (engine2 != null) {
            engine2.onEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void start() {
        update(Update.State.UpdateInputFieldState.updateInputFieldEnabled(false));
        startInitialEngine(this.engines);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startEngine(Engine engine) {
        Engine engine2 = this.currentEngine;
        if (engine2 != null && engine2 != engine) {
            stopEngine(engine2);
        }
        this.currentEngine = engine;
        engine.registerObserver(this);
        update(DEFAULT_INPUT_STATE_UPDATE);
        update(DEFAULT_MENU_ITEMS);
        engine.start(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stop() {
        Engine engine = this.currentEngine;
        if (engine != null) {
            engine.stop();
            this.currentEngine.unregisterObserver(this);
        }
    }

    private void stopEngine(Engine engine) {
        engine.stop();
        engine.unregisterObserver(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<List<MessagingItem>> getLiveMessagingItems() {
        return this.liveMessagingItems;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<List<MenuItem>> getLiveMenuItems() {
        return this.liveMenuItems;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Typing> getLiveTyping() {
        return this.liveTyping;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<ConnectionState> getLiveConnection() {
        return this.liveConnection;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableLiveData<String> getLiveComposerHint() {
        return this.liveComposerHint;
    }

    public MutableLiveData<Integer> getLiveKeyboardInputType() {
        return this.liveKeyboardInputType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableLiveData<Boolean> getLiveComposerEnabled() {
        return this.liveComposerEnabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableLiveData<AttachmentSettings> getLiveAttachmentSettings() {
        return this.liveAttachmentSettings;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleLiveEvent<Update.Action.Navigation> getLiveNavigationUpdates() {
        return this.liveNavigationUpdates;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleLiveEvent<DialogContent> getLiveDialogUpdates() {
        return this.liveDialogUpdates;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleLiveEvent<Banner> getLiveInterfaceUpdates() {
        return this.liveInterfaceUpdates;
    }

    @Override // zendesk.messaging.MessagingApi
    public List<Engine.TransferOptionDescription> getTransferOptionDescriptions() {
        ArrayList arrayList = new ArrayList(this.engines.size());
        for (Engine engine : this.engines) {
            if (!engine.equals(this.currentEngine) && engine.getTransferOptionDescription() != null) {
                arrayList.add(engine.getTransferOptionDescription());
            }
        }
        return arrayList;
    }

    @Override // zendesk.messaging.MessagingApi
    public ConversationLog getConversationLog() {
        return this.conversationLog;
    }

    @Override // zendesk.messaging.MessagingApi
    public AgentDetails getBotAgentDetails() {
        return this.defaultAgentDetails;
    }

    @Override // zendesk.messaging.MessagingApi
    public List<Configuration> getConfigurations() {
        return this.configurations;
    }

    private void startInitialEngine(final List<Engine> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        if (list.size() == 1) {
            startEngine(list.get(0));
            return;
        }
        final ArrayList arrayList = new ArrayList();
        final ObservableCounter observableCounter = new ObservableCounter(new ObservableCounter.OnCountCompletedListener() { // from class: zendesk.messaging.MessagingModel.1
            @Override // zendesk.messaging.ObservableCounter.OnCountCompletedListener
            public void onCountCompleted() {
                if (CollectionUtils.isNotEmpty(arrayList)) {
                    MessagingModel.this.startEngine((Engine) arrayList.get(0));
                } else {
                    MessagingModel.this.startEngine((Engine) list.get(0));
                }
            }
        });
        observableCounter.increment(list.size());
        Iterator<Engine> it = list.iterator();
        while (it.hasNext()) {
            it.next().isConversationOngoing(new Engine.ConversationOnGoingCallback() { // from class: zendesk.messaging.MessagingModel.2
                @Override // zendesk.messaging.Engine.ConversationOnGoingCallback
                public void onConversationOngoing(Engine engine, boolean z) {
                    if (z) {
                        arrayList.add(engine);
                    }
                    observableCounter.decrement();
                }
            });
        }
    }
}
