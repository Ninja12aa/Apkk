package com.dieam.reactnativepushnotification.modules;

import android.os.Build;
import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class RNPushNotificationJsDelivery {
    private ReactContext mReactContext;

    public RNPushNotificationJsDelivery(ReactContext reactContext) {
        this.mReactContext = reactContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendEvent(String eventName, Object params) {
        if (this.mReactContext.hasActiveCatalystInstance()) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.mReactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, params);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyRemoteFetch(Bundle bundle) {
        String convertJSON = convertJSON(bundle);
        WritableMap createMap = Arguments.createMap();
        createMap.putString("dataJSON", convertJSON);
        sendEvent("remoteFetch", createMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyNotification(Bundle bundle) {
        String convertJSON = convertJSON(bundle);
        WritableMap createMap = Arguments.createMap();
        createMap.putString("dataJSON", convertJSON);
        sendEvent("remoteNotificationReceived", createMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyNotificationAction(Bundle bundle) {
        String convertJSON = convertJSON(bundle);
        WritableMap createMap = Arguments.createMap();
        createMap.putString("dataJSON", convertJSON);
        sendEvent("notificationActionReceived", createMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String convertJSON(Bundle bundle) {
        try {
            return convertJSONObject(bundle).toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    private JSONObject convertJSONObject(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                jSONObject.put(str, convertJSONObject((Bundle) obj));
            } else if (Build.VERSION.SDK_INT >= 19) {
                jSONObject.put(str, JSONObject.wrap(obj));
            } else {
                jSONObject.put(str, obj);
            }
        }
        return jSONObject;
    }
}
