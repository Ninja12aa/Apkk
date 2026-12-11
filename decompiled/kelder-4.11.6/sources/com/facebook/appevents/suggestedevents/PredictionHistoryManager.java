package com.facebook.appevents.suggestedevents;

import G4.v;
import H1.w;
import N1.K;
import S1.a;
import android.content.SharedPreferences;
import android.view.View;
import com.facebook.appevents.codeless.internal.ViewHierarchy;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PredictionHistoryManager {
    private static final String CLICKED_PATH_STORE = "com.facebook.internal.SUGGESTED_EVENTS_HISTORY";
    private static final String SUGGESTED_EVENTS_HISTORY = "SUGGESTED_EVENTS_HISTORY";
    private static SharedPreferences shardPreferences;
    public static final PredictionHistoryManager INSTANCE = new PredictionHistoryManager();
    private static final Map<String, String> clickedViewPaths = new LinkedHashMap();
    private static final AtomicBoolean initialized = new AtomicBoolean(false);

    private PredictionHistoryManager() {
    }

    public static final void addPrediction(String pathID, String predictedEvent) {
        if (a.b(PredictionHistoryManager.class)) {
            return;
        }
        try {
            l.f(pathID, "pathID");
            l.f(predictedEvent, "predictedEvent");
            if (!initialized.get()) {
                INSTANCE.initAndWait();
            }
            Map<String, String> map = clickedViewPaths;
            map.put(pathID, predictedEvent);
            SharedPreferences sharedPreferences = shardPreferences;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(SUGGESTED_EVENTS_HISTORY, K.C(v.h(map))).apply();
            } else {
                l.k("shardPreferences");
                throw null;
            }
        } catch (Throwable th) {
            a.a(PredictionHistoryManager.class, th);
        }
    }

    public static final String getPathID(View view, String text) {
        if (a.b(PredictionHistoryManager.class)) {
            return null;
        }
        try {
            l.f(view, "view");
            l.f(text, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ViewHierarchyConstants.TEXT_KEY, text);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = ViewHierarchy.getParentOfView(view);
                }
                jSONObject.put(ViewHierarchyConstants.CLASS_NAME_KEY, jSONArray);
            } catch (JSONException unused) {
            }
            return K.J(jSONObject.toString());
        } catch (Throwable th) {
            a.a(PredictionHistoryManager.class, th);
            return null;
        }
    }

    private final void initAndWait() {
        String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (a.b(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = initialized;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = w.a().getSharedPreferences(CLICKED_PATH_STORE, 0);
            l.e(sharedPreferences, "getApplicationContext()\n…RE, Context.MODE_PRIVATE)");
            shardPreferences = sharedPreferences;
            Map<String, String> map = clickedViewPaths;
            String string = sharedPreferences.getString(SUGGESTED_EVENTS_HISTORY, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            if (string != null) {
                str = string;
            }
            map.putAll(K.B(str));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final String queryEvent(String pathID) {
        if (a.b(PredictionHistoryManager.class)) {
            return null;
        }
        try {
            l.f(pathID, "pathID");
            Map<String, String> map = clickedViewPaths;
            if (map.containsKey(pathID)) {
                return map.get(pathID);
            }
            return null;
        } catch (Throwable th) {
            a.a(PredictionHistoryManager.class, th);
            return null;
        }
    }
}
