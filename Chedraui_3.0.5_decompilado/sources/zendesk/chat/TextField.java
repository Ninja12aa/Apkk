package zendesk.chat;

import com.zendesk.util.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import zendesk.chat.FormField;
import zendesk.messaging.AgentDetails;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.Update;

/* loaded from: classes3.dex */
class TextField extends FormField {
    private AgentDetails agentDetails;
    private String hintText;
    private int inputType;
    private InputValidator inputValidator;
    private String messageText;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface InputValidator {
        String getValidationFailedMessage();

        boolean validate(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextField(FormField.Status status, String str, String str2, String str3, Integer num, AgentDetails agentDetails) {
        this(status, str, str2, str3, num, agentDetails, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextField(FormField.Status status, String str, String str2, String str3, Integer num, AgentDetails agentDetails, InputValidator inputValidator) {
        super(status, str);
        this.messageText = str2;
        this.hintText = str3;
        this.inputType = num == null ? 131073 : num.intValue();
        this.agentDetails = agentDetails;
        this.inputValidator = inputValidator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // zendesk.chat.FormField
    public List<MessagingItem> getMessagingItems(String str) {
        InputValidator inputValidator;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessagingItem.TextResponse(new Date(), UUID.randomUUID().toString(), this.agentDetails, (!StringUtils.hasLength(getValue()) || (inputValidator = this.inputValidator) == null || inputValidator.validate(getValue())) ? this.messageText : this.inputValidator.getValidationFailedMessage()));
        if (getStatus() == FormField.Status.OPTIONAL) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new MessagingItem.Option("skip_field", str));
            arrayList.add(new MessagingItem.OptionsResponse(new Date(), "skip_field", arrayList2));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // zendesk.chat.FormField
    public Update.State.UpdateInputFieldState getInputFieldState() {
        if (isComplete()) {
            return null;
        }
        return new Update.State.UpdateInputFieldState(this.hintText, true, null, Integer.valueOf(this.inputType));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // zendesk.chat.FormField
    public boolean isComplete() {
        return super.isComplete() && hasValidInput();
    }

    private boolean hasValidInput() {
        InputValidator inputValidator = this.inputValidator;
        if (inputValidator == null) {
            return true;
        }
        return inputValidator.validate(getValue());
    }
}
