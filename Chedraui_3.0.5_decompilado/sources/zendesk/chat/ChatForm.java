package zendesk.chat;

import com.zendesk.util.CollectionUtils;
import java.util.ArrayList;
import java.util.List;
import zendesk.chat.FormField;
import zendesk.chat.VisitorInfo;
import zendesk.messaging.AgentDetails;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ChatForm extends Form {
    private static final String DEPT_FIELD_ID = "dept_field";
    private static final String EMAIL_FIELD_ID = "email_field";
    private static final String MESSAGE_FIELD_ID = "message_field";
    static final String NAME_FIELD_ID = "name_field";
    private static final String PHONE_FIELD_ID = "phone_field";
    private final String completionAcknowledgementMessage;
    private final String messageAcknowledgementMessage;

    private ChatForm(List<FormField> list, String str, String str2, String str3) {
        super(list, str);
        this.messageAcknowledgementMessage = str2;
        this.completionAcknowledgementMessage = str3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x002b. Please report as an issue. */
    public VisitorInfo extractVisitorInfo() {
        VisitorInfo.Builder builder = VisitorInfo.builder();
        for (FormField formField : getFields()) {
            if (formField.getId() != null) {
                String id = formField.getId();
                id.hashCode();
                char c = 65535;
                switch (id.hashCode()) {
                    case -2083181929:
                        if (id.equals(EMAIL_FIELD_ID)) {
                            c = 0;
                            break;
                        }
                        break;
                    case -720242967:
                        if (id.equals(PHONE_FIELD_ID)) {
                            c = 1;
                            break;
                        }
                        break;
                    case -417519034:
                        if (id.equals(NAME_FIELD_ID)) {
                            c = 2;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        builder.withEmail(formField.getValue());
                        break;
                    case 1:
                        builder.withPhoneNumber(formField.getValue());
                        break;
                    case 2:
                        builder.withName(formField.getValue());
                        break;
                }
            }
        }
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getMessageAcknowledgementMessage() {
        return this.messageAcknowledgementMessage;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getCompletionAcknowledgementMessage() {
        return this.completionAcknowledgementMessage;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String extractDepartmentName() {
        return getValueOfField(DEPT_FIELD_ID);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String extractMessage() {
        return getValueOfField(MESSAGE_FIELD_ID);
    }

    private String getValueOfField(String str) {
        for (FormField formField : getFields()) {
            if (str.equals(formField.getId())) {
                return formField.getValue();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatForm createPreChatForm(ChatConfiguration chatConfiguration, ChatStringProvider chatStringProvider, AgentDetails agentDetails, EmailInputValidator emailInputValidator, List<Department> list, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList(5);
        if (z) {
            arrayList.add(createMessageFormField(chatStringProvider.preChatFormWelcomeMessage(), agentDetails));
        }
        if (z2) {
            arrayList.add(createNameFormField(chatConfiguration.getNameFieldStatus(), chatStringProvider, agentDetails));
            arrayList.add(createEmailFormField(chatConfiguration.getEmailFieldStatus(), chatStringProvider, agentDetails, emailInputValidator));
            arrayList.add(createPhoneFormField(chatConfiguration.getPhoneFieldStatus(), chatStringProvider, agentDetails));
        }
        List<Department> filterOnline = filterOnline(list);
        if (CollectionUtils.isNotEmpty(filterOnline)) {
            arrayList.add(createDepartmentField(chatConfiguration.getDepartmentFieldStatus(), chatStringProvider, agentDetails, filterOnline));
        }
        return new ChatForm(arrayList, chatStringProvider.skip(), chatStringProvider.preChatFormIntroduction(), chatStringProvider.handoverWelcomeMessage());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChatForm createOfflineForm(ChatStringProvider chatStringProvider, AgentDetails agentDetails, EmailInputValidator emailInputValidator, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(createMessageFormField(chatStringProvider.offlineFormMessagePrompt(), agentDetails));
        }
        if (z2) {
            arrayList.add(createNameFormField(FormField.Status.OPTIONAL, chatStringProvider, agentDetails));
            arrayList.add(createEmailFormField(FormField.Status.REQUIRED, chatStringProvider, agentDetails, emailInputValidator));
        }
        return new ChatForm(arrayList, chatStringProvider.skip(), chatStringProvider.offLineFormIntroduction(), chatStringProvider.offlineFormCompletionAcknowledgement());
    }

    private static DepartmentField createDepartmentField(FormField.Status status, ChatStringProvider chatStringProvider, AgentDetails agentDetails, List<Department> list) {
        return new DepartmentField(status, DEPT_FIELD_ID, chatStringProvider.departmentFieldPrompt(), agentDetails, list);
    }

    private static TextField createPhoneFormField(FormField.Status status, ChatStringProvider chatStringProvider, AgentDetails agentDetails) {
        return new TextField(status, PHONE_FIELD_ID, chatStringProvider.phoneFieldPrompt(), chatStringProvider.phoneFieldHint(), 3, agentDetails);
    }

    private static TextField createEmailFormField(FormField.Status status, ChatStringProvider chatStringProvider, AgentDetails agentDetails, EmailInputValidator emailInputValidator) {
        return new TextField(status, EMAIL_FIELD_ID, chatStringProvider.emailFieldPrompt(), chatStringProvider.emailFieldHint(), 32, agentDetails, emailInputValidator);
    }

    private static TextField createNameFormField(FormField.Status status, ChatStringProvider chatStringProvider, AgentDetails agentDetails) {
        return new TextField(status, NAME_FIELD_ID, chatStringProvider.nameFieldPrompt(), chatStringProvider.nameFieldHint(), 96, agentDetails);
    }

    private static TextField createMessageFormField(String str, AgentDetails agentDetails) {
        return new TextField(FormField.Status.REQUIRED, MESSAGE_FIELD_ID, str, "", 131073, agentDetails);
    }

    private static List<Department> filterOnline(List<Department> list) {
        ArrayList arrayList = new ArrayList();
        for (Department department : list) {
            if (department.getStatus() == DepartmentStatus.ONLINE) {
                arrayList.add(department);
            }
        }
        return arrayList;
    }
}
