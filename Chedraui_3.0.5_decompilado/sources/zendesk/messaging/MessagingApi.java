package zendesk.messaging;

import java.util.List;
import zendesk.configurations.Configuration;
import zendesk.messaging.Engine;

/* loaded from: classes3.dex */
public interface MessagingApi {
    AgentDetails getBotAgentDetails();

    List<Configuration> getConfigurations();

    ConversationLog getConversationLog();

    List<Engine.TransferOptionDescription> getTransferOptionDescriptions();
}
