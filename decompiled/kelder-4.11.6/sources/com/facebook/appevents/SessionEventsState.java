package com.facebook.appevents;

import H1.F;
import N1.C0162c;
import N1.C0176q;
import N1.EnumC0174o;
import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.eventdeactivation.EventDeactivationManager;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class SessionEventsState {
    private List<AppEvent> accumulatedEvents;
    private final String anonymousAppDeviceGUID;
    private final C0162c attributionIdentifiers;
    private final List<AppEvent> inFlightEvents;
    private int numSkippedEventsDueToFullBuffer;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SessionEventsState";
    private static final int MAX_ACCUMULATED_LOG_EVENTS = 1000;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public SessionEventsState(C0162c attributionIdentifiers, String anonymousAppDeviceGUID) {
        l.f(attributionIdentifiers, "attributionIdentifiers");
        l.f(anonymousAppDeviceGUID, "anonymousAppDeviceGUID");
        this.attributionIdentifiers = attributionIdentifiers;
        this.anonymousAppDeviceGUID = anonymousAppDeviceGUID;
        this.accumulatedEvents = new ArrayList();
        this.inFlightEvents = new ArrayList();
    }

    public final synchronized void accumulatePersistedEvents(List<AppEvent> events) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(events, "events");
            this.accumulatedEvents.addAll(events);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final synchronized void addEvent(AppEvent event) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(event, "event");
            if (this.accumulatedEvents.size() + this.inFlightEvents.size() >= MAX_ACCUMULATED_LOG_EVENTS) {
                this.numSkippedEventsDueToFullBuffer++;
            } else {
                this.accumulatedEvents.add(event);
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final synchronized void clearInFlightAndStats(boolean z2) {
        if (S1.a.b(this)) {
            return;
        }
        if (z2) {
            try {
                this.accumulatedEvents.addAll(this.inFlightEvents);
            } catch (Throwable th) {
                S1.a.a(this, th);
                return;
            }
        }
        this.inFlightEvents.clear();
        this.numSkippedEventsDueToFullBuffer = 0;
    }

    public final synchronized int getAccumulatedEventCount() {
        if (S1.a.b(this)) {
            return 0;
        }
        try {
            return this.accumulatedEvents.size();
        } catch (Throwable th) {
            S1.a.a(this, th);
            return 0;
        }
    }

    public final synchronized List<AppEvent> getEventsToPersist() {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            List<AppEvent> list = this.accumulatedEvents;
            this.accumulatedEvents = new ArrayList();
            return list;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public final int populateRequest(F request, Context applicationContext, boolean z2, boolean z6) {
        Throwable th;
        Throwable th2;
        if (S1.a.b(this)) {
            return 0;
        }
        try {
            l.f(request, "request");
            l.f(applicationContext, "applicationContext");
            try {
                synchronized (this) {
                    try {
                        int i5 = this.numSkippedEventsDueToFullBuffer;
                        EventDeactivationManager.processEvents(this.accumulatedEvents);
                        this.inFlightEvents.addAll(this.accumulatedEvents);
                        this.accumulatedEvents.clear();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        for (AppEvent appEvent : this.inFlightEvents) {
                            try {
                                if (!z2 && appEvent.isImplicit()) {
                                }
                                jSONArray.put(appEvent.getJsonObject());
                                jSONArray2.put(appEvent.getOperationalJsonObject());
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            populateRequest(request, applicationContext, i5, jSONArray, jSONArray2, z6);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th4) {
                            th = th4;
                            S1.a.a(this, th);
                            return 0;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                S1.a.a(this, th);
                return 0;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    private final void populateRequest(F f6, Context context, int i5, JSONArray jSONArray, JSONArray jSONArray2, boolean z2) {
        JSONObject jSONObject;
        try {
            if (S1.a.b(this)) {
                return;
            }
            try {
                jSONObject = AppEventsLoggerUtility.getJSONObjectForGraphAPICall(AppEventsLoggerUtility.GraphAPIActivityType.CUSTOM_APP_EVENTS, this.attributionIdentifiers, this.anonymousAppDeviceGUID, z2, context);
                if (this.numSkippedEventsDueToFullBuffer > 0) {
                    jSONObject.put("num_skipped_events", i5);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            f6.f1839c = jSONObject;
            Bundle bundle = f6.f1840d;
            String jSONArray3 = jSONArray.toString();
            l.e(jSONArray3, "events.toString()");
            bundle.putString("custom_events", jSONArray3);
            if (C0176q.b(EnumC0174o.IapLoggingLib5To7)) {
                bundle.putString("operational_parameters", jSONArray2.toString());
            }
            f6.f1841e = jSONArray3;
            f6.f1840d = bundle;
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }
}
