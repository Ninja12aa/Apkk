package zendesk.chat;

import java.util.List;
import zendesk.chat.FormField;
import zendesk.messaging.AgentDetails;
import zendesk.messaging.MessagingItem;

/* loaded from: classes3.dex */
class DepartmentField extends OptionSelectField<Department> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public DepartmentField(FormField.Status status, String str, String str2, AgentDetails agentDetails, List<Department> list) {
        super(status, str, str2, agentDetails, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // zendesk.chat.OptionSelectField
    public MessagingItem.Option optionFromObject(Department department) {
        return new MessagingItem.Option(String.valueOf(department.getId()), department.getName());
    }
}
