package com.facebook.appevents.cloudbridge;

import G4.k;
import H1.B;
import H1.F;
import H1.I;
import H1.J;
import H1.K;
import H1.t;
import H1.w;
import N1.A;
import X2.r;
import a5.o;
import android.content.SharedPreferences;
import com.google.firebase.messaging.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AppEventsCAPIManager {
    private static final String SETTINGS_PATH = "/cloudbridge_settings";
    private static boolean isEnabled;
    public static final AppEventsCAPIManager INSTANCE = new AppEventsCAPIManager();
    private static final String TAG = AppEventsCAPIManager.class.getCanonicalName();

    private AppEventsCAPIManager() {
    }

    public static final void enable() {
        K k6 = K.f1863U;
        try {
            F f6 = new F(null, w.b().concat(SETTINGS_PATH), null, J.f1858S, new B(1));
            L3.a aVar = A.f2570c;
            String str = TAG;
            l.d(str, "null cannot be cast to non-null type kotlin.String");
            L3.a.r(k6, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", f6);
            f6.d();
        } catch (JSONException e6) {
            L3.a aVar2 = A.f2570c;
            String str2 = TAG;
            l.d(str2, "null cannot be cast to non-null type kotlin.String");
            L3.a.r(k6, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", r.b(e6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enable$lambda$0(I response) {
        l.f(response, "response");
        INSTANCE.getCAPIGSettingsFromGraphResponse$facebook_core_release(response);
    }

    public static final Map<String, Object> getSavedCloudBridgeCredentials$facebook_core_release() {
        if (S1.a.b(AppEventsCAPIManager.class)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = w.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
            if (sharedPreferences == null) {
                return null;
            }
            SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
            String string = sharedPreferences.getString(settingsAPIFields.getRawValue(), null);
            SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
            String string2 = sharedPreferences.getString(settingsAPIFields2.getRawValue(), null);
            SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
            String string3 = sharedPreferences.getString(settingsAPIFields3.getRawValue(), null);
            if (string != null && !o.h(string) && string2 != null && !o.h(string2) && string3 != null && !o.h(string3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(settingsAPIFields2.getRawValue(), string2);
                linkedHashMap.put(settingsAPIFields.getRawValue(), string);
                linkedHashMap.put(settingsAPIFields3.getRawValue(), string3);
                return linkedHashMap;
            }
            return null;
        } catch (Throwable th) {
            S1.a.a(AppEventsCAPIManager.class, th);
            return null;
        }
    }

    public final void getCAPIGSettingsFromGraphResponse$facebook_core_release(I response) {
        Object obj;
        boolean z2;
        l.f(response, "response");
        K k6 = K.f1863U;
        t tVar = response.f1856c;
        if (tVar != null) {
            L3.a aVar = A.f2570c;
            String str = TAG;
            l.d(str, "null cannot be cast to non-null type kotlin.String");
            L3.a.r(k6, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", tVar.toString(), String.valueOf(tVar.f1984a0));
            Map<String, Object> savedCloudBridgeCredentials$facebook_core_release = getSavedCloudBridgeCredentials$facebook_core_release();
            if (savedCloudBridgeCredentials$facebook_core_release != null) {
                URL url = new URL(String.valueOf(savedCloudBridgeCredentials$facebook_core_release.get(SettingsAPIFields.URL.getRawValue())));
                AppEventsConversionsAPITransformerWebRequests.configure(String.valueOf(savedCloudBridgeCredentials$facebook_core_release.get(SettingsAPIFields.DATASETID.getRawValue())), url.getProtocol() + "://" + url.getHost(), String.valueOf(savedCloudBridgeCredentials$facebook_core_release.get(SettingsAPIFields.ACCESSKEY.getRawValue())));
                isEnabled = true;
                return;
            }
            return;
        }
        L3.a aVar2 = A.f2570c;
        String str2 = TAG;
        l.d(str2, "null cannot be cast to non-null type kotlin.String");
        L3.a.r(k6, str2, " \n\nGraph Response Received: \n================\n%s\n\n ", response);
        JSONObject jSONObject = response.f1855b;
        if (jSONObject != null) {
            try {
                obj = jSONObject.get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            } catch (NullPointerException e6) {
                L3.a aVar3 = A.f2570c;
                String TAG2 = TAG;
                l.e(TAG2, "TAG");
                L3.a.r(k6, TAG2, "CloudBridge Settings API response is not a valid json: \n%s ", r.b(e6));
                return;
            } catch (JSONException e7) {
                L3.a aVar4 = A.f2570c;
                String TAG3 = TAG;
                l.e(TAG3, "TAG");
                L3.a.r(k6, TAG3, "CloudBridge Settings API response is not a valid json: \n%s ", r.b(e7));
                return;
            }
        } else {
            obj = null;
        }
        l.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
        HashMap g2 = N1.K.g(new JSONObject((String) k.n(N1.K.f((JSONArray) obj))));
        String str3 = (String) g2.get(SettingsAPIFields.URL.getRawValue());
        String str4 = (String) g2.get(SettingsAPIFields.DATASETID.getRawValue());
        String str5 = (String) g2.get(SettingsAPIFields.ACCESSKEY.getRawValue());
        if (str3 == null || str4 == null || str5 == null) {
            L3.a.q(k6, str2, "CloudBridge Settings API response doesn't have valid data");
            return;
        }
        try {
            AppEventsConversionsAPITransformerWebRequests.configure(str4, str3, str5);
            setSavedCloudBridgeCredentials$facebook_core_release(g2);
            SettingsAPIFields settingsAPIFields = SettingsAPIFields.ENABLED;
            if (g2.get(settingsAPIFields.getRawValue()) != null) {
                Object obj2 = g2.get(settingsAPIFields.getRawValue());
                l.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                z2 = ((Boolean) obj2).booleanValue();
            } else {
                z2 = false;
            }
            isEnabled = z2;
        } catch (MalformedURLException e8) {
            L3.a aVar5 = A.f2570c;
            String TAG4 = TAG;
            l.e(TAG4, "TAG");
            L3.a.r(k6, TAG4, "CloudBridge Settings API response doesn't have valid url\n %s ", r.b(e8));
        }
    }

    public final boolean isEnabled$facebook_core_release() {
        return isEnabled;
    }

    public final void setEnabled$facebook_core_release(boolean z2) {
        isEnabled = z2;
    }

    public final void setSavedCloudBridgeCredentials$facebook_core_release(Map<String, ? extends Object> map) {
        SharedPreferences sharedPreferences = w.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.apply();
            return;
        }
        SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
        Object obj = map.get(settingsAPIFields.getRawValue());
        SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
        Object obj2 = map.get(settingsAPIFields2.getRawValue());
        SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
        Object obj3 = map.get(settingsAPIFields3.getRawValue());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor edit2 = sharedPreferences.edit();
        edit2.putString(settingsAPIFields.getRawValue(), obj.toString());
        edit2.putString(settingsAPIFields2.getRawValue(), obj2.toString());
        edit2.putString(settingsAPIFields3.getRawValue(), obj3.toString());
        edit2.apply();
        L3.a aVar = A.f2570c;
        L3.a.r(K.f1863U, TAG.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }
}
