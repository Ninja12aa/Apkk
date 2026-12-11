package com.facebook.appevents.ondeviceprocessing;

import G4.k;
import N1.C0178t;
import N1.w;
import S1.a;
import android.os.Bundle;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.eventdeactivation.EventDeactivationManager;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class RemoteServiceParametersHelper {
    public static final RemoteServiceParametersHelper INSTANCE = new RemoteServiceParametersHelper();
    private static final String TAG = "RemoteServiceWrapper";

    private RemoteServiceParametersHelper() {
    }

    public static final Bundle buildEventsBundle(RemoteServiceWrapper.EventType eventType, String applicationId, List<AppEvent> appEvents) {
        if (a.b(RemoteServiceParametersHelper.class)) {
            return null;
        }
        try {
            l.f(eventType, "eventType");
            l.f(applicationId, "applicationId");
            l.f(appEvents, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString("event", eventType.toString());
            bundle.putString("app_id", applicationId);
            if (RemoteServiceWrapper.EventType.CUSTOM_APP_EVENTS != eventType) {
                return bundle;
            }
            JSONArray buildEventsJson = INSTANCE.buildEventsJson(appEvents, applicationId);
            if (buildEventsJson.length() == 0) {
                return null;
            }
            bundle.putString("custom_events", buildEventsJson.toString());
            return bundle;
        } catch (Throwable th) {
            a.a(RemoteServiceParametersHelper.class, th);
            return null;
        }
    }

    private final JSONArray buildEventsJson(List<AppEvent> list, String str) {
        if (a.b(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList u3 = k.u(list);
            EventDeactivationManager.processEvents(u3);
            boolean includeImplicitEvents = includeImplicitEvents(str);
            Iterator it = u3.iterator();
            while (it.hasNext()) {
                AppEvent appEvent = (AppEvent) it.next();
                if (appEvent.isImplicit()) {
                    if (appEvent.isImplicit() && includeImplicitEvents) {
                    }
                }
                jSONArray.put(appEvent.getJsonObject());
            }
            return jSONArray;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final boolean includeImplicitEvents(String str) {
        if (a.b(this)) {
            return false;
        }
        try {
            C0178t k6 = w.k(str, false);
            if (k6 != null) {
                return k6.f2711a;
            }
            return false;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }
}
