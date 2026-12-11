package com.facebook.appevents.codeless;

import H1.F;
import H1.J;
import H1.P;
import H1.w;
import N1.AbstractC0166g;
import N1.C0162c;
import N1.C0178t;
import S1.a;
import android.app.Activity;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.appevents.internal.AppEventUtility;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CodelessManager {
    private static String deviceSessionID;
    private static volatile boolean isCheckingSession;
    private static SensorManager sensorManager;
    private static ViewIndexer viewIndexer;
    public static final CodelessManager INSTANCE = new CodelessManager();
    private static final ViewIndexingTrigger viewIndexingTrigger = new ViewIndexingTrigger();
    private static final AtomicBoolean isCodelessEnabled = new AtomicBoolean(true);
    private static final AtomicBoolean isAppIndexingEnabled = new AtomicBoolean(false);

    private CodelessManager() {
    }

    private final void checkCodelessSession(String str) {
        if (a.b(this)) {
            return;
        }
        try {
            if (isCheckingSession) {
                return;
            }
            isCheckingSession = true;
            w.c().execute(new com.facebook.appevents.a(str, 1));
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkCodelessSession$lambda$1(String str) {
        Locale locale;
        String str2 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        if (a.b(CodelessManager.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            C0162c b2 = AbstractC0166g.b(w.a());
            JSONArray jSONArray = new JSONArray();
            String str3 = Build.MODEL;
            if (str3 == null) {
                str3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            jSONArray.put(str3);
            if ((b2 != null ? b2.a() : null) != null) {
                jSONArray.put(b2.a());
            } else {
                jSONArray.put(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            }
            jSONArray.put(AppEventsConstants.EVENT_PARAM_VALUE_NO);
            if (AppEventUtility.isEmulator()) {
                str2 = AppEventsConstants.EVENT_PARAM_VALUE_YES;
            }
            jSONArray.put(str2);
            try {
                locale = w.a().getResources().getConfiguration().locale;
            } catch (Exception unused) {
                locale = null;
            }
            if (locale == null) {
                locale = Locale.getDefault();
                l.e(locale, "getDefault()");
            }
            jSONArray.put(locale.getLanguage() + '_' + locale.getCountry());
            String jSONArray2 = jSONArray.toString();
            l.e(jSONArray2, "extInfoArray.toString()");
            bundle.putString(Constants.DEVICE_SESSION_ID, getCurrentDeviceSessionID$facebook_core_release());
            bundle.putString(Constants.EXTINFO, jSONArray2);
            String str4 = F.j;
            boolean z2 = true;
            JSONObject jSONObject = new F(null, String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1)), bundle, J.f1859T, null).c().f1855b;
            AtomicBoolean atomicBoolean = isAppIndexingEnabled;
            if (jSONObject == null || !jSONObject.optBoolean(Constants.APP_INDEXING_ENABLED, false)) {
                z2 = false;
            }
            atomicBoolean.set(z2);
            if (atomicBoolean.get()) {
                ViewIndexer viewIndexer2 = viewIndexer;
                if (viewIndexer2 != null) {
                    viewIndexer2.schedule();
                }
            } else {
                deviceSessionID = null;
            }
            isCheckingSession = false;
        } catch (Throwable th) {
            a.a(CodelessManager.class, th);
        }
    }

    public static final void disable() {
        if (a.b(CodelessManager.class)) {
            return;
        }
        try {
            isCodelessEnabled.set(false);
        } catch (Throwable th) {
            a.a(CodelessManager.class, th);
        }
    }

    public static final void enable() {
        if (a.b(CodelessManager.class)) {
            return;
        }
        try {
            isCodelessEnabled.set(true);
        } catch (Throwable th) {
            a.a(CodelessManager.class, th);
        }
    }

    public static final String getCurrentDeviceSessionID$facebook_core_release() {
        if (a.b(CodelessManager.class)) {
            return null;
        }
        try {
            if (deviceSessionID == null) {
                deviceSessionID = UUID.randomUUID().toString();
            }
            String str = deviceSessionID;
            l.d(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        } catch (Throwable th) {
            a.a(CodelessManager.class, th);
            return null;
        }
    }

    public static final boolean getIsAppIndexingEnabled$facebook_core_release() {
        if (a.b(CodelessManager.class)) {
            return false;
        }
        try {
            return isAppIndexingEnabled.get();
        } catch (Throwable th) {
            a.a(CodelessManager.class, th);
            return false;
        }
    }

    private final boolean isDebugOnEmulator() {
        a.b(this);
        return false;
    }

    public static final void onActivityDestroyed(Activity activity) {
        if (a.b(CodelessManager.class)) {
            return;
        }
        try {
            l.f(activity, "activity");
            CodelessMatcher.Companion.getInstance().destroy(activity);
        } catch (Throwable th) {
            a.a(CodelessManager.class, th);
        }
    }

    public static final void onActivityPaused(Activity activity) {
        if (a.b(CodelessManager.class)) {
            return;
        }
        try {
            l.f(activity, "activity");
            if (isCodelessEnabled.get()) {
                CodelessMatcher.Companion.getInstance().remove(activity);
                ViewIndexer viewIndexer2 = viewIndexer;
                if (viewIndexer2 != null) {
                    viewIndexer2.unschedule();
                }
                SensorManager sensorManager2 = sensorManager;
                if (sensorManager2 != null) {
                    sensorManager2.unregisterListener(viewIndexingTrigger);
                }
            }
        } catch (Throwable th) {
            a.a(CodelessManager.class, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x003b, code lost:
    
        if (com.facebook.appevents.codeless.CodelessManager.INSTANCE.isDebugOnEmulator() != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onActivityResumed(android.app.Activity r8) {
        /*
            java.lang.Class<com.facebook.appevents.codeless.CodelessManager> r0 = com.facebook.appevents.codeless.CodelessManager.class
            boolean r1 = S1.a.b(r0)
            if (r1 == 0) goto La
            goto L84
        La:
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.l.f(r8, r1)     // Catch: java.lang.Throwable -> L6f
            java.util.concurrent.atomic.AtomicBoolean r1 = com.facebook.appevents.codeless.CodelessManager.isCodelessEnabled     // Catch: java.lang.Throwable -> L6f
            boolean r1 = r1.get()     // Catch: java.lang.Throwable -> L6f
            if (r1 != 0) goto L18
            goto L84
        L18:
            com.facebook.appevents.codeless.CodelessMatcher$Companion r1 = com.facebook.appevents.codeless.CodelessMatcher.Companion     // Catch: java.lang.Throwable -> L6f
            com.facebook.appevents.codeless.CodelessMatcher r1 = r1.getInstance()     // Catch: java.lang.Throwable -> L6f
            r1.add(r8)     // Catch: java.lang.Throwable -> L6f
            android.content.Context r1 = r8.getApplicationContext()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r2 = H1.w.b()     // Catch: java.lang.Throwable -> L6f
            N1.t r3 = N1.w.b(r2)     // Catch: java.lang.Throwable -> L6f
            r4 = 1
            if (r3 == 0) goto L35
            boolean r5 = r3.f2717g     // Catch: java.lang.Throwable -> L6f
            if (r5 != r4) goto L35
            goto L3d
        L35:
            com.facebook.appevents.codeless.CodelessManager r5 = com.facebook.appevents.codeless.CodelessManager.INSTANCE     // Catch: java.lang.Throwable -> L6f
            boolean r5 = r5.isDebugOnEmulator()     // Catch: java.lang.Throwable -> L6f
            if (r5 == 0) goto L71
        L3d:
            java.lang.String r5 = "sensor"
            java.lang.Object r1 = r1.getSystemService(r5)     // Catch: java.lang.Throwable -> L6f
            android.hardware.SensorManager r1 = (android.hardware.SensorManager) r1     // Catch: java.lang.Throwable -> L6f
            if (r1 != 0) goto L48
            goto L84
        L48:
            com.facebook.appevents.codeless.CodelessManager.sensorManager = r1     // Catch: java.lang.Throwable -> L6f
            android.hardware.Sensor r4 = r1.getDefaultSensor(r4)     // Catch: java.lang.Throwable -> L6f
            com.facebook.appevents.codeless.ViewIndexer r5 = new com.facebook.appevents.codeless.ViewIndexer     // Catch: java.lang.Throwable -> L6f
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L6f
            com.facebook.appevents.codeless.CodelessManager.viewIndexer = r5     // Catch: java.lang.Throwable -> L6f
            com.facebook.appevents.codeless.ViewIndexingTrigger r8 = com.facebook.appevents.codeless.CodelessManager.viewIndexingTrigger     // Catch: java.lang.Throwable -> L6f
            A.f r6 = new A.f     // Catch: java.lang.Throwable -> L6f
            r7 = 13
            r6.<init>(r7, r3, r2)     // Catch: java.lang.Throwable -> L6f
            r8.setOnShakeListener(r6)     // Catch: java.lang.Throwable -> L6f
            r6 = 2
            r1.registerListener(r8, r4, r6)     // Catch: java.lang.Throwable -> L6f
            if (r3 == 0) goto L71
            boolean r8 = r3.f2717g     // Catch: java.lang.Throwable -> L6f
            if (r8 == 0) goto L71
            r5.schedule()     // Catch: java.lang.Throwable -> L6f
            goto L71
        L6f:
            r8 = move-exception
            goto L85
        L71:
            com.facebook.appevents.codeless.CodelessManager r8 = com.facebook.appevents.codeless.CodelessManager.INSTANCE     // Catch: java.lang.Throwable -> L6f
            boolean r1 = r8.isDebugOnEmulator()     // Catch: java.lang.Throwable -> L6f
            if (r1 == 0) goto L84
            java.util.concurrent.atomic.AtomicBoolean r1 = com.facebook.appevents.codeless.CodelessManager.isAppIndexingEnabled     // Catch: java.lang.Throwable -> L6f
            boolean r1 = r1.get()     // Catch: java.lang.Throwable -> L6f
            if (r1 != 0) goto L84
            r8.checkCodelessSession(r2)     // Catch: java.lang.Throwable -> L6f
        L84:
            return
        L85:
            S1.a.a(r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.codeless.CodelessManager.onActivityResumed(android.app.Activity):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResumed$lambda$0(C0178t c0178t, String appId) {
        if (a.b(CodelessManager.class)) {
            return;
        }
        try {
            l.f(appId, "$appId");
            boolean z2 = false;
            boolean z6 = c0178t != null && c0178t.f2717g;
            w wVar = w.f1987a;
            P p6 = P.f1883a;
            if (!a.b(P.class)) {
                try {
                    P.f1883a.e();
                    z2 = P.f1889g.a();
                } catch (Throwable th) {
                    a.a(P.class, th);
                }
            }
            if (z6 && z2) {
                INSTANCE.checkCodelessSession(appId);
            }
        } catch (Throwable th2) {
            a.a(CodelessManager.class, th2);
        }
    }

    public static final void updateAppIndexing$facebook_core_release(boolean z2) {
        if (a.b(CodelessManager.class)) {
            return;
        }
        try {
            isAppIndexingEnabled.set(z2);
        } catch (Throwable th) {
            a.a(CodelessManager.class, th);
        }
    }
}
