package com.facebook.appevents.internal;

import F4.h;
import G4.v;
import java.util.Map;

/* loaded from: classes.dex */
public final class AppEventsLoggerUtility {
    public static final AppEventsLoggerUtility INSTANCE = new AppEventsLoggerUtility();
    private static final Map<GraphAPIActivityType, String> API_ACTIVITY_TYPE_TO_STRING = v.b(new h(GraphAPIActivityType.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), new h(GraphAPIActivityType.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS"));

    public enum GraphAPIActivityType {
        MOBILE_INSTALL_EVENT,
        CUSTOM_APP_EVENTS
    }

    private AppEventsLoggerUtility() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|1|(1:3)|4|(1:6)|7|(4:77|78|79|(2:81|(2:83|(15:85|(3:11|(1:13)(1:15)|14)|(10:17|(2:19|(1:26)(2:23|(1:25)))|27|(2:29|(2:31|(1:38)(2:35|(1:37)))(1:39))|40|(1:42)|43|(2:45|(1:47))|48|(1:50))|51|(1:53)(1:76)|(1:55)|56|(1:58)|(1:60)|61|62|63|(3:65|(2:68|66)|69)|70|71)(2:86|87)))(2:88|89))|9|(0)|(0)|51|(0)(0)|(0)|56|(0)|(0)|61|62|63|(0)|70|71) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x013a, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x013b, code lost:
    
        r7 = N1.A.f2570c;
        L3.a.r(H1.K.f1863U, "AppEvents", "Fetching extended device info parameters failed: '%s'", r6.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject getJSONObjectForGraphAPICall(com.facebook.appevents.internal.AppEventsLoggerUtility.GraphAPIActivityType r6, N1.C0162c r7, java.lang.String r8, boolean r9, android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.internal.AppEventsLoggerUtility.getJSONObjectForGraphAPICall(com.facebook.appevents.internal.AppEventsLoggerUtility$GraphAPIActivityType, N1.c, java.lang.String, boolean, android.content.Context):org.json.JSONObject");
    }
}
