package com.facebook.appevents;

import B.C0009c0;
import B.RunnableC0008c;
import F4.h;
import H1.C0144a;
import H1.K;
import H1.P;
import H1.RunnableC0146c;
import H1.q;
import H1.u;
import N1.A;
import N1.AbstractC0166g;
import N1.C0176q;
import N1.C0177s;
import N1.EnumC0174o;
import N1.w;
import N1.y;
import V.J;
import X2.H;
import a5.o;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.gps.ara.GpsAraTriggersManager;
import com.facebook.appevents.gps.pa.PACustomAudienceClient;
import com.facebook.appevents.iap.InAppPurchase;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.iap.InAppPurchaseDedupeConfig;
import com.facebook.appevents.iap.InAppPurchaseManager;
import com.facebook.appevents.integrity.BannedParamManager;
import com.facebook.appevents.integrity.BlocklistEventsManager;
import com.facebook.appevents.integrity.MACARuleMatchingManager;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.appevents.integrity.SensitiveParamsManager;
import com.facebook.appevents.integrity.StdParamsEnforcementManager;
import com.facebook.appevents.integrity.VVPManager;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import com.facebook.appevents.internal.AutomaticAnalyticsLogger;
import com.facebook.appevents.internal.Constants;
import com.facebook.appevents.ondeviceprocessing.OnDeviceProcessingManager;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1740a;

/* loaded from: classes.dex */
public final class AppEventsLoggerImpl {
    private static final String ACCOUNT_KIT_EVENT_NAME_PREFIX = "fb_ak";
    public static final String APP_EVENTS_KILLSWITCH = "app_events_killswitch";
    private static final String APP_EVENT_NAME_PUSH_OPENED = "fb_mobile_push_opened";
    private static final String APP_EVENT_PREFERENCES = "com.facebook.sdk.appEventPreferences";
    private static final String APP_EVENT_PUSH_PARAMETER_ACTION = "fb_push_action";
    private static final String APP_EVENT_PUSH_PARAMETER_CAMPAIGN = "fb_push_campaign";
    private static final int APP_SUPPORTS_ATTRIBUTION_ID_RECHECK_PERIOD_IN_SECONDS = 86400;
    public static final Companion Companion = new Companion(null);
    private static final String PUSH_PAYLOAD_CAMPAIGN_KEY = "campaign";
    private static final String PUSH_PAYLOAD_KEY = "fb_push_payload";
    private static final String TAG;
    private static volatile String anonymousAppDeviceGUID;
    private static ScheduledThreadPoolExecutor backgroundExecutor;
    private static AppEventsLogger.FlushBehavior flushBehaviorField;
    private static final y installReferrerCallback;
    private static boolean isActivateAppEventRequested;
    private static String pushNotificationsRegistrationIdField;
    private static final Object staticLock;
    private AccessTokenAppIdPair accessTokenAppId;
    private final String contextName;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void initializeLib$lambda$4(Context context, AppEventsLoggerImpl logger) {
            l.f(context, "$context");
            l.f(logger, "$logger");
            Bundle bundle = new Bundle();
            String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", InAppPurchaseConstants.CLASSNAME_BILLING_CLIENT, "com.android.vending.billing.IInAppBillingService"};
            String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
            int i5 = 0;
            for (int i6 = 0; i6 < 11; i6++) {
                String str = strArr[i6];
                String str2 = strArr2[i6];
                try {
                    Class.forName(str);
                    bundle.putInt(str2, 1);
                    i5 |= 1 << i6;
                } catch (ClassNotFoundException unused) {
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(AppEventsLoggerImpl.APP_EVENT_PREFERENCES, 0);
            if (sharedPreferences.getInt("kitsBitmask", 0) != i5) {
                sharedPreferences.edit().putInt("kitsBitmask", i5).apply();
                logger.logEventImplicitly("fb_sdk_initialize", null, bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void initializeTimersIfNeeded() {
            synchronized (AppEventsLoggerImpl.access$getStaticLock$cp()) {
                if (AppEventsLoggerImpl.access$getBackgroundExecutor$cp() != null) {
                    return;
                }
                AppEventsLoggerImpl.access$setBackgroundExecutor$cp(new ScheduledThreadPoolExecutor(1));
                RunnableC0146c runnableC0146c = new RunnableC0146c(11);
                ScheduledThreadPoolExecutor access$getBackgroundExecutor$cp = AppEventsLoggerImpl.access$getBackgroundExecutor$cp();
                if (access$getBackgroundExecutor$cp == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                access$getBackgroundExecutor$cp.scheduleAtFixedRate(runnableC0146c, 0L, 86400L, TimeUnit.SECONDS);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void initializeTimersIfNeeded$lambda$6() {
            HashSet hashSet = new HashSet();
            Iterator<AccessTokenAppIdPair> it = AppEventQueue.getKeySet().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getApplicationId());
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                w.k((String) it2.next(), true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logEvent(AppEvent appEvent, AccessTokenAppIdPair accessTokenAppIdPair) {
            AppEventQueue.add(accessTokenAppIdPair, appEvent);
            if (C0176q.b(EnumC0174o.OnDevicePostInstallEventProcessing) && OnDeviceProcessingManager.isOnDeviceProcessingEnabled()) {
                OnDeviceProcessingManager.sendCustomEventAsync(accessTokenAppIdPair.getApplicationId(), appEvent);
            }
            if (C0176q.b(EnumC0174o.GPSARATriggers)) {
                GpsAraTriggersManager.INSTANCE.registerTriggerAsync(accessTokenAppIdPair.getApplicationId(), appEvent);
            }
            if (C0176q.b(EnumC0174o.GPSPACAProcessing)) {
                PACustomAudienceClient.INSTANCE.joinCustomAudience(accessTokenAppIdPair.getApplicationId(), appEvent);
            }
            if (appEvent.getIsImplicit() || AppEventsLoggerImpl.access$isActivateAppEventRequested$cp()) {
                return;
            }
            if (l.a(appEvent.getName(), AppEventsConstants.EVENT_NAME_ACTIVATED_APP)) {
                AppEventsLoggerImpl.access$setActivateAppEventRequested$cp(true);
            } else {
                L3.a aVar = A.f2570c;
                L3.a.q(K.f1863U, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void notifyDeveloperError(String str) {
            L3.a aVar = A.f2570c;
            L3.a.q(K.f1864V, "AppEvents", str);
        }

        private final String readInstallReferrerFromPrefs() {
            return H1.w.a().getSharedPreferences(AppEventsLoggerImpl.APP_EVENT_PREFERENCES, 0).getString("install_referrer", null);
        }

        public final void activateApp(Application application, String str) {
            l.f(application, "application");
            if (!H1.w.f2000o.get()) {
                throw new q("The Facebook sdk must be initialized before calling activateApp");
            }
            AnalyticsUserIDStore.initStore();
            UserDataStore.initStore();
            if (str == null) {
                str = H1.w.b();
            }
            if (!S1.a.b(H1.w.class)) {
                try {
                    Context applicationContext = application.getApplicationContext();
                    if (applicationContext != null) {
                        if (!C0177s.b(AppEventsLoggerImpl.APP_EVENTS_KILLSWITCH, H1.w.b(), false)) {
                            H1.w.c().execute(new RunnableC0008c(17, applicationContext, str));
                        }
                        if (C0176q.b(EnumC0174o.OnDeviceEventProcessing) && OnDeviceProcessingManager.isOnDeviceProcessingEnabled()) {
                            OnDeviceProcessingManager.sendInstallEventAsync(str, "com.facebook.sdk.attributionTracking");
                        }
                    }
                } catch (Throwable th) {
                    S1.a.a(H1.w.class, th);
                }
            }
            ActivityLifecycleTracker.startTracking(application, str);
            if (C0176q.b(EnumC0174o.GPSPACAProcessing)) {
                PACustomAudienceClient.INSTANCE.joinCustomAudience(str, "fb_mobile_app_install");
            }
            if (C0176q.b(EnumC0174o.GPSARATriggers)) {
                GpsAraTriggersManager.INSTANCE.registerTriggerAsync(str, new AppEvent("unknown", "MOBILE_INSTALL_EVENT", null, null, false, ActivityLifecycleTracker.isInBackground(), ActivityLifecycleTracker.getCurrentSessionGuid(), null));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final F4.h addImplicitPurchaseParameters(android.os.Bundle r14, com.facebook.appevents.OperationalData r15, boolean r16) {
            /*
                r13 = this;
                boolean r0 = com.facebook.appevents.internal.AutomaticAnalyticsLogger.isImplicitPurchaseLoggingEnabled()
                java.lang.String r1 = "0"
                java.lang.String r2 = "1"
                if (r0 == 0) goto Lc
                r6 = r2
                goto Ld
            Lc:
                r6 = r1
            Ld:
                com.facebook.appevents.OperationalData$Companion r7 = com.facebook.appevents.OperationalData.Companion
                com.facebook.appevents.OperationalDataEnum r8 = com.facebook.appevents.OperationalDataEnum.IAPParameters
                java.lang.String r5 = "is_implicit_purchase_logging_enabled"
                r3 = r7
                r4 = r8
                r7 = r14
                r8 = r15
                F4.h r0 = r3.addParameterAndReturn(r4, r5, r6, r7, r8)
                r8 = r4
                java.lang.String r4 = "fb_iap_product_id"
                java.lang.Object r4 = r3.getParameter(r8, r4, r14, r15)
                boolean r5 = r4 instanceof java.lang.String
                r6 = 0
                if (r5 == 0) goto L2b
                java.lang.String r4 = (java.lang.String) r4
                r10 = r4
                goto L2c
            L2b:
                r10 = r6
            L2c:
                if (r16 != 0) goto L56
                if (r14 == 0) goto L36
                java.lang.String r4 = "fb_content_id"
                java.lang.String r6 = r14.getString(r4)
            L36:
                if (r6 != 0) goto L56
                if (r10 == 0) goto L56
                java.lang.String r9 = "fb_content_id"
                r11 = r14
                r12 = r15
                r7 = r3
                F4.h r14 = r7.addParameterAndReturn(r8, r9, r10, r11, r12)
                java.lang.Object r0 = r14.f1646S
                r11 = r0
                android.os.Bundle r11 = (android.os.Bundle) r11
                java.lang.Object r14 = r14.f1647T
                r12 = r14
                com.facebook.appevents.OperationalData r12 = (com.facebook.appevents.OperationalData) r12
                java.lang.String r9 = "android_dynamic_ads_content_id"
                java.lang.String r10 = "client_manual"
                F4.h r0 = r7.addParameterAndReturn(r8, r9, r10, r11, r12)
                goto L57
            L56:
                r7 = r3
            L57:
                java.lang.Object r14 = r0.f1646S
                r11 = r14
                android.os.Bundle r11 = (android.os.Bundle) r11
                java.lang.Object r14 = r0.f1647T
                r12 = r14
                com.facebook.appevents.OperationalData r12 = (com.facebook.appevents.OperationalData) r12
                boolean r14 = H1.P.c()
                if (r14 == 0) goto L69
                r10 = r2
                goto L6a
            L69:
                r10 = r1
            L6a:
                java.lang.String r9 = "is_autolog_app_events_enabled"
                F4.h r14 = r7.addParameterAndReturn(r8, r9, r10, r11, r12)
                java.lang.Object r0 = r14.f1646S
                android.os.Bundle r0 = (android.os.Bundle) r0
                java.lang.Object r14 = r14.f1647T
                com.facebook.appevents.OperationalData r14 = (com.facebook.appevents.OperationalData) r14
                F4.h r1 = new F4.h
                r1.<init>(r0, r14)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.AppEventsLoggerImpl.Companion.addImplicitPurchaseParameters(android.os.Bundle, com.facebook.appevents.OperationalData, boolean):F4.h");
        }

        public final void augmentWebView(WebView webView, Context context) {
            l.f(webView, "webView");
            String RELEASE = Build.VERSION.RELEASE;
            l.e(RELEASE, "RELEASE");
            String[] strArr = (String[]) o.m(RELEASE, new String[]{"."}, 0, 6).toArray(new String[0]);
            int parseInt = strArr.length == 0 ? 0 : Integer.parseInt(strArr[0]);
            int parseInt2 = strArr.length > 1 ? Integer.parseInt(strArr[1]) : 0;
            if (parseInt >= 4 && (parseInt != 4 || parseInt2 > 1)) {
                webView.addJavascriptInterface(new FacebookSDKJSInterface(context), "fbmq_".concat(H1.w.b()));
            } else {
                L3.a aVar = A.f2570c;
                L3.a.q(K.f1864V, AppEventsLoggerImpl.access$getTAG$cp(), "augmentWebView is only available for Android SDK version >= 17 on devices running Android >= 4.2");
            }
        }

        public final void eagerFlush() {
            if (getFlushBehavior() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) {
                AppEventQueue.flush(FlushReason.EAGER_FLUSHING_EVENT);
            }
        }

        public final void functionDEPRECATED(String extraMsg) {
            l.f(extraMsg, "extraMsg");
            Log.w(AppEventsLoggerImpl.access$getTAG$cp(), "This function is deprecated. ".concat(extraMsg));
        }

        public final Executor getAnalyticsExecutor() {
            if (AppEventsLoggerImpl.access$getBackgroundExecutor$cp() == null) {
                initializeTimersIfNeeded();
            }
            ScheduledThreadPoolExecutor access$getBackgroundExecutor$cp = AppEventsLoggerImpl.access$getBackgroundExecutor$cp();
            if (access$getBackgroundExecutor$cp != null) {
                return access$getBackgroundExecutor$cp;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final String getAnonymousAppDeviceGUID(Context context) {
            l.f(context, "context");
            if (AppEventsLoggerImpl.access$getAnonymousAppDeviceGUID$cp() == null) {
                synchronized (AppEventsLoggerImpl.access$getStaticLock$cp()) {
                    if (AppEventsLoggerImpl.access$getAnonymousAppDeviceGUID$cp() == null) {
                        AppEventsLoggerImpl.access$setAnonymousAppDeviceGUID$cp(context.getSharedPreferences(AppEventsLoggerImpl.APP_EVENT_PREFERENCES, 0).getString("anonymousAppDeviceGUID", null));
                        if (AppEventsLoggerImpl.access$getAnonymousAppDeviceGUID$cp() == null) {
                            AppEventsLoggerImpl.access$setAnonymousAppDeviceGUID$cp("XZ" + UUID.randomUUID());
                            context.getSharedPreferences(AppEventsLoggerImpl.APP_EVENT_PREFERENCES, 0).edit().putString("anonymousAppDeviceGUID", AppEventsLoggerImpl.access$getAnonymousAppDeviceGUID$cp()).apply();
                        }
                    }
                }
            }
            String access$getAnonymousAppDeviceGUID$cp = AppEventsLoggerImpl.access$getAnonymousAppDeviceGUID$cp();
            if (access$getAnonymousAppDeviceGUID$cp != null) {
                return access$getAnonymousAppDeviceGUID$cp;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final AppEventsLogger.FlushBehavior getFlushBehavior() {
            AppEventsLogger.FlushBehavior access$getFlushBehaviorField$cp;
            synchronized (AppEventsLoggerImpl.access$getStaticLock$cp()) {
                access$getFlushBehaviorField$cp = AppEventsLoggerImpl.access$getFlushBehaviorField$cp();
            }
            return access$getFlushBehaviorField$cp;
        }

        public final String getInstallReferrer() {
            y callback = AppEventsLoggerImpl.access$getInstallReferrerCallback$cp();
            l.f(callback, "callback");
            if (!H1.w.a().getSharedPreferences(AppEventsLoggerImpl.APP_EVENT_PREFERENCES, 0).getBoolean("is_referrer_updated", false)) {
                C1740a c1740a = new C1740a(H1.w.a());
                try {
                    c1740a.c(new C0009c0(c1740a, callback, (CountDownLatch) null));
                } catch (Exception unused) {
                }
            }
            return readInstallReferrerFromPrefs();
        }

        public final String getInstallReferrerBlocking() {
            y callback = AppEventsLoggerImpl.access$getInstallReferrerCallback$cp();
            l.f(callback, "callback");
            if (!H1.w.a().getSharedPreferences(AppEventsLoggerImpl.APP_EVENT_PREFERENCES, 0).getBoolean("is_referrer_updated", false)) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                C1740a c1740a = new C1740a(H1.w.a());
                try {
                    c1740a.c(new C0009c0(c1740a, callback, countDownLatch));
                } catch (Exception unused) {
                    countDownLatch.countDown();
                }
                try {
                    countDownLatch.await(5L, TimeUnit.SECONDS);
                } catch (InterruptedException unused2) {
                }
            }
            return readInstallReferrerFromPrefs();
        }

        public final String getPushNotificationsRegistrationId() {
            String access$getPushNotificationsRegistrationIdField$cp;
            synchronized (AppEventsLoggerImpl.access$getStaticLock$cp()) {
                access$getPushNotificationsRegistrationIdField$cp = AppEventsLoggerImpl.access$getPushNotificationsRegistrationIdField$cp();
            }
            return access$getPushNotificationsRegistrationIdField$cp;
        }

        public final void initializeLib(Context context, String str) {
            l.f(context, "context");
            H1.w wVar = H1.w.f1987a;
            if (P.c()) {
                AppEventsLoggerImpl appEventsLoggerImpl = new AppEventsLoggerImpl(context, str, (C0144a) null);
                ScheduledThreadPoolExecutor access$getBackgroundExecutor$cp = AppEventsLoggerImpl.access$getBackgroundExecutor$cp();
                if (access$getBackgroundExecutor$cp == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                access$getBackgroundExecutor$cp.execute(new J(21, context, appEventsLoggerImpl));
            }
        }

        public final void onContextStop() {
            AppEventQueue.persistToDisk();
        }

        public final void setFlushBehavior(AppEventsLogger.FlushBehavior flushBehavior) {
            l.f(flushBehavior, "flushBehavior");
            synchronized (AppEventsLoggerImpl.access$getStaticLock$cp()) {
                AppEventsLoggerImpl.access$setFlushBehaviorField$cp(flushBehavior);
            }
        }

        public final void setInstallReferrer(String str) {
            SharedPreferences sharedPreferences = H1.w.a().getSharedPreferences(AppEventsLoggerImpl.APP_EVENT_PREFERENCES, 0);
            if (str != null) {
                sharedPreferences.edit().putString("install_referrer", str).apply();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0025 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0034 A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000d, B:11:0x0019, B:19:0x0034, B:21:0x0050, B:28:0x002c), top: B:3:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x002a A[ADDED_TO_REGION] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void setPushNotificationsRegistrationId(java.lang.String r7) {
            /*
                r6 = this;
                java.lang.Object r0 = com.facebook.appevents.AppEventsLoggerImpl.access$getStaticLock$cp()
                monitor-enter(r0)
                java.lang.String r1 = com.facebook.appevents.AppEventsLoggerImpl.access$getPushNotificationsRegistrationIdField$cp()     // Catch: java.lang.Throwable -> L54
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L16
                int r4 = r1.length()     // Catch: java.lang.Throwable -> L54
                if (r4 != 0) goto L14
                goto L16
            L14:
                r4 = r3
                goto L17
            L16:
                r4 = r2
            L17:
                if (r7 == 0) goto L22
                int r5 = r7.length()     // Catch: java.lang.Throwable -> L54
                if (r5 != 0) goto L20
                goto L22
            L20:
                r5 = r3
                goto L23
            L22:
                r5 = r2
            L23:
                if (r4 == 0) goto L28
                if (r5 == 0) goto L28
                goto L32
            L28:
                if (r4 != 0) goto L31
                if (r5 != 0) goto L31
                boolean r2 = kotlin.jvm.internal.l.a(r1, r7)     // Catch: java.lang.Throwable -> L54
                goto L32
            L31:
                r2 = r3
            L32:
                if (r2 != 0) goto L56
                com.facebook.appevents.AppEventsLoggerImpl.access$setPushNotificationsRegistrationIdField$cp(r7)     // Catch: java.lang.Throwable -> L54
                com.facebook.appevents.AppEventsLoggerImpl r7 = new com.facebook.appevents.AppEventsLoggerImpl     // Catch: java.lang.Throwable -> L54
                android.content.Context r1 = H1.w.a()     // Catch: java.lang.Throwable -> L54
                r2 = 0
                r7.<init>(r1, r2, r2)     // Catch: java.lang.Throwable -> L54
                java.lang.String r1 = "fb_mobile_obtain_push_token"
                r7.logEvent(r1)     // Catch: java.lang.Throwable -> L54
                com.facebook.appevents.AppEventsLoggerImpl$Companion r1 = com.facebook.appevents.AppEventsLoggerImpl.Companion     // Catch: java.lang.Throwable -> L54
                com.facebook.appevents.AppEventsLogger$FlushBehavior r1 = r1.getFlushBehavior()     // Catch: java.lang.Throwable -> L54
                com.facebook.appevents.AppEventsLogger$FlushBehavior r2 = com.facebook.appevents.AppEventsLogger.FlushBehavior.EXPLICIT_ONLY     // Catch: java.lang.Throwable -> L54
                if (r1 == r2) goto L56
                r7.flush()     // Catch: java.lang.Throwable -> L54
                goto L56
            L54:
                r7 = move-exception
                goto L58
            L56:
                monitor-exit(r0)
                return
            L58:
                monitor-exit(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.AppEventsLoggerImpl.Companion.setPushNotificationsRegistrationId(java.lang.String):void");
        }

        private Companion() {
        }
    }

    static {
        String canonicalName = AppEventsLoggerImpl.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        TAG = canonicalName;
        flushBehaviorField = AppEventsLogger.FlushBehavior.AUTO;
        staticLock = new Object();
        installReferrerCallback = new u(11);
    }

    public AppEventsLoggerImpl(String activityName, String str, C0144a c0144a) {
        l.f(activityName, "activityName");
        AbstractC0166g.o();
        this.contextName = activityName;
        if (c0144a == null) {
            Date date = C0144a.f1892d0;
            c0144a = H.b();
        }
        if (c0144a == null || new Date().after(c0144a.f1895S) || !(str == null || str.equals(c0144a.f1902Z))) {
            if (str == null) {
                H1.w.a();
                str = H1.w.b();
            }
            this.accessTokenAppId = new AccessTokenAppIdPair(null, str);
        } else {
            this.accessTokenAppId = new AccessTokenAppIdPair(c0144a);
        }
        Companion.initializeTimersIfNeeded();
    }

    public static final /* synthetic */ String access$getAnonymousAppDeviceGUID$cp() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return anonymousAppDeviceGUID;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor access$getBackgroundExecutor$cp() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return backgroundExecutor;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final /* synthetic */ AppEventsLogger.FlushBehavior access$getFlushBehaviorField$cp() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return flushBehaviorField;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final /* synthetic */ y access$getInstallReferrerCallback$cp() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return installReferrerCallback;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final /* synthetic */ String access$getPushNotificationsRegistrationIdField$cp() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return pushNotificationsRegistrationIdField;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final /* synthetic */ Object access$getStaticLock$cp() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return staticLock;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final /* synthetic */ boolean access$isActivateAppEventRequested$cp() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return false;
        }
        try {
            return isActivateAppEventRequested;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return false;
        }
    }

    public static final /* synthetic */ void access$setActivateAppEventRequested$cp(boolean z2) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            isActivateAppEventRequested = z2;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final /* synthetic */ void access$setAnonymousAppDeviceGUID$cp(String str) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            anonymousAppDeviceGUID = str;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final /* synthetic */ void access$setBackgroundExecutor$cp(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            backgroundExecutor = scheduledThreadPoolExecutor;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final /* synthetic */ void access$setFlushBehaviorField$cp(AppEventsLogger.FlushBehavior flushBehavior) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            flushBehaviorField = flushBehavior;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final /* synthetic */ void access$setPushNotificationsRegistrationIdField$cp(String str) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            pushNotificationsRegistrationIdField = str;
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final void activateApp(Application application, String str) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.activateApp(application, str);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final h addImplicitPurchaseParameters(Bundle bundle, OperationalData operationalData, boolean z2) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return Companion.addImplicitPurchaseParameters(bundle, operationalData, z2);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final void augmentWebView(WebView webView, Context context) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.augmentWebView(webView, context);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final void functionDEPRECATED(String str) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.functionDEPRECATED(str);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final Executor getAnalyticsExecutor() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return Companion.getAnalyticsExecutor();
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final String getAnonymousAppDeviceGUID(Context context) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return Companion.getAnonymousAppDeviceGUID(context);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final AppEventsLogger.FlushBehavior getFlushBehavior() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return Companion.getFlushBehavior();
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final String getInstallReferrer() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return Companion.getInstallReferrer();
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final String getInstallReferrerBlocking() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return Companion.getInstallReferrerBlocking();
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final String getPushNotificationsRegistrationId() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return null;
        }
        try {
            return Companion.getPushNotificationsRegistrationId();
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
            return null;
        }
    }

    public static final void initializeLib(Context context, String str) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.initializeLib(context, str);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installReferrerCallback$lambda$0(String str) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.setInstallReferrer(str);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static /* synthetic */ void logEvent$default(AppEventsLoggerImpl appEventsLoggerImpl, String str, Bundle bundle, int i5, Object obj) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        if ((i5 & 2) != 0) {
            bundle = null;
        }
        try {
            appEventsLoggerImpl.logEvent(str, bundle);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static /* synthetic */ void logEventImplicitly$default(AppEventsLoggerImpl appEventsLoggerImpl, String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, OperationalData operationalData, int i5, Object obj) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        if ((i5 & 16) != 0) {
            operationalData = null;
        }
        try {
            appEventsLoggerImpl.logEventImplicitly(str, bigDecimal, currency, bundle, operationalData);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static /* synthetic */ void logPurchase$default(AppEventsLoggerImpl appEventsLoggerImpl, BigDecimal bigDecimal, Currency currency, Bundle bundle, int i5, Object obj) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        if ((i5 & 4) != 0) {
            bundle = null;
        }
        try {
            appEventsLoggerImpl.logPurchase(bigDecimal, currency, bundle);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static /* synthetic */ void logPurchaseImplicitly$default(AppEventsLoggerImpl appEventsLoggerImpl, BigDecimal bigDecimal, Currency currency, Bundle bundle, OperationalData operationalData, int i5, Object obj) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        if ((i5 & 8) != 0) {
            operationalData = null;
        }
        try {
            appEventsLoggerImpl.logPurchaseImplicitly(bigDecimal, currency, bundle, operationalData);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final void onContextStop() {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.onContextStop();
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final void setFlushBehavior(AppEventsLogger.FlushBehavior flushBehavior) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.setFlushBehavior(flushBehavior);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final void setInstallReferrer(String str) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.setInstallReferrer(str);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static final void setPushNotificationsRegistrationId(String str) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        try {
            Companion.setPushNotificationsRegistrationId(str);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public final void flush() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            AppEventQueue.flush(FlushReason.EXPLICIT);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final String getApplicationId() {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            return this.accessTokenAppId.getApplicationId();
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public final boolean isValidForAccessToken(C0144a accessToken) {
        if (S1.a.b(this)) {
            return false;
        }
        try {
            l.f(accessToken, "accessToken");
            return l.a(this.accessTokenAppId, new AccessTokenAppIdPair(accessToken));
        } catch (Throwable th) {
            S1.a.a(this, th);
            return false;
        }
    }

    public final void logEvent(String str) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            logEvent(str, (Bundle) null);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void logEventFromSE(String str, String str2) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", AppEventsConstants.EVENT_PARAM_VALUE_YES);
            bundle.putString("_button_text", str2);
            logEvent(str, bundle);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void logEventImplicitly(String str, Double d4, Bundle bundle) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            try {
                logEvent$default(this, str, d4, bundle, true, ActivityLifecycleTracker.getCurrentSessionGuid(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                S1.a.a(this, th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void logProductItem(String str, AppEventsLogger.ProductAvailability productAvailability, AppEventsLogger.ProductCondition productCondition, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Currency currency, String str6, String str7, String str8, Bundle bundle) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (str == null) {
                Companion.notifyDeveloperError("itemID cannot be null");
                return;
            }
            if (productAvailability == null) {
                Companion.notifyDeveloperError("availability cannot be null");
                return;
            }
            if (productCondition == null) {
                Companion.notifyDeveloperError("condition cannot be null");
                return;
            }
            if (str2 == null) {
                Companion.notifyDeveloperError("description cannot be null");
                return;
            }
            if (str3 == null) {
                Companion.notifyDeveloperError("imageLink cannot be null");
                return;
            }
            if (str4 == null) {
                Companion.notifyDeveloperError("link cannot be null");
                return;
            }
            if (str5 == null) {
                Companion.notifyDeveloperError("title cannot be null");
                return;
            }
            if (bigDecimal == null) {
                Companion.notifyDeveloperError("priceAmount cannot be null");
                return;
            }
            if (currency == null) {
                Companion.notifyDeveloperError("currency cannot be null");
                return;
            }
            if (str6 == null && str7 == null && str8 == null) {
                Companion.notifyDeveloperError("Either gtin, mpn or brand is required");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_ITEM_ID, str);
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_AVAILABILITY, productAvailability.name());
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_CONDITION, productCondition.name());
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_DESCRIPTION, str2);
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_IMAGE_LINK, str3);
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_LINK, str4);
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_TITLE, str5);
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_PRICE_AMOUNT, bigDecimal.setScale(3, RoundingMode.HALF_UP).toString());
            bundle.putString(Constants.EVENT_PARAM_PRODUCT_PRICE_CURRENCY, currency.getCurrencyCode());
            if (str6 != null) {
                bundle.putString(Constants.EVENT_PARAM_PRODUCT_GTIN, str6);
            }
            if (str7 != null) {
                bundle.putString(Constants.EVENT_PARAM_PRODUCT_MPN, str7);
            }
            if (str8 != null) {
                bundle.putString(Constants.EVENT_PARAM_PRODUCT_BRAND, str8);
            }
            logEvent(AppEventsConstants.EVENT_NAME_PRODUCT_CATALOG_UPDATE, bundle);
            Companion.eagerFlush();
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void logPurchase(BigDecimal bigDecimal, Currency currency) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            logPurchase(bigDecimal, currency, null);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void logPurchaseImplicitly(BigDecimal bigDecimal, Currency currency, Bundle bundle, OperationalData operationalData) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            logPurchase(bigDecimal, currency, bundle, true, operationalData);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void logPushNotificationOpen(Bundle payload, String str) {
        String str2;
        String string;
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(payload, "payload");
            try {
                string = payload.getString(PUSH_PAYLOAD_KEY);
            } catch (JSONException unused) {
                str2 = null;
            }
            if (N1.K.y(string)) {
                return;
            }
            str2 = new JSONObject(string).getString("campaign");
            if (str2 == null) {
                L3.a aVar = A.f2570c;
                L3.a.q(K.f1864V, TAG, "Malformed payload specified for logging a push notification open.");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(APP_EVENT_PUSH_PARAMETER_CAMPAIGN, str2);
            if (str != null) {
                bundle.putString(APP_EVENT_PUSH_PARAMETER_ACTION, str);
            }
            logEvent(APP_EVENT_NAME_PUSH_OPENED, bundle);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void logSdkEvent(String eventName, Double d4, Bundle bundle) {
        Throwable th;
        if (!S1.a.b(this)) {
            try {
                l.f(eventName, "eventName");
                if (!o.o(eventName, ACCOUNT_KIT_EVENT_NAME_PREFIX)) {
                    try {
                        Log.e(TAG, "logSdkEvent is deprecated and only supports account kit for legacy, please use logEvent instead");
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        S1.a.a(this, th);
                    }
                }
                H1.w wVar = H1.w.f1987a;
                if (P.c()) {
                    try {
                        logEvent$default(this, eventName, d4, bundle, true, ActivityLifecycleTracker.getCurrentSessionGuid(), null, 32, null);
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        S1.a.a(this, th);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static /* synthetic */ void logEvent$default(AppEventsLoggerImpl appEventsLoggerImpl, String str, Double d4, Bundle bundle, boolean z2, UUID uuid, OperationalData operationalData, int i5, Object obj) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        if ((i5 & 32) != 0) {
            operationalData = null;
        }
        try {
            appEventsLoggerImpl.logEvent(str, d4, bundle, z2, uuid, operationalData);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public static /* synthetic */ void logPurchase$default(AppEventsLoggerImpl appEventsLoggerImpl, BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z2, OperationalData operationalData, int i5, Object obj) {
        if (S1.a.b(AppEventsLoggerImpl.class)) {
            return;
        }
        if ((i5 & 16) != 0) {
            operationalData = null;
        }
        try {
            appEventsLoggerImpl.logPurchase(bigDecimal, currency, bundle, z2, operationalData);
        } catch (Throwable th) {
            S1.a.a(AppEventsLoggerImpl.class, th);
        }
    }

    public final void logEvent(String str, Bundle bundle) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            try {
                logEvent$default(this, str, null, bundle, false, ActivityLifecycleTracker.getCurrentSessionGuid(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                S1.a.a(this, th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void logEventImplicitly(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, OperationalData operationalData) {
        Throwable th;
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (bigDecimal != null && currency != null) {
                if (bundle == null) {
                    try {
                        bundle = new Bundle();
                    } catch (Throwable th2) {
                        th = th2;
                        S1.a.a(this, th);
                        return;
                    }
                }
                Bundle bundle2 = bundle;
                try {
                    bundle2.putString(AppEventsConstants.EVENT_PARAM_CURRENCY, currency.getCurrencyCode());
                    logEvent(str, Double.valueOf(bigDecimal.doubleValue()), bundle2, true, ActivityLifecycleTracker.getCurrentSessionGuid(), operationalData);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    S1.a.a(this, th);
                    return;
                }
            }
            H1.w wVar = H1.w.f1987a;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void logPurchase(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            logPurchase$default(this, bigDecimal, currency, bundle, false, null, 16, null);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void logEvent(String str, double d4) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            logEvent(str, d4, null);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void logPurchase(BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z2, OperationalData operationalData) {
        Throwable th;
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                Companion.notifyDeveloperError("purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                Companion.notifyDeveloperError("currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString(AppEventsConstants.EVENT_PARAM_CURRENCY, currency.getCurrencyCode());
                try {
                    logEvent(AppEventsConstants.EVENT_NAME_PURCHASED, Double.valueOf(bigDecimal.doubleValue()), bundle2, z2, ActivityLifecycleTracker.getCurrentSessionGuid(), operationalData);
                    Companion.eagerFlush();
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    S1.a.a(this, th);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void logEvent(String str, double d4, Bundle bundle) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            try {
                logEvent$default(this, str, Double.valueOf(d4), bundle, false, ActivityLifecycleTracker.getCurrentSessionGuid(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                S1.a.a(this, th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void logEvent(String str, Double d4, Bundle bundle, boolean z2, UUID uuid, OperationalData operationalData) {
        Bundle bundle2 = bundle;
        OperationalData operationalData2 = operationalData;
        if (S1.a.b(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            if (!z2 && AutomaticAnalyticsLogger.isImplicitPurchaseLoggingEnabled() && (str.equals(AppEventsConstants.EVENT_NAME_PURCHASED) || str.equals(AppEventsConstants.EVENT_NAME_SUBSCRIBE) || str.equals(AppEventsConstants.EVENT_NAME_START_TRIAL))) {
                Log.w(TAG, "You are logging purchase events while auto-logging of in-app purchase is enabled in the SDK. Make sure you don't log duplicate events");
                if ((C0176q.b(EnumC0174o.AndroidManualImplicitPurchaseDedupe) && str.equals(AppEventsConstants.EVENT_NAME_PURCHASED)) || (C0176q.b(EnumC0174o.AndroidManualImplicitSubsDedupe) && (str.equals(AppEventsConstants.EVENT_NAME_SUBSCRIBE) || str.equals(AppEventsConstants.EVENT_NAME_START_TRIAL)))) {
                    InAppPurchaseDedupeConfig inAppPurchaseDedupeConfig = InAppPurchaseDedupeConfig.INSTANCE;
                    Double valueOfManualEvent = inAppPurchaseDedupeConfig.getValueOfManualEvent(d4, bundle2);
                    Currency currencyOfManualEvent = inAppPurchaseDedupeConfig.getCurrencyOfManualEvent(bundle2);
                    if (valueOfManualEvent != null && currencyOfManualEvent != null) {
                        h addDedupeParameters = inAppPurchaseDedupeConfig.addDedupeParameters(InAppPurchaseManager.performDedupe(G4.l.e(new InAppPurchase(str, valueOfManualEvent.doubleValue(), currencyOfManualEvent)), System.currentTimeMillis(), false, G4.l.e(new h(bundle2, operationalData2))), bundle2, operationalData2);
                        Bundle bundle3 = (Bundle) addDedupeParameters.f1646S;
                        operationalData2 = (OperationalData) addDedupeParameters.f1647T;
                        bundle2 = bundle3;
                    }
                }
            }
            boolean b2 = C0177s.b(APP_EVENTS_KILLSWITCH, H1.w.b(), false);
            K k6 = K.f1863U;
            if (b2) {
                L3.a aVar = A.f2570c;
                L3.a.r(k6, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            if (BlocklistEventsManager.isInBlocklist(str)) {
                return;
            }
            Companion companion = Companion;
            h addImplicitPurchaseParameters = companion.addImplicitPurchaseParameters(bundle2, operationalData2, z2);
            Bundle bundle4 = (Bundle) addImplicitPurchaseParameters.f1646S;
            OperationalData operationalData3 = (OperationalData) addImplicitPurchaseParameters.f1647T;
            try {
                if (!ProtectedModeManager.INSTANCE.protectedModeIsApplied(bundle4)) {
                    SensitiveParamsManager.processFilterSensitiveParams(bundle4, str);
                }
                BannedParamManager.processFilterBannedParams(bundle4);
                MACARuleMatchingManager.processParameters(bundle4, str);
                StdParamsEnforcementManager.processFilterParamSchemaBlocking(bundle4);
                ProtectedModeManager.processParametersForProtectedMode(bundle4);
                VVPManager.processParametersForVVP(str, bundle4);
                companion.logEvent(new AppEvent(this.contextName, str, d4, bundle4, z2, ActivityLifecycleTracker.isInBackground(), uuid, operationalData3), this.accessTokenAppId);
            } catch (q e6) {
                L3.a aVar2 = A.f2570c;
                L3.a.r(k6, "AppEvents", "Invalid app event: %s", e6.toString());
            } catch (JSONException e7) {
                L3.a aVar3 = A.f2570c;
                L3.a.r(k6, "AppEvents", "JSON encoding for app event failed: '%s'", e7.toString());
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public AppEventsLoggerImpl(Context context, String str, C0144a c0144a) {
        this(N1.K.k(context), str, c0144a);
    }
}
