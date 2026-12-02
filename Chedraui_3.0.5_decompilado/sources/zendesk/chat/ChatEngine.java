package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.ZendeskCallback;
import com.zendesk.util.StringUtils;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import zendesk.messaging.AgentDetails;
import zendesk.messaging.AttachmentSettings;
import zendesk.messaging.Banner;
import zendesk.messaging.DialogContent;
import zendesk.messaging.Engine;
import zendesk.messaging.Event;
import zendesk.messaging.MenuItem;
import zendesk.messaging.MessagingApi;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.ObservableEngine;
import zendesk.messaging.Update;
import zendesk.messaging.components.ActionListener;
import zendesk.messaging.components.CompositeActionListener;
import zendesk.messaging.components.bot.BotMessageDispatcher;

/* loaded from: classes3.dex */
public class ChatEngine extends ObservableEngine implements Engine.UpdateObserver {
    private static final String ENGINE_ID = "zendesk_chat";
    private static final String LOG_TAG = "ChatEngine";
    private final AtomicBoolean askForTranscriptEmail = new AtomicBoolean(false);
    private final ChatBotMessagingItems chatBotMessagingItems;
    private final ChatConversationOngoingChecker chatConversationOngoingChecker;
    private final ChatFormDriver chatFormDriver;
    private final ChatProvider chatProvider;
    private final ChatStringProvider chatStringProvider;
    private final ConnectionProvider connectionProvider;
    private final EngineStartedCompletion engineStartedCompletion;
    private final ObservableData<Status> engineStatusObservable;
    private final InputProcessor inputProcessor;
    private final ProfileProvider profileProvider;
    private final CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>> stateActionListener;
    private final Engine.TransferOptionDescription transferOptionDescription;
    private final CompositeActionListener<Update> updateActionListener;
    static final MenuItem MENU_ITEM_END_CHAT = new MenuItem(R.string.zch_end_chat, R.string.zch_end_chat);
    static final MenuItem MENU_ITEM_CHAT_TRANSCRIPT = new MenuItem(R.string.zch_request_transcript, R.string.zch_request_transcript);

    /* loaded from: classes3.dex */
    interface EngineStartedCompletion {
        void onEngineStarted(ChatContext chatContext);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum Status {
        ENGINE_STARTED,
        ENGINE_STOPPED
    }

    @Override // zendesk.messaging.Engine
    public String getId() {
        return ENGINE_ID;
    }

    public static ChatEngine engine() {
        ChatProvidersComponent component = Chat.INSTANCE.component();
        if (component == null) {
            Logger.e(LOG_TAG, "Chat SDK needs to be initialized first. Call Chat.INSTANCE.init(...)", new Object[0]);
            return null;
        }
        return DaggerChatSdkComponent.builder().chatProvidersComponent(component).build().chat();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public ChatEngine(ConnectionProvider connectionProvider, ChatProvider chatProvider, ProfileProvider profileProvider, ChatStringProvider chatStringProvider, CompositeActionListener<BotMessageDispatcher.ConversationState<MessagingItem>> compositeActionListener, CompositeActionListener<Update> compositeActionListener2, EngineStartedCompletion engineStartedCompletion, ChatConversationOngoingChecker chatConversationOngoingChecker, ObservableData<Status> observableData, ChatFormDriver chatFormDriver, ChatBotMessagingItems chatBotMessagingItems, ObservableData<ChatSettings> observableData2) {
        this.connectionProvider = connectionProvider;
        this.chatProvider = chatProvider;
        this.profileProvider = profileProvider;
        this.chatConversationOngoingChecker = chatConversationOngoingChecker;
        this.inputProcessor = new InputProcessor(this, chatProvider, observableData2, chatStringProvider);
        this.chatStringProvider = chatStringProvider;
        this.transferOptionDescription = new Engine.TransferOptionDescription(ENGINE_ID, chatStringProvider.transferString());
        this.stateActionListener = compositeActionListener;
        this.updateActionListener = compositeActionListener2;
        this.engineStartedCompletion = engineStartedCompletion;
        this.engineStatusObservable = observableData;
        this.chatFormDriver = chatFormDriver;
        this.chatBotMessagingItems = chatBotMessagingItems;
    }

    @Override // zendesk.messaging.Engine
    public void start(MessagingApi messagingApi) {
        if (this.engineStatusObservable.getData() == Status.ENGINE_STARTED) {
            return;
        }
        ChatContext chatContext = new ChatContext(messagingApi, this);
        setupActionListeners(messagingApi.getBotAgentDetails());
        this.engineStatusObservable.setData(Status.ENGINE_STARTED);
        this.engineStartedCompletion.onEngineStarted(chatContext);
        this.askForTranscriptEmail.set(chatContext.chatConfiguration.isTranscriptEnabled());
    }

    private void setupActionListeners(final AgentDetails agentDetails) {
        this.stateActionListener.addListener(new ActionListener<BotMessageDispatcher.ConversationState<MessagingItem>>() { // from class: zendesk.chat.ChatEngine.1
            @Override // zendesk.messaging.components.ActionListener
            public void onAction(BotMessageDispatcher.ConversationState<MessagingItem> conversationState) {
                if (conversationState.shouldShowTypingIndicator()) {
                    ChatEngine.this.notifyObservers(new Update.State.ShowTyping(agentDetails));
                } else {
                    ChatEngine.this.notifyObservers(new Update.State.HideTyping());
                }
                ChatEngine.this.notifyObservers(new Update.State.ApplyMessagingItems(conversationState.getMessages()));
                ChatEngine.this.chatBotMessagingItems.setBotMessagingItems(conversationState.getMessages());
            }
        });
        this.updateActionListener.addListener(new ActionListener<Update>() { // from class: zendesk.chat.ChatEngine.2
            @Override // zendesk.messaging.components.ActionListener
            public void onAction(Update update) {
                ChatEngine.this.notifyObservers(update);
            }
        });
    }

    @Override // zendesk.messaging.Engine
    public void stop() {
        this.engineStatusObservable.setData(Status.ENGINE_STOPPED);
        this.updateActionListener.clearListeners();
        this.stateActionListener.clearListeners();
    }

    @Override // zendesk.messaging.Engine
    public Engine.TransferOptionDescription getTransferOptionDescription() {
        return this.transferOptionDescription;
    }

    @Override // zendesk.messaging.ObservableEngine, zendesk.messaging.Engine
    public void isConversationOngoing(Engine.ConversationOnGoingCallback conversationOnGoingCallback) {
        this.chatConversationOngoingChecker.isConversationOngoing(conversationOnGoingCallback, this);
    }

    @Override // zendesk.messaging.Engine.UpdateObserver
    public void update(Update update) {
        notifyObservers(update);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01e2, code lost:
    
        if (r0.equals("action_bad") == false) goto L89;
     */
    @Override // zendesk.messaging.Engine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onEvent(Event event) {
        char c;
        VisitorInfo visitorInfo;
        String type = event.getType();
        type.hashCode();
        char c2 = 2;
        switch (type.hashCode()) {
            case -1961383397:
                if (type.equals(Event.RESPONSE_OPTION_CLICKED)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1852230181:
                if (type.equals(Event.MENU_ITEM_CLICKED)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1590069370:
                if (type.equals(Event.ACTION_OPTION_CLICKED)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1376675330:
                if (type.equals(Event.FILE_SELECTED)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -356634478:
                if (type.equals(Event.DIALOG_ITEM_CLICKED)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -53221886:
                if (type.equals(Event.RECONNECT_BUTTON_CLICKED)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 348381153:
                if (type.equals(Event.MESSAGE_DELETED)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 494225091:
                if (type.equals(Event.MESSAGE_SUBMITTED)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 966443907:
                if (type.equals(Event.MESSAGE_RESENT)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1048921529:
                if (type.equals(Event.TYPING_STARTED)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1061787397:
                if (type.equals(Event.TYPING_STOPPED)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1156605579:
                if (type.equals(Event.RETRY_SEND_ATTACHMENT_CLICKED)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                Event.ResponseOptionClicked responseOptionClicked = (Event.ResponseOptionClicked) event;
                if (this.chatFormDriver.isAwaitingInput()) {
                    this.chatFormDriver.updateWithOptionSelection(responseOptionClicked.getClickedOption());
                    return;
                }
                return;
            case 1:
                Event.MenuItemClicked menuItemClicked = (Event.MenuItemClicked) event;
                if (menuItemClicked.getMenuItemId() == MENU_ITEM_END_CHAT.getItemId()) {
                    if (this.askForTranscriptEmail.get()) {
                        notifyObservers(new Update.ShowDialog(new DialogContent.Builder(DialogContent.Config.TRANSCRIPT_PROMPT).withTitle(this.chatStringProvider.requestTranscript()).withMessage(this.chatStringProvider.requestTranscriptText()).build()));
                        return;
                    } else {
                        this.chatProvider.endChat(null);
                        return;
                    }
                }
                if (menuItemClicked.getMenuItemId() != MENU_ITEM_CHAT_TRANSCRIPT.getItemId() || (visitorInfo = this.profileProvider.getVisitorInfo()) == null) {
                    return;
                }
                final String email = visitorInfo.getEmail();
                if (StringUtils.hasLength(email)) {
                    this.chatProvider.sendEmailTranscript(email, new ZendeskCallback<Void>() { // from class: zendesk.chat.ChatEngine.3
                        @Override // com.zendesk.service.ZendeskCallback
                        public void onSuccess(Void r3) {
                            Banner build = new Banner.Builder(ChatEngine.this.chatStringProvider.transcriptConfirmation(email)).build();
                            ChatEngine.this.askForTranscriptEmail.set(false);
                            ChatEngine.this.notifyObservers(new Update.ShowBanner(build));
                        }

                        @Override // com.zendesk.service.ZendeskCallback
                        public void onError(ErrorResponse errorResponse) {
                            Logger.d(ChatEngine.LOG_TAG, "Failed to update transcript email. Reason: %s", errorResponse);
                        }
                    });
                    return;
                } else {
                    notifyObservers(new Update.ShowDialog(new DialogContent.Builder(DialogContent.Config.TRANSCRIPT_EMAIL).withTitle(this.chatStringProvider.requestTranscript()).withMessage(this.chatStringProvider.requestTranscriptEmailText()).build()));
                    return;
                }
            case 2:
                Event.ActionOptionClicked actionOptionClicked = (Event.ActionOptionClicked) event;
                String actionId = actionOptionClicked.getAction().getActionId();
                actionId.hashCode();
                switch (actionId.hashCode()) {
                    case -794623281:
                        if (actionId.equals("chat_comment_prompt_id")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1583361318:
                        if (actionId.equals("action_good")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1852186236:
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        this.inputProcessor.setExpectComment(true);
                        return;
                    case 1:
                        this.chatProvider.sendChatRating(ChatRating.GOOD, null);
                        return;
                    case 2:
                        this.chatProvider.sendChatRating(ChatRating.BAD, null);
                        return;
                    default:
                        this.chatProvider.sendMessage(actionOptionClicked.getAction().getDisplayName());
                        return;
                }
            case 3:
                Iterator<File> it = ((Event.FileSelected) event).getAttachments().iterator();
                while (it.hasNext()) {
                    this.chatProvider.sendFile(it.next(), null);
                }
                return;
            case 4:
                VisitorInfo visitorInfo2 = this.profileProvider.getVisitorInfo();
                final Event.DialogItemClicked dialogItemClicked = (Event.DialogItemClicked) event;
                if (dialogItemClicked.getConfig() == DialogContent.Config.TRANSCRIPT_PROMPT) {
                    if (!dialogItemClicked.isPositive()) {
                        this.chatProvider.endChat(null);
                        return;
                    } else if (visitorInfo2 != null && StringUtils.hasLength(visitorInfo2.getEmail())) {
                        this.chatProvider.sendEmailTranscript(visitorInfo2.getEmail(), null);
                        this.chatProvider.endChat(null);
                        this.askForTranscriptEmail.set(false);
                    } else {
                        notifyObservers(new Update.ShowDialog(new DialogContent.Builder(DialogContent.Config.TRANSCRIPT_EMAIL).withTitle(this.chatStringProvider.requestTranscript()).withMessage(this.chatStringProvider.requestTranscriptEmailText()).withPreviousConfig(DialogContent.Config.TRANSCRIPT_PROMPT).build()));
                    }
                }
                if (dialogItemClicked.getConfig() == DialogContent.Config.TRANSCRIPT_EMAIL && dialogItemClicked.isPositive()) {
                    this.chatProvider.sendEmailTranscript(dialogItemClicked.getPayload(), new ZendeskCallback<Void>() { // from class: zendesk.chat.ChatEngine.4
                        @Override // com.zendesk.service.ZendeskCallback
                        public void onSuccess(Void r3) {
                            ChatEngine.this.notifyObservers(new Update.ShowBanner(new Banner.Builder(ChatEngine.this.chatStringProvider.transcriptConfirmation(dialogItemClicked.getPayload())).build()));
                        }

                        @Override // com.zendesk.service.ZendeskCallback
                        public void onError(ErrorResponse errorResponse) {
                            Logger.d(ChatEngine.LOG_TAG, "Failed to update transcript email. Reason: %s", errorResponse);
                        }
                    });
                    this.askForTranscriptEmail.set(false);
                    if (dialogItemClicked.getPreviousConfig() == DialogContent.Config.TRANSCRIPT_PROMPT) {
                        this.chatProvider.endChat(null);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                this.connectionProvider.connect();
                return;
            case 6:
                this.chatProvider.deleteFailedMessage(((Event.MessageDeleted) event).getMessage().getId());
                return;
            case 7:
                Event.MessageSubmitted messageSubmitted = (Event.MessageSubmitted) event;
                if (this.chatFormDriver.isAwaitingInput()) {
                    this.chatFormDriver.updateWithTextInput(messageSubmitted.getTextInput());
                    return;
                } else {
                    this.inputProcessor.update(messageSubmitted.getTextInput());
                    return;
                }
            case '\b':
                this.chatProvider.resendFailedMessage(((Event.MessageResent) event).getQuery().getId());
                return;
            case '\t':
                this.chatProvider.setTyping(true);
                return;
            case '\n':
                this.chatProvider.setTyping(false);
                return;
            case 11:
                this.chatProvider.resendFailedFile(((Event.RetrySendAttachmentClick) event).getFailedFileQuery().getId(), null);
                return;
            default:
                return;
        }
    }

    /* loaded from: classes3.dex */
    static class InputProcessor implements Observer<String> {
        private final ChatEngine chatEngine;
        private final ChatProvider chatProvider;
        private final ChatStringProvider chatStringProvider;
        private final AtomicBoolean expectComment = new AtomicBoolean(false);
        private final ObservableData<ChatSettings> observableSettings;

        InputProcessor(ChatEngine chatEngine, ChatProvider chatProvider, ObservableData<ChatSettings> observableData, ChatStringProvider chatStringProvider) {
            this.chatEngine = chatEngine;
            this.chatProvider = chatProvider;
            this.observableSettings = observableData;
            this.chatStringProvider = chatStringProvider;
        }

        void setExpectComment(boolean z) {
            AttachmentSettings attachmentSettings;
            this.expectComment.set(z);
            String expectCommentComposerHint = z ? this.chatStringProvider.expectCommentComposerHint() : "";
            ChatSettings data = this.observableSettings.getData();
            boolean z2 = false;
            if (data != null) {
                long maxFileSize = data.getMaxFileSize();
                if (!z && data.isFileSendingEnabled()) {
                    z2 = true;
                }
                attachmentSettings = new AttachmentSettings(maxFileSize, z2);
            } else {
                attachmentSettings = new AttachmentSettings(0L, false);
            }
            this.chatEngine.notifyObservers(new Update.State.UpdateInputFieldState(expectCommentComposerHint, null, attachmentSettings, null));
        }

        @Override // zendesk.chat.Observer
        public void update(String str) {
            if (this.expectComment.get()) {
                this.chatProvider.sendChatComment(str, null);
                setExpectComment(false);
            } else {
                this.chatProvider.sendMessage(str);
            }
        }
    }
}
