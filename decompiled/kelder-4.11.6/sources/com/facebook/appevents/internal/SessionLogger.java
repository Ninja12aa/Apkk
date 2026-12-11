package com.facebook.appevents.internal;

import H1.K;
import N1.A;
import android.os.Bundle;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.InternalAppEventsLogger;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class SessionLogger {
    public static final SessionLogger INSTANCE = new SessionLogger();
    private static final String TAG = SessionLogger.class.getCanonicalName();
    private static final long[] INACTIVE_SECONDS_QUANTA = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    private SessionLogger() {
    }

    public static final int getQuantaIndex(long j) {
        if (S1.a.b(SessionLogger.class)) {
            return 0;
        }
        int i5 = 0;
        while (true) {
            try {
                long[] jArr = INACTIVE_SECONDS_QUANTA;
                if (i5 >= jArr.length || jArr[i5] >= j) {
                    break;
                }
                i5++;
            } catch (Throwable th) {
                S1.a.a(SessionLogger.class, th);
                return 0;
            }
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0009, B:6:0x0015, B:9:0x0020, B:11:0x003e), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void logActivateApp(java.lang.String r2, com.facebook.appevents.internal.SourceApplicationInfo r3, java.lang.String r4, android.content.Context r5) {
        /*
            java.lang.Class<com.facebook.appevents.internal.SessionLogger> r0 = com.facebook.appevents.internal.SessionLogger.class
            boolean r1 = S1.a.b(r0)
            if (r1 == 0) goto L9
            goto L41
        L9:
            java.lang.String r1 = "activityName"
            kotlin.jvm.internal.l.f(r2, r1)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.f(r5, r1)     // Catch: java.lang.Throwable -> L1c
            if (r3 == 0) goto L1e
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L1c
            if (r3 != 0) goto L20
            goto L1e
        L1c:
            r2 = move-exception
            goto L42
        L1e:
            java.lang.String r3 = "Unclassified"
        L20:
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> L1c
            r5.<init>()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = "fb_mobile_launch_source"
            r5.putString(r1, r3)     // Catch: java.lang.Throwable -> L1c
            com.facebook.appevents.InternalAppEventsLogger$Companion r3 = com.facebook.appevents.InternalAppEventsLogger.Companion     // Catch: java.lang.Throwable -> L1c
            r1 = 0
            com.facebook.appevents.InternalAppEventsLogger r2 = r3.createInstance(r2, r4, r1)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r4 = "fb_mobile_activate_app"
            r2.logEvent(r4, r5)     // Catch: java.lang.Throwable -> L1c
            com.facebook.appevents.AppEventsLogger$FlushBehavior r3 = r3.getFlushBehavior()     // Catch: java.lang.Throwable -> L1c
            com.facebook.appevents.AppEventsLogger$FlushBehavior r4 = com.facebook.appevents.AppEventsLogger.FlushBehavior.EXPLICIT_ONLY     // Catch: java.lang.Throwable -> L1c
            if (r3 == r4) goto L41
            r2.flush()     // Catch: java.lang.Throwable -> L1c
        L41:
            return
        L42:
            S1.a.a(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.internal.SessionLogger.logActivateApp(java.lang.String, com.facebook.appevents.internal.SourceApplicationInfo, java.lang.String, android.content.Context):void");
    }

    private final void logClockSkewEvent() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            L3.a aVar = A.f2570c;
            K k6 = K.f1863U;
            String str = TAG;
            l.c(str);
            L3.a.q(k6, str, "Clock skew detected");
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public static final void logDeactivateApp(String activityName, SessionInfo sessionInfo, String str) {
        long longValue;
        String str2;
        if (S1.a.b(SessionLogger.class)) {
            return;
        }
        try {
            l.f(activityName, "activityName");
            if (sessionInfo == null) {
                return;
            }
            Long diskRestoreTime = sessionInfo.getDiskRestoreTime();
            if (diskRestoreTime != null) {
                longValue = diskRestoreTime.longValue();
            } else {
                Long sessionLastEventTime = sessionInfo.getSessionLastEventTime();
                longValue = 0 - (sessionLastEventTime != null ? sessionLastEventTime.longValue() : 0L);
            }
            if (longValue < 0) {
                INSTANCE.logClockSkewEvent();
                longValue = 0;
            }
            long sessionLength = sessionInfo.getSessionLength();
            if (sessionLength < 0) {
                INSTANCE.logClockSkewEvent();
                sessionLength = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(AppEventsConstants.EVENT_NAME_SESSION_INTERRUPTIONS, sessionInfo.getInterruptionCount());
            bundle.putString(AppEventsConstants.EVENT_NAME_TIME_BETWEEN_SESSIONS, String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(getQuantaIndex(longValue))}, 1)));
            SourceApplicationInfo sourceApplicationInfo = sessionInfo.getSourceApplicationInfo();
            if (sourceApplicationInfo == null || (str2 = sourceApplicationInfo.toString()) == null) {
                str2 = "Unclassified";
            }
            bundle.putString(AppEventsConstants.EVENT_PARAM_SOURCE_APPLICATION, str2);
            Long sessionLastEventTime2 = sessionInfo.getSessionLastEventTime();
            bundle.putLong(Constants.LOG_TIME_APP_EVENT_KEY, (sessionLastEventTime2 != null ? sessionLastEventTime2.longValue() : 0L) / 1000);
            InternalAppEventsLogger.Companion.createInstance(activityName, str, null).logEvent(AppEventsConstants.EVENT_NAME_DEACTIVATED_APP, sessionLength / 1000, bundle);
        } catch (Throwable th) {
            S1.a.a(SessionLogger.class, th);
        }
    }
}
