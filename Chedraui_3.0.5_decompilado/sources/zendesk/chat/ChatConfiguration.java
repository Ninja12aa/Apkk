package zendesk.chat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import zendesk.chat.FormField;
import zendesk.configurations.Configuration;
import zendesk.configurations.ConfigurationHelper;

/* loaded from: classes3.dex */
public class ChatConfiguration implements Configuration {
    private final boolean agentAvailabilityEnabled;
    private final Set<ChatMenuAction> chatMenuActions;
    private final FormField.Status departmentFieldStatus;
    private final FormField.Status emailFieldStatus;
    private final FormField.Status nameFieldStatus;
    private final boolean offlineFormEnabled;
    private final FormField.Status phoneFieldStatus;
    private final boolean preChatFormEnabled;
    private final boolean transcriptEnabled;

    /* synthetic */ ChatConfiguration(Builder builder, AnonymousClass1 anonymousClass1) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public static Builder builder(ChatConfiguration chatConfiguration) {
        Builder builder = builder();
        if (chatConfiguration != null) {
            builder.agentAvailabilityEnabled = chatConfiguration.agentAvailabilityEnabled;
            builder.transcriptEnabled = chatConfiguration.transcriptEnabled;
            builder.preChatFormEnabled = chatConfiguration.preChatFormEnabled;
            builder.offlineFormEnabled = chatConfiguration.offlineFormEnabled;
            builder.chatMenuActions = new ArrayList(chatConfiguration.chatMenuActions);
            builder.nameFieldStatus = map(chatConfiguration.nameFieldStatus);
            builder.emailFieldStatus = map(chatConfiguration.emailFieldStatus);
            builder.phoneFieldStatus = map(chatConfiguration.phoneFieldStatus);
            builder.departmentFieldStatus = map(chatConfiguration.departmentFieldStatus);
        }
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatConfiguration from(List<Configuration> list) {
        ChatConfiguration chatConfiguration = (ChatConfiguration) ConfigurationHelper.get().findConfigForType(list, ChatConfiguration.class);
        return chatConfiguration != null ? chatConfiguration : new Builder(null).build();
    }

    private ChatConfiguration(Builder builder) {
        this.agentAvailabilityEnabled = builder.agentAvailabilityEnabled;
        this.preChatFormEnabled = builder.preChatFormEnabled;
        this.transcriptEnabled = builder.transcriptEnabled;
        this.offlineFormEnabled = builder.offlineFormEnabled;
        this.chatMenuActions = new HashSet(builder.chatMenuActions);
        this.nameFieldStatus = mapStatus(builder.nameFieldStatus);
        this.emailFieldStatus = mapStatus(builder.emailFieldStatus);
        this.phoneFieldStatus = mapStatus(builder.phoneFieldStatus);
        this.departmentFieldStatus = mapStatus(builder.departmentFieldStatus);
    }

    @Override // zendesk.configurations.Configuration
    public List<Configuration> getConfigurations() {
        return Collections.singletonList(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAgentAvailabilityEnabled() {
        return this.agentAvailabilityEnabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isPreChatFormEnabled() {
        return this.preChatFormEnabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isOfflineFormEnabled() {
        return this.offlineFormEnabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<ChatMenuAction> getChatMenuActions() {
        return this.chatMenuActions;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FormField.Status getNameFieldStatus() {
        return this.nameFieldStatus;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FormField.Status getEmailFieldStatus() {
        return this.emailFieldStatus;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FormField.Status getPhoneFieldStatus() {
        return this.phoneFieldStatus;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FormField.Status getDepartmentFieldStatus() {
        return this.departmentFieldStatus;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isTranscriptEnabled() {
        return this.transcriptEnabled;
    }

    /* loaded from: classes3.dex */
    public static class Builder {
        private boolean agentAvailabilityEnabled;
        private List<ChatMenuAction> chatMenuActions;
        private PreChatFormFieldStatus departmentFieldStatus;
        private PreChatFormFieldStatus emailFieldStatus;
        private PreChatFormFieldStatus nameFieldStatus;
        private boolean offlineFormEnabled;
        private PreChatFormFieldStatus phoneFieldStatus;
        private boolean preChatFormEnabled;
        private boolean transcriptEnabled;

        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            this.agentAvailabilityEnabled = true;
            this.preChatFormEnabled = true;
            this.offlineFormEnabled = true;
            this.transcriptEnabled = true;
            this.chatMenuActions = Arrays.asList(ChatMenuAction.values());
            this.nameFieldStatus = PreChatFormFieldStatus.OPTIONAL;
            this.emailFieldStatus = PreChatFormFieldStatus.OPTIONAL;
            this.phoneFieldStatus = PreChatFormFieldStatus.OPTIONAL;
            this.departmentFieldStatus = PreChatFormFieldStatus.OPTIONAL;
        }

        public Builder withAgentAvailabilityEnabled(boolean z) {
            this.agentAvailabilityEnabled = z;
            return this;
        }

        public Builder withTranscriptEnabled(boolean z) {
            this.transcriptEnabled = z;
            return this;
        }

        public Builder withOfflineFormEnabled(boolean z) {
            this.offlineFormEnabled = z;
            return this;
        }

        public Builder withPreChatFormEnabled(boolean z) {
            this.preChatFormEnabled = z;
            return this;
        }

        public Builder withChatMenuActions(ChatMenuAction... chatMenuActionArr) {
            this.chatMenuActions = Collections.emptyList();
            if (chatMenuActionArr != null && !Arrays.asList(chatMenuActionArr).contains(null)) {
                this.chatMenuActions = Arrays.asList(chatMenuActionArr);
            }
            return this;
        }

        public Builder withNameFieldStatus(PreChatFormFieldStatus preChatFormFieldStatus) {
            this.nameFieldStatus = preChatFormFieldStatus;
            return this;
        }

        public Builder withEmailFieldStatus(PreChatFormFieldStatus preChatFormFieldStatus) {
            this.emailFieldStatus = preChatFormFieldStatus;
            return this;
        }

        public Builder withPhoneFieldStatus(PreChatFormFieldStatus preChatFormFieldStatus) {
            this.phoneFieldStatus = preChatFormFieldStatus;
            return this;
        }

        public Builder withDepartmentFieldStatus(PreChatFormFieldStatus preChatFormFieldStatus) {
            this.departmentFieldStatus = preChatFormFieldStatus;
            return this;
        }

        public ChatConfiguration build() {
            return new ChatConfiguration(this, null);
        }
    }

    private static FormField.Status mapStatus(PreChatFormFieldStatus preChatFormFieldStatus) {
        int i = AnonymousClass1.$SwitchMap$zendesk$chat$PreChatFormFieldStatus[preChatFormFieldStatus.ordinal()];
        if (i == 1) {
            return FormField.Status.REQUIRED;
        }
        if (i == 2) {
            return FormField.Status.HIDDEN;
        }
        return FormField.Status.OPTIONAL;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.chat.ChatConfiguration$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$FormField$Status;
        static final /* synthetic */ int[] $SwitchMap$zendesk$chat$PreChatFormFieldStatus;

        static {
            int[] iArr = new int[FormField.Status.values().length];
            $SwitchMap$zendesk$chat$FormField$Status = iArr;
            try {
                iArr[FormField.Status.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$chat$FormField$Status[FormField.Status.HIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$chat$FormField$Status[FormField.Status.OPTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[PreChatFormFieldStatus.values().length];
            $SwitchMap$zendesk$chat$PreChatFormFieldStatus = iArr2;
            try {
                iArr2[PreChatFormFieldStatus.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$zendesk$chat$PreChatFormFieldStatus[PreChatFormFieldStatus.HIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$zendesk$chat$PreChatFormFieldStatus[PreChatFormFieldStatus.OPTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static PreChatFormFieldStatus map(FormField.Status status) {
        int i = AnonymousClass1.$SwitchMap$zendesk$chat$FormField$Status[status.ordinal()];
        if (i == 1) {
            return PreChatFormFieldStatus.REQUIRED;
        }
        if (i == 2) {
            return PreChatFormFieldStatus.HIDDEN;
        }
        return PreChatFormFieldStatus.OPTIONAL;
    }
}
