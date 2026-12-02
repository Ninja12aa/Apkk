package com.onesignal.outcomes.data;

import com.onesignal.OneSignalAPIClient;
import com.onesignal.OneSignalApiResponseHandler;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public abstract class OSOutcomeEventsClient implements OutcomeEventsService {

    @NotNull
    private final OneSignalAPIClient client;

    public OSOutcomeEventsClient(@NotNull OneSignalAPIClient oneSignalAPIClient) {
        h.f(oneSignalAPIClient, "client");
        this.client = oneSignalAPIClient;
    }

    @NotNull
    public final OneSignalAPIClient getClient() {
        return this.client;
    }

    @Override // com.onesignal.outcomes.data.OutcomeEventsService
    public abstract void sendOutcomeEvent(@NotNull JSONObject jSONObject, @NotNull OneSignalApiResponseHandler oneSignalApiResponseHandler);
}
