package com.onesignal;

import androidx.annotation.NonNull;
import com.onesignal.OneSignalRestClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class OneSignalRestClientWrapper implements OneSignalAPIClient {
    @Override // com.onesignal.OneSignalAPIClient
    public void get(String str, final OneSignalApiResponseHandler oneSignalApiResponseHandler, @NonNull String str2) {
        OneSignalRestClient.get(str, new OneSignalRestClient.ResponseHandler() { // from class: com.onesignal.OneSignalRestClientWrapper.3
            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onFailure(int i6, String str3, Throwable th) {
                oneSignalApiResponseHandler.onFailure(i6, str3, th);
            }

            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onSuccess(String str3) {
                oneSignalApiResponseHandler.onSuccess(str3);
            }
        }, str2);
    }

    @Override // com.onesignal.OneSignalAPIClient
    public void getSync(String str, final OneSignalApiResponseHandler oneSignalApiResponseHandler, @NonNull String str2) {
        OneSignalRestClient.getSync(str, new OneSignalRestClient.ResponseHandler() { // from class: com.onesignal.OneSignalRestClientWrapper.4
            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onFailure(int i6, String str3, Throwable th) {
                oneSignalApiResponseHandler.onFailure(i6, str3, th);
            }

            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onSuccess(String str3) {
                oneSignalApiResponseHandler.onSuccess(str3);
            }
        }, str2);
    }

    @Override // com.onesignal.OneSignalAPIClient
    public void post(String str, JSONObject jSONObject, final OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        OneSignalRestClient.post(str, jSONObject, new OneSignalRestClient.ResponseHandler() { // from class: com.onesignal.OneSignalRestClientWrapper.2
            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onFailure(int i6, String str2, Throwable th) {
                oneSignalApiResponseHandler.onFailure(i6, str2, th);
            }

            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onSuccess(String str2) {
                oneSignalApiResponseHandler.onSuccess(str2);
            }
        });
    }

    @Override // com.onesignal.OneSignalAPIClient
    public void postSync(String str, JSONObject jSONObject, final OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        OneSignalRestClient.postSync(str, jSONObject, new OneSignalRestClient.ResponseHandler() { // from class: com.onesignal.OneSignalRestClientWrapper.6
            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onFailure(int i6, String str2, Throwable th) {
                oneSignalApiResponseHandler.onFailure(i6, str2, th);
            }

            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onSuccess(String str2) {
                oneSignalApiResponseHandler.onSuccess(str2);
            }
        });
    }

    @Override // com.onesignal.OneSignalAPIClient
    public void put(String str, JSONObject jSONObject, final OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        OneSignalRestClient.put(str, jSONObject, new OneSignalRestClient.ResponseHandler() { // from class: com.onesignal.OneSignalRestClientWrapper.1
            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onFailure(int i6, String str2, Throwable th) {
                oneSignalApiResponseHandler.onFailure(i6, str2, th);
            }

            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onSuccess(String str2) {
                oneSignalApiResponseHandler.onSuccess(str2);
            }
        });
    }

    @Override // com.onesignal.OneSignalAPIClient
    public void putSync(String str, JSONObject jSONObject, final OneSignalApiResponseHandler oneSignalApiResponseHandler) {
        OneSignalRestClient.putSync(str, jSONObject, new OneSignalRestClient.ResponseHandler() { // from class: com.onesignal.OneSignalRestClientWrapper.5
            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onFailure(int i6, String str2, Throwable th) {
                oneSignalApiResponseHandler.onFailure(i6, str2, th);
            }

            @Override // com.onesignal.OneSignalRestClient.ResponseHandler
            public void onSuccess(String str2) {
                oneSignalApiResponseHandler.onSuccess(str2);
            }
        });
    }
}
