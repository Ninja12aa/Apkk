package com.onesignal;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface OneSignalAPIClient {
    void get(String str, OneSignalApiResponseHandler oneSignalApiResponseHandler, @NonNull String str2);

    void getSync(String str, OneSignalApiResponseHandler oneSignalApiResponseHandler, @NonNull String str2);

    void post(String str, JSONObject jSONObject, OneSignalApiResponseHandler oneSignalApiResponseHandler);

    void postSync(String str, JSONObject jSONObject, OneSignalApiResponseHandler oneSignalApiResponseHandler);

    void put(String str, JSONObject jSONObject, OneSignalApiResponseHandler oneSignalApiResponseHandler);

    void putSync(String str, JSONObject jSONObject, OneSignalApiResponseHandler oneSignalApiResponseHandler);
}
