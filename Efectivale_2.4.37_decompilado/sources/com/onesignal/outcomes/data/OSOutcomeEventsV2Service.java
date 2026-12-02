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
public final class OSOutcomeEventsV2Service extends OSOutcomeEventsClient {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSOutcomeEventsV2Service(@NotNull OneSignalAPIClient oneSignalAPIClient) {
        super(oneSignalAPIClient);
        h.f(oneSignalAPIClient, "client");
    }

    @Override // com.onesignal.outcomes.data.OSOutcomeEventsClient, com.onesignal.outcomes.data.OutcomeEventsService
    public void sendOutcomeEvent(@NotNull JSONObject jSONObject, @NotNull OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        h.f(jSONObject, "jsonObject");
        h.f(oneSignalApiResponseHandler, "responseHandler");
        getClient().post("outcomes/measure_sources", jSONObject, oneSignalApiResponseHandler);
    }
}
