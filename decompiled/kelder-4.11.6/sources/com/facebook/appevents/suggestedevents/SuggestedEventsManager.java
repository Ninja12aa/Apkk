package com.facebook.appevents.suggestedevents;

import H1.RunnableC0146c;
import H1.w;
import N1.C0178t;
import S1.a;
import android.app.Activity;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import com.facebook.appevents.ml.ModelManager;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class SuggestedEventsManager {
    private static final String ELIGIBLE_EVENTS_KEY = "eligible_for_prediction_events";
    private static final String PRODUCTION_EVENTS_KEY = "production_events";
    public static final SuggestedEventsManager INSTANCE = new SuggestedEventsManager();
    private static final AtomicBoolean enabled = new AtomicBoolean(false);
    private static final Set<String> productionEvents = new LinkedHashSet();
    private static final Set<String> eligibleEvents = new LinkedHashSet();

    private SuggestedEventsManager() {
    }

    public static final synchronized void enable() {
        synchronized (SuggestedEventsManager.class) {
            if (a.b(SuggestedEventsManager.class)) {
                return;
            }
            try {
                w.c().execute(new RunnableC0146c(5));
            } catch (Throwable th) {
                a.a(SuggestedEventsManager.class, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enable$lambda$0() {
        if (a.b(SuggestedEventsManager.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = enabled;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            INSTANCE.initialize();
        } catch (Throwable th) {
            a.a(SuggestedEventsManager.class, th);
        }
    }

    private final void initialize() {
        String str;
        if (a.b(this)) {
            return;
        }
        try {
            C0178t k6 = N1.w.k(w.b(), false);
            if (k6 != null && (str = k6.f2720k) != null) {
                populateEventsFromRawJsonString$facebook_core_release(str);
                if (productionEvents.isEmpty() && eligibleEvents.isEmpty()) {
                    return;
                }
                File ruleFile = ModelManager.getRuleFile(ModelManager.Task.MTML_APP_EVENT_PREDICTION);
                if (ruleFile == null) {
                    return;
                }
                FeatureExtractor.initialize(ruleFile);
                Activity currentActivity = ActivityLifecycleTracker.getCurrentActivity();
                if (currentActivity != null) {
                    trackActivity(currentActivity);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final boolean isEligibleEvents$facebook_core_release(String event) {
        if (a.b(SuggestedEventsManager.class)) {
            return false;
        }
        try {
            l.f(event, "event");
            return eligibleEvents.contains(event);
        } catch (Throwable th) {
            a.a(SuggestedEventsManager.class, th);
            return false;
        }
    }

    public static final boolean isEnabled() {
        if (a.b(SuggestedEventsManager.class)) {
            return false;
        }
        try {
            return enabled.get();
        } catch (Throwable th) {
            a.a(SuggestedEventsManager.class, th);
            return false;
        }
    }

    public static final boolean isProductionEvents$facebook_core_release(String event) {
        if (a.b(SuggestedEventsManager.class)) {
            return false;
        }
        try {
            l.f(event, "event");
            return productionEvents.contains(event);
        } catch (Throwable th) {
            a.a(SuggestedEventsManager.class, th);
            return false;
        }
    }

    public static final void trackActivity(Activity activity) {
        if (a.b(SuggestedEventsManager.class)) {
            return;
        }
        try {
            l.f(activity, "activity");
            try {
                if (!enabled.get() || !FeatureExtractor.isInitialized() || (productionEvents.isEmpty() && eligibleEvents.isEmpty())) {
                    ViewObserver.Companion.stopTrackingActivity(activity);
                    return;
                }
                ViewObserver.Companion.startTrackingActivity(activity);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.a(SuggestedEventsManager.class, th);
        }
    }

    public final void populateEventsFromRawJsonString$facebook_core_release(String str) {
        if (a.b(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(PRODUCTION_EVENTS_KEY)) {
                JSONArray jSONArray = jSONObject.getJSONArray(PRODUCTION_EVENTS_KEY);
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    Set<String> set = productionEvents;
                    String string = jSONArray.getString(i5);
                    l.e(string, "jsonArray.getString(i)");
                    set.add(string);
                }
            }
            if (jSONObject.has(ELIGIBLE_EVENTS_KEY)) {
                JSONArray jSONArray2 = jSONObject.getJSONArray(ELIGIBLE_EVENTS_KEY);
                int length2 = jSONArray2.length();
                for (int i6 = 0; i6 < length2; i6++) {
                    Set<String> set2 = eligibleEvents;
                    String string2 = jSONArray2.getString(i6);
                    l.e(string2, "jsonArray.getString(i)");
                    set2.add(string2);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            a.a(this, th);
        }
    }
}
