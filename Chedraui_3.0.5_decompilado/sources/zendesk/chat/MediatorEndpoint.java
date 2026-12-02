package zendesk.chat;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class MediatorEndpoint {
    private static final String MEDIATOR_URL_FORMAT = "%s/ws/%s/c/%d";
    private final String baseUrl;
    private final Clock clock;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediatorEndpoint(String str, Clock clock) {
        this.baseUrl = str;
        this.clock = clock;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String generateUrl(String str) {
        return String.format(MEDIATOR_URL_FORMAT, this.baseUrl, str, Long.valueOf(this.clock.nowMillis()));
    }
}
