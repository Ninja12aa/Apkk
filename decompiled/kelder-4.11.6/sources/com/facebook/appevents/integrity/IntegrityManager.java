package com.facebook.appevents.integrity;

import G4.k;
import H1.w;
import N1.C0177s;
import S1.a;
import com.facebook.appevents.ml.ModelManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class IntegrityManager {
    public static final IntegrityManager INSTANCE = new IntegrityManager();
    public static final String INTEGRITY_TYPE_ADDRESS = "address";
    public static final String INTEGRITY_TYPE_HEALTH = "health";
    public static final String INTEGRITY_TYPE_NONE = "none";
    private static final String RESTRICTIVE_ON_DEVICE_PARAMS_KEY = "_onDeviceParams";
    private static boolean enabled;
    private static boolean isSampleEnabled;

    private IntegrityManager() {
    }

    public static final void enable() {
        if (a.b(IntegrityManager.class)) {
            return;
        }
        try {
            enabled = true;
            isSampleEnabled = C0177s.b("FBSDKFeatureIntegritySample", w.b(), false);
        } catch (Throwable th) {
            a.a(IntegrityManager.class, th);
        }
    }

    private final String getIntegrityPredictionResult(String str) {
        if (a.b(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i5 = 0; i5 < 30; i5++) {
                fArr[i5] = 0.0f;
            }
            String[] predict = ModelManager.predict(ModelManager.Task.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
            if (predict == null) {
                return INTEGRITY_TYPE_NONE;
            }
            String str2 = predict[0];
            return str2 == null ? INTEGRITY_TYPE_NONE : str2;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public static final void processParameters(Map<String, String> parameters) {
        if (a.b(IntegrityManager.class)) {
            return;
        }
        try {
            l.f(parameters, "parameters");
            if (!enabled || parameters.isEmpty()) {
                return;
            }
            try {
                List<String> t3 = k.t(parameters.keySet());
                JSONObject jSONObject = new JSONObject();
                for (String str : t3) {
                    String str2 = parameters.get(str);
                    if (str2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String str3 = str2;
                    IntegrityManager integrityManager = INSTANCE;
                    if (!integrityManager.shouldFilter(str) && !integrityManager.shouldFilter(str3)) {
                    }
                    parameters.remove(str);
                    if (!isSampleEnabled) {
                        str3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                    }
                    jSONObject.put(str, str3);
                }
                if (jSONObject.length() != 0) {
                    String jSONObject2 = jSONObject.toString();
                    l.e(jSONObject2, "restrictiveParamJson.toString()");
                    parameters.put(RESTRICTIVE_ON_DEVICE_PARAMS_KEY, jSONObject2);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.a(IntegrityManager.class, th);
        }
    }

    private final boolean shouldFilter(String str) {
        if (a.b(this)) {
            return false;
        }
        try {
            return !INTEGRITY_TYPE_NONE.equals(getIntegrityPredictionResult(str));
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }
}
