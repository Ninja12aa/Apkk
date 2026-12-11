package com.facebook.appevents.iap;

import D.RunnableC0092l0;
import N1.C0176q;
import N1.EnumC0174o;
import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.integrity.ProtectedModeManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;

/* loaded from: classes.dex */
public final class InAppPurchaseAutoLogger {
    public static final InAppPurchaseAutoLogger INSTANCE = new InAppPurchaseAutoLogger();
    private static final AtomicBoolean failedToCreateWrapper = new AtomicBoolean(false);

    private InAppPurchaseAutoLogger() {
    }

    private final void logPurchase(InAppPurchaseUtils.BillingClientVersion billingClientVersion, String str) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            boolean isFirstAppLaunchWithNewIAP = InAppPurchaseLoggerManager.getIsFirstAppLaunchWithNewIAP();
            if (isFirstAppLaunchWithNewIAP) {
                InAppPurchaseLoggerManager.migrateOldCacheHistory();
            }
            if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                InAppPurchaseBillingClientWrapperV2V4.Companion companion = InAppPurchaseBillingClientWrapperV2V4.Companion;
                InAppPurchaseLoggerManager.filterPurchaseLogging(companion.getIapPurchaseDetailsMap(), companion.getSkuDetailsMap(), false, str, billingClientVersion, isFirstAppLaunchWithNewIAP);
                InAppPurchaseLoggerManager.filterPurchaseLogging(companion.getSubsPurchaseDetailsMap(), companion.getSkuDetailsMap(), true, str, billingClientVersion, isFirstAppLaunchWithNewIAP);
                companion.getIapPurchaseDetailsMap().clear();
                companion.getSubsPurchaseDetailsMap().clear();
            } else {
                InAppPurchaseBillingClientWrapperV5V7.Companion companion2 = InAppPurchaseBillingClientWrapperV5V7.Companion;
                InAppPurchaseLoggerManager.filterPurchaseLogging(companion2.getIapPurchaseDetailsMap(), companion2.getProductDetailsMap(), false, str, billingClientVersion, isFirstAppLaunchWithNewIAP);
                InAppPurchaseLoggerManager.filterPurchaseLogging(companion2.getSubsPurchaseDetailsMap(), companion2.getProductDetailsMap(), true, str, billingClientVersion, isFirstAppLaunchWithNewIAP);
                companion2.getIapPurchaseDetailsMap().clear();
                companion2.getSubsPurchaseDetailsMap().clear();
            }
            if (isFirstAppLaunchWithNewIAP) {
                InAppPurchaseLoggerManager.setAppHasBeenLaunchedWithNewIAP();
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public static final synchronized void startIapLogging(Context context, InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        synchronized (InAppPurchaseAutoLogger.class) {
            if (S1.a.b(InAppPurchaseAutoLogger.class)) {
                return;
            }
            try {
                l.f(context, "context");
                l.f(billingClientVersion, "billingClientVersion");
                AtomicBoolean atomicBoolean = failedToCreateWrapper;
                if (atomicBoolean.get()) {
                    return;
                }
                u uVar = new u();
                InAppPurchaseUtils.BillingClientVersion billingClientVersion2 = InAppPurchaseUtils.BillingClientVersion.V2_V4;
                if (billingClientVersion == billingClientVersion2) {
                    uVar.f10558S = InAppPurchaseBillingClientWrapperV2V4.Companion.getOrCreateInstance(context);
                } else if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V5_V7) {
                    uVar.f10558S = InAppPurchaseBillingClientWrapperV5V7.Companion.getOrCreateInstance(context);
                }
                if (uVar.f10558S == null) {
                    atomicBoolean.set(true);
                    return;
                }
                if (!C0176q.b(EnumC0174o.AndroidIAPSubscriptionAutoLogging) || (ProtectedModeManager.isEnabled() && billingClientVersion != billingClientVersion2)) {
                    ((InAppPurchaseBillingClientWrapper) uVar.f10558S).queryPurchaseHistory(InAppPurchaseUtils.IAPProductType.INAPP, new a(billingClientVersion, context, 1));
                } else {
                    ((InAppPurchaseBillingClientWrapper) uVar.f10558S).queryPurchaseHistory(InAppPurchaseUtils.IAPProductType.INAPP, new RunnableC0092l0(uVar, billingClientVersion, context, 20));
                }
            } catch (Throwable th) {
                S1.a.a(InAppPurchaseAutoLogger.class, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$1(u billingClientWrapper, InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context) {
        if (S1.a.b(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            l.f(billingClientWrapper, "$billingClientWrapper");
            l.f(billingClientVersion, "$billingClientVersion");
            l.f(context, "$context");
            ((InAppPurchaseBillingClientWrapper) billingClientWrapper.f10558S).queryPurchaseHistory(InAppPurchaseUtils.IAPProductType.SUBS, new a(billingClientVersion, context, 0));
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseAutoLogger.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$1$lambda$0(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context) {
        if (S1.a.b(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            l.f(billingClientVersion, "$billingClientVersion");
            l.f(context, "$context");
            InAppPurchaseAutoLogger inAppPurchaseAutoLogger = INSTANCE;
            String packageName = context.getPackageName();
            l.e(packageName, "context.packageName");
            inAppPurchaseAutoLogger.logPurchase(billingClientVersion, packageName);
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseAutoLogger.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIapLogging$lambda$2(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context) {
        if (S1.a.b(InAppPurchaseAutoLogger.class)) {
            return;
        }
        try {
            l.f(billingClientVersion, "$billingClientVersion");
            l.f(context, "$context");
            InAppPurchaseAutoLogger inAppPurchaseAutoLogger = INSTANCE;
            String packageName = context.getPackageName();
            l.e(packageName, "context.packageName");
            inAppPurchaseAutoLogger.logPurchase(billingClientVersion, packageName);
        } catch (Throwable th) {
            S1.a.a(InAppPurchaseAutoLogger.class, th);
        }
    }

    public final AtomicBoolean getFailedToCreateWrapper() {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            return failedToCreateWrapper;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }
}
