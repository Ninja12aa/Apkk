package com.onesignal;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface OneSignalAPIClient {
    void get(String str, OneSignalApiResponseHandler oneSignalApiResponseHandler, @NonNull String str2);

    void getSync(String str, OneSignalApiResponseHandler oneSignalApiResponseHandler, @NonNull String str2);

    void post(String str, JSONObject jSONObject, OneSignalApiResponseHandler oneSignalApiResponseHandler);

    void postSync(String str, JSONObject jSONObject, OneSignalApiResponseHandler oneSignalApiResponseHandler);

    void put(String str, JSONObject jSONObject, OneSignalApiResponseHandler oneSignalApiResponseHandler);

    void putSync(String str, JSONObject jSONObject, OneSignalApiResponseHandler oneSignalApiResponseHandler);
}
