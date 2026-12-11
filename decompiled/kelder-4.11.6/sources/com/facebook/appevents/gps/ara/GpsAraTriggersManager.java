package com.facebook.appevents.gps.ara;

import H1.w;
import X2.J3;
import Z4.b;
import Z4.c;
import Z4.h;
import Z4.i;
import a5.o;
import android.adservices.measurement.MeasurementManager;
import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.gps.GpsDebugLogger;
import com.facebook.appevents.internal.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.Build;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GpsAraTriggersManager {
    private static final String GPS_PREFIX = "gps";
    public static final GpsAraTriggersManager INSTANCE = new GpsAraTriggersManager();
    private static final String REPLACEMENT_STRING = "_removed_";
    private static final String TAG;
    private static boolean enabled;
    private static GpsDebugLogger gpsDebugLogger;
    private static String serverUri;

    static {
        String cls = GpsAraTriggersManager.class.toString();
        l.e(cls, "GpsAraTriggersManager::class.java.toString()");
        TAG = cls;
    }

    private GpsAraTriggersManager() {
    }

    public static final /* synthetic */ GpsDebugLogger access$getGpsDebugLogger$p() {
        if (S1.a.b(GpsAraTriggersManager.class)) {
            return null;
        }
        try {
            return gpsDebugLogger;
        } catch (Throwable th) {
            S1.a.a(GpsAraTriggersManager.class, th);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$p() {
        if (S1.a.b(GpsAraTriggersManager.class)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            S1.a.a(GpsAraTriggersManager.class, th);
            return null;
        }
    }

    private final boolean canRegisterTrigger() {
        if (S1.a.b(this)) {
            return false;
        }
        try {
            if (!enabled || Build.VERSION.SDK_INT < 33) {
                return false;
            }
            try {
                Class.forName("android.adservices.measurement.MeasurementManager");
                Class.forName("android.os.OutcomeReceiver");
                return true;
            } catch (Error e6) {
                Log.i(TAG, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                GpsDebugLogger gpsDebugLogger2 = gpsDebugLogger;
                if (gpsDebugLogger2 == null) {
                    l.k("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle = new Bundle();
                bundle.putString(Constants.GPS_ARA_FAILED_REASON, e6.toString());
                gpsDebugLogger2.log(Constants.GPS_ARA_FAILED, bundle);
                return false;
            } catch (Exception e7) {
                Log.i(TAG, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                GpsDebugLogger gpsDebugLogger3 = gpsDebugLogger;
                if (gpsDebugLogger3 == null) {
                    l.k("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString(Constants.GPS_ARA_FAILED_REASON, e7.toString());
                gpsDebugLogger3.log(Constants.GPS_ARA_FAILED, bundle2);
                return false;
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
            return false;
        }
    }

    public static final void enable() {
        if (S1.a.b(GpsAraTriggersManager.class)) {
            return;
        }
        try {
            enabled = true;
            gpsDebugLogger = new GpsDebugLogger(w.a());
            serverUri = "https://www." + w.f2002q + "/privacy_sandbox/mobile/register/trigger";
        } catch (Throwable th) {
            S1.a.a(GpsAraTriggersManager.class, th);
        }
    }

    private final String getEventParameters(AppEvent appEvent) {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = appEvent.getJSONObject();
            if (jSONObject != null && jSONObject.length() != 0) {
                Iterator<String> keys = jSONObject.keys();
                l.e(keys, "params.keys()");
                c cVar = new c(new c(new Z4.a(new h(keys)), new GpsAraTriggersManager$getEventParameters$1(jSONObject), 2), new i(0), 0);
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                b bVar = new b(cVar);
                int i5 = 0;
                while (bVar.hasNext()) {
                    Object next = bVar.next();
                    i5++;
                    if (i5 > 1) {
                        sb.append((CharSequence) "&");
                    }
                    J3.a(sb, next, null);
                }
                sb.append((CharSequence) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                return sb.toString();
            }
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    private final boolean isValidEvent(AppEvent appEvent) {
        if (!S1.a.b(this)) {
            try {
                String eventName = appEvent.getJSONObject().getString(Constants.EVENT_NAME_EVENT_KEY);
                if (!l.a(eventName, REPLACEMENT_STRING)) {
                    l.e(eventName, "eventName");
                    if (!o.c(eventName, GPS_PREFIX)) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                S1.a.a(this, th);
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerTriggerAsync$lambda$0(String applicationId, AppEvent event) {
        if (S1.a.b(GpsAraTriggersManager.class)) {
            return;
        }
        try {
            l.f(applicationId, "$applicationId");
            l.f(event, "$event");
            INSTANCE.registerTrigger(applicationId, event);
        } catch (Throwable th) {
            S1.a.a(GpsAraTriggersManager.class, th);
        }
    }

    @TargetApi(Build.API_LEVELS.API_34)
    public final void registerTrigger(String applicationId, AppEvent event) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(applicationId, "applicationId");
            l.f(event, "event");
            if (isValidEvent(event) && canRegisterTrigger()) {
                Context a3 = w.a();
                try {
                    MeasurementManager h6 = J1.a.h(a3.getSystemService(J1.a.p()));
                    if (h6 == null) {
                        h6 = MeasurementManager.get(a3.getApplicationContext());
                    }
                    if (h6 == null) {
                        Log.w(TAG, "FAILURE_GET_MEASUREMENT_MANAGER");
                        GpsDebugLogger gpsDebugLogger2 = gpsDebugLogger;
                        if (gpsDebugLogger2 == null) {
                            l.k("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString(Constants.GPS_ARA_FAILED_REASON, "Failed to get measurement manager");
                        gpsDebugLogger2.log(Constants.GPS_ARA_FAILED, bundle);
                        return;
                    }
                    String eventParameters = getEventParameters(event);
                    StringBuilder sb = new StringBuilder();
                    String str = serverUri;
                    if (str == null) {
                        l.k("serverUri");
                        throw null;
                    }
                    sb.append(str);
                    sb.append("?app_id=");
                    sb.append(applicationId);
                    sb.append('&');
                    sb.append(eventParameters);
                    Uri parse = Uri.parse(sb.toString());
                    l.e(parse, "parse(\"$serverUri?$appId…=$applicationId&$params\")");
                    h6.registerTrigger(parse, w.c(), new OutcomeReceiver() { // from class: com.facebook.appevents.gps.ara.GpsAraTriggersManager$registerTrigger$outcomeReceiver$1
                        public void onResult(Object result) {
                            l.f(result, "result");
                            Log.d(GpsAraTriggersManager.access$getTAG$p(), "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
                            GpsDebugLogger access$getGpsDebugLogger$p = GpsAraTriggersManager.access$getGpsDebugLogger$p();
                            if (access$getGpsDebugLogger$p != null) {
                                access$getGpsDebugLogger$p.log(Constants.GPS_ARA_SUCCEED, null);
                            } else {
                                l.k("gpsDebugLogger");
                                throw null;
                            }
                        }

                        public void onError(Exception error) {
                            l.f(error, "error");
                            Log.d(GpsAraTriggersManager.access$getTAG$p(), "OUTCOME_RECEIVER_TRIGGER_FAILURE");
                            GpsDebugLogger access$getGpsDebugLogger$p = GpsAraTriggersManager.access$getGpsDebugLogger$p();
                            if (access$getGpsDebugLogger$p == null) {
                                l.k("gpsDebugLogger");
                                throw null;
                            }
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(Constants.GPS_ARA_FAILED_REASON, error.toString());
                            access$getGpsDebugLogger$p.log(Constants.GPS_ARA_FAILED, bundle2);
                        }
                    });
                } catch (Error e6) {
                    Log.w(TAG, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                    GpsDebugLogger gpsDebugLogger3 = gpsDebugLogger;
                    if (gpsDebugLogger3 == null) {
                        l.k("gpsDebugLogger");
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(Constants.GPS_ARA_FAILED_REASON, e6.toString());
                    gpsDebugLogger3.log(Constants.GPS_ARA_FAILED, bundle2);
                } catch (Exception e7) {
                    Log.w(TAG, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                    GpsDebugLogger gpsDebugLogger4 = gpsDebugLogger;
                    if (gpsDebugLogger4 == null) {
                        l.k("gpsDebugLogger");
                        throw null;
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(Constants.GPS_ARA_FAILED_REASON, e7.toString());
                    gpsDebugLogger4.log(Constants.GPS_ARA_FAILED, bundle3);
                }
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void registerTriggerAsync(String applicationId, AppEvent event) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(applicationId, "applicationId");
            l.f(event, "event");
            w.c().execute(new a(applicationId, event, 0));
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }
}
