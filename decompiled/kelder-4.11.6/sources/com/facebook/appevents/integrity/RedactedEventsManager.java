package com.facebook.appevents.integrity;

import N1.C0178t;
import N1.K;
import N1.w;
import S1.a;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class RedactedEventsManager {
    private static boolean enabled;
    public static final RedactedEventsManager INSTANCE = new RedactedEventsManager();
    private static Map<String, HashSet<String>> redactedEvents = new HashMap();

    private RedactedEventsManager() {
    }

    public static final void disable() {
        if (a.b(RedactedEventsManager.class)) {
            return;
        }
        try {
            enabled = false;
            redactedEvents = new HashMap();
        } catch (Throwable th) {
            a.a(RedactedEventsManager.class, th);
        }
    }

    public static final void enable() {
        if (a.b(RedactedEventsManager.class)) {
            return;
        }
        try {
            INSTANCE.loadRedactedEvents();
            if (redactedEvents.isEmpty()) {
                return;
            }
            enabled = true;
        } catch (Throwable th) {
            a.a(RedactedEventsManager.class, th);
        }
    }

    private final String getRedactionString(String str) {
        if (a.b(this)) {
            return null;
        }
        try {
            for (String str2 : redactedEvents.keySet()) {
                HashSet<String> hashSet = redactedEvents.get(str2);
                if (hashSet != null && hashSet.contains(str)) {
                    return str2;
                }
            }
            return null;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final void loadRedactedEvents() {
        HashSet<String> e6;
        if (a.b(this)) {
            return;
        }
        try {
            C0178t k6 = w.k(H1.w.b(), false);
            if (k6 == null) {
                return;
            }
            try {
                redactedEvents = new HashMap();
                JSONArray jSONArray = k6.f2725p;
                if (jSONArray == null || jSONArray.length() == 0) {
                    return;
                }
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i5);
                    boolean has = jSONObject.has(Constants.KEY);
                    boolean has2 = jSONObject.has("value");
                    if (has && has2) {
                        String string = jSONObject.getString(Constants.KEY);
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        if (string != null && (e6 = K.e(jSONArray2)) != null) {
                            redactedEvents.put(string, e6);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final String processEventsRedaction(String eventName) {
        if (a.b(RedactedEventsManager.class)) {
            return null;
        }
        try {
            l.f(eventName, "eventName");
            if (enabled) {
                String redactionString = INSTANCE.getRedactionString(eventName);
                if (redactionString != null) {
                    return redactionString;
                }
            }
            return eventName;
        } catch (Throwable th) {
            a.a(RedactedEventsManager.class, th);
            return null;
        }
    }
}
