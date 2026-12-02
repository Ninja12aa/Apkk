package zendesk.messaging;

/* loaded from: classes3.dex */
public class Typing {
    private final AgentDetails agentDetails;
    private final boolean isTyping;

    public Typing(boolean z) {
        this(z, null);
    }

    public Typing(boolean z, AgentDetails agentDetails) {
        this.isTyping = z;
        this.agentDetails = agentDetails;
    }

    public boolean isTyping() {
        return this.isTyping;
    }

    public AgentDetails getAgentDetails() {
        return this.agentDetails;
    }
}
