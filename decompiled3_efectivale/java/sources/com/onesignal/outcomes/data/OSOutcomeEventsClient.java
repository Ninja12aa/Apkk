package com.onesignal.outcomes.data;

import com.onesignal.OneSignalAPIClient;
import com.onesignal.OneSignalApiResponseHandler;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
