package zendesk.chat;

import android.util.Patterns;
import com.zendesk.util.StringUtils;
import javax.inject.Inject;
import zendesk.chat.TextField;

/* loaded from: classes3.dex */
class EmailInputValidator implements TextField.InputValidator {
    private final ChatStringProvider chatStringProvider;

    @Inject
    public EmailInputValidator(ChatStringProvider chatStringProvider) {
        this.chatStringProvider = chatStringProvider;
    }

    @Override // zendesk.chat.TextField.InputValidator
    public boolean validate(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        return Patterns.EMAIL_ADDRESS.matcher(str).matches();
    }

    @Override // zendesk.chat.TextField.InputValidator
    public String getValidationFailedMessage() {
        return this.chatStringProvider.invalidEmailMessage();
    }
}
