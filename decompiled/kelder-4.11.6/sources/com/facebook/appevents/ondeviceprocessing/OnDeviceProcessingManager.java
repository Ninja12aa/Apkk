package com.facebook.appevents.ondeviceprocessing;

import H1.w;
import N1.K;
import N1.r;
import S1.a;
import X2.C;
import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventsConstants;
import java.util.Set;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class OnDeviceProcessingManager {
    public static final OnDeviceProcessingManager INSTANCE = new OnDeviceProcessingManager();
    private static final Set<String> ALLOWED_IMPLICIT_EVENTS = C.b(AppEventsConstants.EVENT_NAME_PURCHASED, AppEventsConstants.EVENT_NAME_START_TRIAL, AppEventsConstants.EVENT_NAME_SUBSCRIBE);

    private OnDeviceProcessingManager() {
    }

    private final boolean isEventEligibleForOnDeviceProcessing(AppEvent appEvent) {
        if (a.b(this)) {
            return false;
        }
        try {
            return !appEvent.isImplicit() || (appEvent.isImplicit() && ALLOWED_IMPLICIT_EVENTS.contains(appEvent.getName()));
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    public static final boolean isOnDeviceProcessingEnabled() {
        if (!a.b(OnDeviceProcessingManager.class)) {
            try {
                if (!w.f(w.a()) && !K.w()) {
                    if (RemoteServiceWrapper.isServiceAvailable()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                a.a(OnDeviceProcessingManager.class, th);
                return false;
            }
        }
        return false;
    }

    public static final void sendCustomEventAsync(String applicationId, AppEvent event) {
        if (a.b(OnDeviceProcessingManager.class)) {
            return;
        }
        try {
            l.f(applicationId, "applicationId");
            l.f(event, "event");
            if (INSTANCE.isEventEligibleForOnDeviceProcessing(event)) {
                w.c().execute(new com.facebook.appevents.gps.ara.a(applicationId, event, 1));
            }
        } catch (Throwable th) {
            a.a(OnDeviceProcessingManager.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendCustomEventAsync$lambda$1(String applicationId, AppEvent event) {
        if (a.b(OnDeviceProcessingManager.class)) {
            return;
        }
        try {
            l.f(applicationId, "$applicationId");
            l.f(event, "$event");
            RemoteServiceWrapper.sendCustomEvents(applicationId, G4.l.e(event));
        } catch (Throwable th) {
            a.a(OnDeviceProcessingManager.class, th);
        }
    }

    public static final void sendInstallEventAsync(String str, String str2) {
        if (a.b(OnDeviceProcessingManager.class)) {
            return;
        }
        try {
            Context a3 = w.a();
            if (str == null || str2 == null) {
                return;
            }
            w.c().execute(new r(a3, str2, str, 2));
        } catch (Throwable th) {
            a.a(OnDeviceProcessingManager.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendInstallEventAsync$lambda$0(Context context, String str, String str2) {
        if (a.b(OnDeviceProcessingManager.class)) {
            return;
        }
        try {
            l.f(context, "$context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            String str3 = str2 + "pingForOnDevice";
            if (sharedPreferences.getLong(str3, 0L) == 0) {
                RemoteServiceWrapper.sendInstallEvent(str2);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong(str3, System.currentTimeMillis());
                edit.apply();
            }
        } catch (Throwable th) {
            a.a(OnDeviceProcessingManager.class, th);
        }
    }
}
