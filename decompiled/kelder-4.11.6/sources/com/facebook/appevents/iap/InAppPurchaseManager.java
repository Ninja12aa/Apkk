package com.facebook.appevents.iap;

import F4.h;
import H1.w;
import N1.C0176q;
import N1.EnumC0174o;
import a5.o;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.facebook.appevents.OperationalData;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.internal.AutomaticAnalyticsLogger;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class InAppPurchaseManager {
    private static final String GOOGLE_BILLINGCLIENT_VERSION = "com.google.android.play.billingclient.version";
    private static String specificBillingLibraryVersion;
    public static final InAppPurchaseManager INSTANCE = new InAppPurchaseManager();
    private static final ConcurrentHashMap<InAppPurchase, List<h>> timesOfManualPurchases = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<InAppPurchase, List<h>> timesOfImplicitPurchases = new ConcurrentHashMap<>();
    private static final AtomicBoolean enabled = new AtomicBoolean(false);

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InAppPurchaseUtils.BillingClientVersion.values().length];
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.V2_V4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InAppPurchaseUtils.BillingClientVersion.V5_V7.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private InAppPurchaseManager() {
    }

    public static final void enableAutoLogging() {
        if (S1.a.b(InAppPurchaseManager.class)) {
            return;
        }
        try {
            if (!AutomaticAnalyticsLogger.isImplicitPurchaseLoggingEnabled()) {
                InAppPurchaseLoggerManager.updateLatestPossiblePurchaseTime();
            } else {
                enabled.set(true);
                startTracking();
            }
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseManager.class, th);
        }
    }

    private final InAppPurchaseUtils.BillingClientVersion getBillingClientVersion() {
        try {
            if (S1.a.b(this)) {
                return null;
            }
            try {
                Context a3 = w.a();
                ApplicationInfo applicationInfo = a3.getPackageManager().getApplicationInfo(a3.getPackageName(), 128);
                l.e(applicationInfo, "context.packageManager.g…TA_DATA\n                )");
                String string = applicationInfo.metaData.getString(GOOGLE_BILLINGCLIENT_VERSION);
                if (string == null) {
                    return InAppPurchaseUtils.BillingClientVersion.NONE;
                }
                List m6 = o.m(string, new String[]{"."}, 3, 2);
                if (string.length() == 0) {
                    return InAppPurchaseUtils.BillingClientVersion.V5_V7;
                }
                setSpecificBillingLibraryVersion("GPBL.".concat(string));
                Integer q2 = o.q((String) m6.get(0));
                if (q2 == null) {
                    return InAppPurchaseUtils.BillingClientVersion.V5_V7;
                }
                int intValue = q2.intValue();
                return intValue == 1 ? InAppPurchaseUtils.BillingClientVersion.V1 : intValue < 5 ? InAppPurchaseUtils.BillingClientVersion.V2_V4 : InAppPurchaseUtils.BillingClientVersion.V5_V7;
            } catch (Exception unused) {
                return InAppPurchaseUtils.BillingClientVersion.V5_V7;
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public static /* synthetic */ String getDedupeParameter$default(InAppPurchaseManager inAppPurchaseManager, Bundle bundle, OperationalData operationalData, Bundle bundle2, OperationalData operationalData2, boolean z2, boolean z6, int i5, Object obj) {
        if (S1.a.b(InAppPurchaseManager.class)) {
            return null;
        }
        try {
            return inAppPurchaseManager.getDedupeParameter(bundle, operationalData, bundle2, operationalData2, z2, (i5 & 32) != 0 ? false : z6);
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseManager.class, th);
            return null;
        }
    }

    public static final String getSpecificBillingLibraryVersion() {
        if (S1.a.b(InAppPurchaseManager.class)) {
            return null;
        }
        try {
            return specificBillingLibraryVersion;
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseManager.class, th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:22:0x0069, B:24:0x007c, B:26:0x0092, B:29:0x009a, B:30:0x00a3, B:32:0x00a9, B:36:0x00d8, B:39:0x00e0, B:43:0x00fc, B:55:0x0119, B:56:0x011e, B:59:0x012e, B:61:0x0135, B:62:0x0140, B:66:0x0159, B:68:0x0161, B:69:0x0169, B:71:0x0171, B:73:0x01b0, B:77:0x0187, B:79:0x018f, B:80:0x0197, B:82:0x019f, B:88:0x0088, B:97:0x01bf, B:98:0x01c5, B:100:0x01cb, B:102:0x01d3, B:105:0x01eb, B:106:0x01f0, B:108:0x01f6, B:112:0x0212, B:125:0x021a, B:131:0x0220, B:128:0x0228, B:115:0x0230, B:122:0x0236, B:118:0x023e, B:137:0x01de), top: B:21:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019f A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:22:0x0069, B:24:0x007c, B:26:0x0092, B:29:0x009a, B:30:0x00a3, B:32:0x00a9, B:36:0x00d8, B:39:0x00e0, B:43:0x00fc, B:55:0x0119, B:56:0x011e, B:59:0x012e, B:61:0x0135, B:62:0x0140, B:66:0x0159, B:68:0x0161, B:69:0x0169, B:71:0x0171, B:73:0x01b0, B:77:0x0187, B:79:0x018f, B:80:0x0197, B:82:0x019f, B:88:0x0088, B:97:0x01bf, B:98:0x01c5, B:100:0x01cb, B:102:0x01d3, B:105:0x01eb, B:106:0x01f0, B:108:0x01f6, B:112:0x0212, B:125:0x021a, B:131:0x0220, B:128:0x0228, B:115:0x0230, B:122:0x0236, B:118:0x023e, B:137:0x01de), top: B:21:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized android.os.Bundle performDedupe(java.util.List<com.facebook.appevents.iap.InAppPurchase> r25, long r26, boolean r28, java.util.List<F4.h> r29) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseManager.performDedupe(java.util.List, long, boolean, java.util.List):android.os.Bundle");
    }

    private static final void setSpecificBillingLibraryVersion(String str) {
        if (S1.a.b(InAppPurchaseManager.class)) {
            return;
        }
        try {
            specificBillingLibraryVersion = str;
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseManager.class, th);
        }
    }

    public static final void startTracking() {
        if (S1.a.b(InAppPurchaseManager.class)) {
            return;
        }
        try {
            if (enabled.get()) {
                InAppPurchaseUtils.BillingClientVersion billingClientVersion = INSTANCE.getBillingClientVersion();
                int i5 = WhenMappings.$EnumSwitchMapping$0[billingClientVersion.ordinal()];
                if (i5 == 2) {
                    InAppPurchaseActivityLifecycleTracker.startIapLogging(InAppPurchaseUtils.BillingClientVersion.V1);
                    return;
                }
                if (i5 != 3) {
                    if (i5 == 4 && C0176q.b(EnumC0174o.IapLoggingLib5To7)) {
                        InAppPurchaseAutoLogger.startIapLogging(w.a(), billingClientVersion);
                        return;
                    }
                    return;
                }
                if (C0176q.b(EnumC0174o.IapLoggingLib2)) {
                    InAppPurchaseAutoLogger.startIapLogging(w.a(), billingClientVersion);
                } else {
                    InAppPurchaseActivityLifecycleTracker.startIapLogging(InAppPurchaseUtils.BillingClientVersion.V2_V4);
                }
            }
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseManager.class, th);
        }
    }

    public final String getDedupeParameter(Bundle bundle, OperationalData operationalData, Bundle bundle2, OperationalData operationalData2, boolean z2, boolean z6) {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            List<h> testDedupeParameters = z6 ? InAppPurchaseDedupeConfig.INSTANCE.getTestDedupeParameters(z2) : InAppPurchaseDedupeConfig.INSTANCE.getDedupeParameters(z2);
            if (testDedupeParameters == null) {
                return null;
            }
            for (h hVar : testDedupeParameters) {
                Object parameter = OperationalData.Companion.getParameter(OperationalDataEnum.IAPParameters, (String) hVar.f1646S, bundle, operationalData);
                String str = parameter instanceof String ? (String) parameter : null;
                if (str != null && str.length() != 0) {
                    for (String str2 : (List) hVar.f1647T) {
                        Object parameter2 = OperationalData.Companion.getParameter(OperationalDataEnum.IAPParameters, str2, bundle2, operationalData2);
                        String str3 = parameter2 instanceof String ? (String) parameter2 : null;
                        if (str3 != null && str3.length() != 0 && l.a(str3, str)) {
                            return z2 ? (String) hVar.f1646S : str2;
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }
}
