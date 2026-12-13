package com.getcapacitor.community.firebaseanalytics;

import android.os.Bundle;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.internal.NativeProtocol;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.EnumMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@CapacitorPlugin(name = "FirebaseAnalytics", permissions = {@Permission(alias = "network", strings = {"android.permission.ACCESS_NETWORK_STATE"}), @Permission(alias = "internet", strings = {"android.permission.INTERNET"}), @Permission(alias = "wakelock", strings = {"android.permission.WAKE_LOCK"})})
/* loaded from: classes3.dex */
public class FirebaseAnalytics extends Plugin {
    private final String MISSING_REF_MSSG = "Firebase analytics is not initialized";
    private com.google.firebase.analytics.FirebaseAnalytics mFirebaseAnalytics;

    @Override // com.getcapacitor.Plugin
    public void load() {
        super.load();
        this.mFirebaseAnalytics = com.google.firebase.analytics.FirebaseAnalytics.getInstance(this.bridge.getActivity());
    }

    @PluginMethod
    public void setUserId(PluginCall pluginCall) {
        try {
            if (this.mFirebaseAnalytics == null) {
                pluginCall.reject("Firebase analytics is not initialized");
            } else {
                if (!pluginCall.hasOption("userId")) {
                    pluginCall.reject("userId property is missing");
                    return;
                }
                this.mFirebaseAnalytics.setUserId(pluginCall.getString("userId"));
                pluginCall.resolve();
            }
        } catch (Exception e) {
            pluginCall.reject(e.getLocalizedMessage());
        }
    }

    @PluginMethod
    public void setUserProperty(PluginCall pluginCall) {
        try {
            if (this.mFirebaseAnalytics == null) {
                pluginCall.reject("Firebase analytics is not initialized");
                return;
            }
            if (!pluginCall.hasOption("name")) {
                pluginCall.reject("name property is missing");
                return;
            }
            if (!pluginCall.hasOption("value")) {
                pluginCall.reject("value property is missing");
                return;
            }
            this.mFirebaseAnalytics.setUserProperty(pluginCall.getString("name"), pluginCall.getString("value"));
            pluginCall.resolve();
        } catch (Exception e) {
            pluginCall.reject(e.getLocalizedMessage());
        }
    }

    @PluginMethod
    public void getAppInstanceId(final PluginCall pluginCall) {
        com.google.firebase.analytics.FirebaseAnalytics firebaseAnalytics = this.mFirebaseAnalytics;
        if (firebaseAnalytics == null) {
            pluginCall.reject("Firebase analytics is not initialized");
        } else {
            firebaseAnalytics.getAppInstanceId().addOnCompleteListener(new OnCompleteListener<String>() { // from class: com.getcapacitor.community.firebaseanalytics.FirebaseAnalytics.1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public void onComplete(Task<String> task) {
                    if (task.isSuccessful()) {
                        String result = task.getResult();
                        if (result != null && result.isEmpty()) {
                            pluginCall.reject("failed to obtain app instance id");
                            return;
                        }
                        JSObject jSObject = new JSObject();
                        jSObject.put("instanceId", result);
                        pluginCall.resolve(jSObject);
                        return;
                    }
                    pluginCall.reject(task.getException().getLocalizedMessage());
                }
            });
        }
    }

    @PluginMethod
    public void setScreenName(final PluginCall pluginCall) {
        try {
            if (this.mFirebaseAnalytics == null) {
                pluginCall.reject("Firebase analytics is not initialized");
            } else {
                if (!pluginCall.hasOption("screenName")) {
                    pluginCall.reject("screenName property is missing");
                    return;
                }
                final String string = pluginCall.getString("screenName");
                final String string2 = pluginCall.getString("nameOverride", null);
                this.bridge.getActivity().runOnUiThread(new Runnable() { // from class: com.getcapacitor.community.firebaseanalytics.FirebaseAnalytics.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Bundle bundle = new Bundle();
                        bundle.putString(FirebaseAnalytics.Param.SCREEN_NAME, string);
                        bundle.putString(FirebaseAnalytics.Param.SCREEN_CLASS, string2);
                        FirebaseAnalytics.this.mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
                        pluginCall.resolve();
                    }
                });
            }
        } catch (Exception e) {
            pluginCall.reject(e.getLocalizedMessage());
        }
    }

    @PluginMethod
    public void reset(PluginCall pluginCall) {
        try {
            com.google.firebase.analytics.FirebaseAnalytics firebaseAnalytics = this.mFirebaseAnalytics;
            if (firebaseAnalytics == null) {
                pluginCall.reject("Firebase analytics is not initialized");
            } else {
                firebaseAnalytics.resetAnalyticsData();
                pluginCall.resolve();
            }
        } catch (Exception e) {
            pluginCall.reject(e.getLocalizedMessage());
        }
    }

    @PluginMethod
    public void logEvent(PluginCall pluginCall) {
        try {
            if (this.mFirebaseAnalytics == null) {
                pluginCall.reject("Firebase analytics is not initialized");
                return;
            }
            if (!pluginCall.hasOption("name")) {
                pluginCall.reject("name property is missing");
                return;
            }
            String string = pluginCall.getString("name");
            JSObject jSObject = pluginCall.getData().getJSObject(NativeProtocol.WEB_DIALOG_PARAMS);
            this.mFirebaseAnalytics.logEvent(string, jSObject != null ? convertJsonToBundle(jSObject) : null);
            pluginCall.resolve();
        } catch (Exception e) {
            pluginCall.reject(e.getLocalizedMessage());
        }
    }

    @PluginMethod
    public void setCollectionEnabled(PluginCall pluginCall) {
        if (this.mFirebaseAnalytics == null) {
            pluginCall.reject("Firebase analytics is not initialized");
            return;
        }
        this.mFirebaseAnalytics.setAnalyticsCollectionEnabled(pluginCall.getBoolean("enabled", false).booleanValue());
        pluginCall.resolve();
    }

    @PluginMethod
    @Deprecated
    public void enable(PluginCall pluginCall) {
        com.google.firebase.analytics.FirebaseAnalytics firebaseAnalytics = this.mFirebaseAnalytics;
        if (firebaseAnalytics == null) {
            pluginCall.reject("Firebase analytics is not initialized");
        } else {
            firebaseAnalytics.setAnalyticsCollectionEnabled(true);
            pluginCall.resolve();
        }
    }

    @PluginMethod
    @Deprecated
    public void disable(PluginCall pluginCall) {
        com.google.firebase.analytics.FirebaseAnalytics firebaseAnalytics = this.mFirebaseAnalytics;
        if (firebaseAnalytics == null) {
            pluginCall.reject("Firebase analytics is not initialized");
        } else {
            firebaseAnalytics.setAnalyticsCollectionEnabled(false);
            pluginCall.resolve();
        }
    }

    @PluginMethod
    public void setSessionTimeoutDuration(PluginCall pluginCall) {
        if (this.mFirebaseAnalytics == null) {
            pluginCall.reject("Firebase analytics is not initialized");
            return;
        }
        this.mFirebaseAnalytics.setSessionTimeoutDuration(pluginCall.getInt(TypedValues.TransitionType.S_DURATION, 1800).intValue());
        pluginCall.resolve();
    }

    public static Bundle convertJsonToBundle(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null && jSONObject.length() != 0) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    Object obj = jSONObject.get(next);
                    if (obj != null) {
                        if (obj instanceof String) {
                            bundle.putString(next, (String) obj);
                        } else if (obj instanceof Boolean) {
                            bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            bundle.putInt(next, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            bundle.putLong(next, ((Long) obj).longValue());
                        } else if (obj instanceof Float) {
                            bundle.putFloat(next, ((Float) obj).floatValue());
                        } else if (obj instanceof Double) {
                            bundle.putDouble(next, ((Double) obj).doubleValue());
                        } else if (obj instanceof JSONObject) {
                            bundle.putBundle(next, convertJsonToBundle((JSONObject) obj));
                        } else if (obj instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) obj;
                            int i = 0;
                            Object obj2 = jSONArray.length() == 0 ? null : jSONArray.get(0);
                            if (obj2 != null) {
                                if (obj2 instanceof JSONObject) {
                                    Bundle[] bundleArr = new Bundle[jSONArray.length()];
                                    while (i < jSONArray.length()) {
                                        bundleArr[i] = convertJsonToBundle(jSONArray.getJSONObject(i));
                                        i++;
                                    }
                                    bundle.putParcelableArray(next, bundleArr);
                                } else if (obj2 instanceof String) {
                                    String[] strArr = new String[jSONArray.length()];
                                    while (i < jSONArray.length()) {
                                        strArr[i] = jSONArray.getString(i);
                                        i++;
                                    }
                                    bundle.putStringArray(next, strArr);
                                } else if ((obj2 instanceof Integer) || (obj2 instanceof Float) || (obj2 instanceof Double)) {
                                    float[] fArr = new float[jSONArray.length()];
                                    while (i < jSONArray.length()) {
                                        fArr[i] = ((Number) jSONArray.get(i)).floatValue();
                                        i++;
                                    }
                                    bundle.putFloatArray(next, fArr);
                                }
                            }
                        }
                    }
                } catch (ClassCastException | JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        return bundle;
    }

    @PluginMethod
    public void setConsent(PluginCall pluginCall) {
        Log.d("FirebaseAnalytics", "setConsent called");
        EnumMap enumMap = new EnumMap(FirebaseAnalytics.ConsentType.class);
        enumMap.put((EnumMap) FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE, (FirebaseAnalytics.ConsentType) FirebaseAnalytics.ConsentStatus.GRANTED);
        enumMap.put((EnumMap) FirebaseAnalytics.ConsentType.AD_STORAGE, (FirebaseAnalytics.ConsentType) FirebaseAnalytics.ConsentStatus.GRANTED);
        enumMap.put((EnumMap) FirebaseAnalytics.ConsentType.AD_USER_DATA, (FirebaseAnalytics.ConsentType) FirebaseAnalytics.ConsentStatus.GRANTED);
        enumMap.put((EnumMap) FirebaseAnalytics.ConsentType.AD_PERSONALIZATION, (FirebaseAnalytics.ConsentType) FirebaseAnalytics.ConsentStatus.GRANTED);
        this.mFirebaseAnalytics.setConsent(enumMap);
        Log.d("FirebaseAnalytics", "Consent set successfully");
        pluginCall.resolve();
    }
}
