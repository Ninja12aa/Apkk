package com.appsflyer.appsflyersdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.C1443e;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AFLogger;
import com.appsflyer.AFPurchaseDetails;
import com.appsflyer.AFPurchaseType;
import com.appsflyer.AppsFlyerConsent;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidationCallback;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.MediationNetwork;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.platform_extension.Plugin;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.appsflyer.share.CrossPromotionHelper;
import com.appsflyer.share.LinkGenerator;
import com.appsflyer.share.ShareInviteHelper;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.firebase.analytics.Constants;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppsflyerSdkPlugin implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware {
    private static DeepLinkResult cachedDeepLinkResult;
    private static Map<String, String> cachedOnAppOpenAttribution;
    private static String cachedOnAttributionFailure;
    private static String cachedOnConversionDataFail;
    private static Map<String, Object> cachedOnConversionDataSuccess;
    private static boolean saveCallbacks;
    private Activity activity;
    private final AppsFlyerConversionListener afConversionListener;
    private final DeepLinkListener afDeepLinkListener;
    private final MethodChannel.MethodCallHandler callbacksHandler;
    private Boolean gcdCallback;
    private Boolean isFacebookDeferredApplinksEnabled;
    private Boolean isSetDisableAdvertisingIdentifiersEnable;
    private Application mApplication;
    private MethodChannel mCallbackChannel;
    private Map<String, Map<String, Object>> mCallbacks;
    private Context mContext;
    private EventChannel mEventChannel;
    private MethodChannel mMethodChannel;
    private Boolean oaoaCallback;
    PluginRegistry.NewIntentListener onNewIntentListener;
    private Boolean udlCallback;
    final Handler uiThreadHandler = new Handler(Looper.getMainLooper());
    private Boolean validatePurchaseCallback;

    /* JADX INFO: renamed from: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin$5, reason: invalid class name */
    public class AnonymousClass5 implements AppsFlyerRequestListener {
        public AnonymousClass5() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$1(int i10, String str) {
            if (AppsflyerSdkPlugin.this.mMethodChannel == null) {
                Log.e("AppsFlyer_FlutterPlugin", "mMethodChannel is null, cannot invoke the callback - SDK failed to start: " + str);
            } else {
                HashMap map = new HashMap();
                map.put("errorCode", Integer.valueOf(i10));
                map.put("errorMessage", str);
                AppsflyerSdkPlugin.this.mMethodChannel.invokeMethod("onError", map);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0() {
            if (AppsflyerSdkPlugin.this.mMethodChannel != null) {
                AppsflyerSdkPlugin.this.mMethodChannel.invokeMethod("onSuccess", null);
            } else {
                Log.e("AppsFlyer_FlutterPlugin", "mMethodChannel is null, cannot invoke the callback - SDK started successfully but callback `onSuccess` failed");
            }
        }

        @Override // com.appsflyer.attribution.AppsFlyerRequestListener
        public void onError(final int i10, final String str) {
            AppsflyerSdkPlugin.this.uiThreadHandler.post(new Runnable() { // from class: com.appsflyer.appsflyersdk.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16858a.lambda$onError$1(i10, str);
                }
            });
        }

        @Override // com.appsflyer.attribution.AppsFlyerRequestListener
        public void onSuccess() {
            AppsflyerSdkPlugin.this.uiThreadHandler.post(new Runnable() { // from class: com.appsflyer.appsflyersdk.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16857a.lambda$onSuccess$0();
                }
            });
        }
    }

    public AppsflyerSdkPlugin() {
        Boolean bool = Boolean.FALSE;
        this.gcdCallback = bool;
        this.oaoaCallback = bool;
        this.udlCallback = bool;
        this.validatePurchaseCallback = bool;
        this.isFacebookDeferredApplinksEnabled = bool;
        this.isSetDisableAdvertisingIdentifiersEnable = bool;
        this.mCallbacks = new HashMap();
        this.onNewIntentListener = new PluginRegistry.NewIntentListener() { // from class: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin.1
            @Override // io.flutter.plugin.common.PluginRegistry.NewIntentListener
            public boolean onNewIntent(Intent intent) {
                if (AppsflyerSdkPlugin.this.activity != null) {
                    AppsflyerSdkPlugin.this.activity.setIntent(intent);
                }
                if (AppsflyerSdkPlugin.this.mApplication == null) {
                    return false;
                }
                AppsFlyerLib.getInstance().performOnDeepLinking(intent, AppsflyerSdkPlugin.this.mApplication);
                return false;
            }
        };
        this.afConversionListener = new AppsFlyerConversionListener() { // from class: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin.2
            @Override // com.appsflyer.AppsFlyerConversionListener
            public void onAppOpenAttribution(Map<String, String> map) {
                if (AppsflyerSdkPlugin.saveCallbacks) {
                    AppsflyerSdkPlugin.cachedOnAppOpenAttribution = map;
                } else if (AppsflyerSdkPlugin.this.oaoaCallback.booleanValue()) {
                    AppsflyerSdkPlugin.this.runOnUIThread(new JSONObject(AppsflyerSdkPlugin.this.replaceNullValues(map)), "onAppOpenAttribution", "success");
                }
            }

            @Override // com.appsflyer.AppsFlyerConversionListener
            public void onAttributionFailure(String str) {
                if (AppsflyerSdkPlugin.saveCallbacks) {
                    AppsflyerSdkPlugin.cachedOnAttributionFailure = str;
                } else if (AppsflyerSdkPlugin.this.oaoaCallback.booleanValue()) {
                    AppsflyerSdkPlugin.this.runOnUIThread(AppsflyerSdkPlugin.j(AppsflyerSdkPlugin.this, str), "onAppOpenAttribution", "failure");
                }
            }

            @Override // com.appsflyer.AppsFlyerConversionListener
            public void onConversionDataFail(String str) {
                if (AppsflyerSdkPlugin.saveCallbacks) {
                    AppsflyerSdkPlugin.cachedOnConversionDataFail = str;
                } else if (AppsflyerSdkPlugin.this.gcdCallback.booleanValue()) {
                    AppsflyerSdkPlugin.this.runOnUIThread(AppsflyerSdkPlugin.j(AppsflyerSdkPlugin.this, str), "onInstallConversionData", "failure");
                }
            }

            @Override // com.appsflyer.AppsFlyerConversionListener
            public void onConversionDataSuccess(Map<String, Object> map) {
                if (AppsflyerSdkPlugin.saveCallbacks) {
                    AppsflyerSdkPlugin.cachedOnConversionDataSuccess = map;
                } else if (AppsflyerSdkPlugin.this.gcdCallback.booleanValue()) {
                    AppsflyerSdkPlugin.this.runOnUIThread(new JSONObject(AppsflyerSdkPlugin.this.replaceNullValues(map)), "onInstallConversionData", "success");
                }
            }
        };
        this.afDeepLinkListener = new DeepLinkListener() { // from class: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin.3
            @Override // com.appsflyer.deeplink.DeepLinkListener
            public void onDeepLinking(DeepLinkResult deepLinkResult) {
                if (AppsflyerSdkPlugin.saveCallbacks) {
                    AppsflyerSdkPlugin.cachedDeepLinkResult = deepLinkResult;
                } else if (AppsflyerSdkPlugin.this.udlCallback.booleanValue()) {
                    AppsflyerSdkPlugin.this.runOnUIThread(deepLinkResult, "onDeepLinking", "success");
                }
            }
        };
        this.callbacksHandler = new MethodChannel.MethodCallHandler() { // from class: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin.4
            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                if ("startListening".equals(methodCall.method)) {
                    AppsflyerSdkPlugin.this.startListening(methodCall.arguments, result);
                } else {
                    result.notImplemented();
                }
            }
        };
    }

    private void addPushNotificationDeepLinkPath(MethodCall methodCall, MethodChannel.Result result) {
        Object obj = methodCall.arguments;
        if (obj != null) {
            ArrayList arrayList = (ArrayList) obj;
            AppsFlyerLib.getInstance().addPushNotificationDeepLinkPath((String[]) arrayList.toArray(new String[arrayList.size()]));
        }
        result.success(null);
    }

    private void anonymizeUser(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().anonymizeUser(((Boolean) methodCall.argument("shouldAnonymize")).booleanValue());
        result.success(null);
    }

    private JSONObject buildJsonResponse(Object obj, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", str);
            jSONObject.put("data", obj.toString());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }

    private void disableAppSetId(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().disableAppSetId();
        result.success(null);
    }

    private void enableFacebookDeferredApplinks(MethodCall methodCall, MethodChannel.Result result) {
        Boolean bool = (Boolean) methodCall.argument("isFacebookDeferredApplinksEnabled");
        bool.booleanValue();
        this.isFacebookDeferredApplinksEnabled = bool;
        if (bool.booleanValue()) {
            AppsFlyerLib.getInstance().enableFacebookDeferredApplinks(true);
        } else {
            AppsFlyerLib.getInstance().enableFacebookDeferredApplinks(false);
        }
        result.success(null);
    }

    private void enableTCFDataCollection(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().enableTCFDataCollection(((Boolean) methodCall.argument("shouldCollect")).booleanValue());
        result.success(null);
    }

    private void generateInviteLink(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument(AppsFlyerProperties.CHANNEL);
        String str2 = (String) methodCall.argument("customerID");
        String str3 = (String) methodCall.argument("campaign");
        String str4 = (String) methodCall.argument("referrerName");
        String str5 = (String) methodCall.argument("referrerImageUrl");
        String str6 = (String) methodCall.argument("baseDeeplink");
        String str7 = (String) methodCall.argument("brandDomain");
        Map<String, String> map = (Map) methodCall.argument("customParams");
        LinkGenerator linkGeneratorGenerateInviteUrl = ShareInviteHelper.generateInviteUrl(this.mContext);
        if (str != null && !str.equals("")) {
            linkGeneratorGenerateInviteUrl.setChannel(str);
        }
        if (str3 != null && !str3.equals("")) {
            linkGeneratorGenerateInviteUrl.setCampaign(str3);
        }
        if (str4 != null && !str4.equals("")) {
            linkGeneratorGenerateInviteUrl.setReferrerName(str4);
        }
        if (str5 != null && !str5.equals("")) {
            linkGeneratorGenerateInviteUrl.setReferrerImageURL(str5);
        }
        if (str2 != null && !str2.equals("")) {
            linkGeneratorGenerateInviteUrl.setReferrerCustomerId(str2);
        }
        if (str6 != null && !str6.equals("")) {
            linkGeneratorGenerateInviteUrl.setBaseDeeplink(str6);
        }
        if (str7 != null && !str7.equals("")) {
            linkGeneratorGenerateInviteUrl.setBrandDomain(str7);
        }
        if (map != null && !map.equals("")) {
            linkGeneratorGenerateInviteUrl.addParameters(map);
        }
        linkGeneratorGenerateInviteUrl.generateLink(this.mContext, new LinkGenerator.ResponseListener() { // from class: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin.6
            final JSONObject obj = new JSONObject();

            @Override // com.appsflyer.share.LinkGenerator.ResponseListener
            public void onResponse(String str8) {
                if (AppsflyerSdkPlugin.this.mCallbacks.containsKey("generateInviteLinkSuccess")) {
                    try {
                        this.obj.put("userInviteURL", str8);
                        AppsflyerSdkPlugin.this.runOnUIThread(this.obj, "generateInviteLinkSuccess", "success");
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
            }

            @Override // com.appsflyer.share.LinkGenerator.ResponseListener
            public void onResponseError(String str8) {
                if (AppsflyerSdkPlugin.this.mCallbacks.containsKey("generateInviteLinkFailure")) {
                    try {
                        this.obj.put("error", str8);
                        AppsflyerSdkPlugin.this.runOnUIThread(str8, "generateInviteLinkFailure", "failure");
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        });
        result.success(null);
    }

    @NonNull
    private AppsFlyerConsent getAppsFlyerConsentFromCall(MethodCall methodCall) {
        Map map = (Map) methodCall.arguments;
        return new AppsFlyerConsent((Boolean) map.get("isUserSubjectToGDPR"), (Boolean) map.get("consentForDataUsage"), (Boolean) map.get("consentForAdsPersonalization"), (Boolean) map.get("hasConsentForAdStorage"));
    }

    private void getAppsFlyerUID(MethodChannel.Result result) {
        result.success(AppsFlyerLib.getInstance().getAppsFlyerUID(this.mContext));
    }

    private void getHostName(MethodChannel.Result result) {
        result.success(AppsFlyerLib.getInstance().getHostName());
    }

    private void getHostPrefix(MethodChannel.Result result) {
        result.success(AppsFlyerLib.getInstance().getHostPrefix());
    }

    private void getOutOfStore(MethodChannel.Result result) {
        result.success(AppsFlyerLib.getInstance().getOutOfStore(this.mContext));
    }

    private void getSdkVersion(MethodChannel.Result result) {
        result.success(AppsFlyerLib.getInstance().getSdkVersion());
    }

    private void initSdk(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
        boolean zBooleanValue = ((Boolean) methodCall.argument("manualStart")).booleanValue();
        String str = (String) methodCall.argument("afDevKey");
        if (str == null || str.equals("")) {
            Log.e("AppsFlyer_FlutterPlugin", LogMessages.AF_DEV_KEY_IS_EMPTY);
            result.error("INIT_ERROR", LogMessages.AF_DEV_KEY_IS_EMPTY, null);
            return;
        }
        if (((Boolean) methodCall.argument("disableAdvertisingIdentifier")).booleanValue()) {
            appsFlyerLib.setDisableAdvertisingIdentifiers(true);
        }
        AppsFlyerConversionListener appsFlyerConversionListener = ((Boolean) methodCall.argument("GCD")).booleanValue() ? this.afConversionListener : null;
        if (((Boolean) methodCall.argument("UDL")).booleanValue()) {
            appsFlyerLib.subscribeForDeepLink(this.afDeepLinkListener);
        }
        if (((Boolean) methodCall.argument("isDebug")).booleanValue()) {
            appsFlyerLib.setLogLevel(AFLogger.LogLevel.DEBUG);
            appsFlyerLib.setDebugLog(true);
        } else {
            appsFlyerLib.setDebugLog(false);
        }
        appsFlyerLib.setPluginInfo(new PluginInfo(Plugin.FLUTTER, "6.18.1"));
        appsFlyerLib.init(str, appsFlyerConversionListener, this.mContext);
        String str2 = (String) methodCall.argument("appInviteOneLink");
        if (str2 != null) {
            appsFlyerLib.setAppInviteOneLink(str2);
        }
        if (!zBooleanValue) {
            appsFlyerLib.start(this.activity);
        }
        if (saveCallbacks) {
            saveCallbacks = false;
            sendCachedCallbacksToDart();
        }
        result.success("success");
    }

    public static /* bridge */ /* synthetic */ JSONObject j(AppsflyerSdkPlugin appsflyerSdkPlugin, String str) {
        return appsflyerSdkPlugin.buildJsonResponse(str, "failure");
    }

    private static Bundle jsonToBundle(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            bundle.putString(next, jSONObject.getString(next));
        }
        return bundle;
    }

    private void logAdRevenue(MethodCall methodCall, MethodChannel.Result result) {
        try {
            String str = (String) requireNonNullArgument(methodCall, "monetizationNetwork");
            String str2 = (String) requireNonNullArgument(methodCall, "currencyIso4217Code");
            double dDoubleValue = ((Double) requireNonNullArgument(methodCall, "revenue")).doubleValue();
            MediationNetwork mediationNetworkValueOf = MediationNetwork.valueOf(((String) requireNonNullArgument(methodCall, "mediationNetwork")).toUpperCase(Locale.ENGLISH));
            AppsFlyerLib.getInstance().logAdRevenue(new AFAdRevenueData(str, mediationNetworkValueOf, str2, dDoubleValue), (Map) methodCall.argument("additionalParameters"));
            result.success(Boolean.TRUE);
        } catch (IllegalArgumentException e10) {
            result.error("INVALID_ARGUMENT_PROVIDED", e10.getMessage(), null);
        } catch (Throwable th) {
            result.error("UNEXPECTED_ERROR", "[logAdRevenue]: An unexpected error occurred: " + th.getMessage(), null);
            Log.e("AppsFlyer_FlutterPlugin", "Unexpected exception occurred: [logAdRevenue]", th);
        }
    }

    private void logCrossPromotionAndOpenStore(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("appId");
        String str2 = (String) methodCall.argument("campaign");
        Map map = (Map) methodCall.argument("params");
        if (str != null && !str.equals("")) {
            CrossPromotionHelper.logAndOpenStore(this.mContext, str, str2, map);
        }
        result.success(null);
    }

    private void logCrossPromotionImpression(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("appId");
        String str2 = (String) methodCall.argument("campaign");
        Map map = (Map) methodCall.argument("data");
        if (str != null && !str.equals("")) {
            CrossPromotionHelper.logCrossPromoteImpression(this.mContext, str, str2, map);
        }
        result.success(null);
    }

    private void logEvent(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().logEvent(this.mContext, (String) methodCall.argument(Constants.EVENT_NAME), (Map) methodCall.argument("eventValues"));
        result.success(Boolean.TRUE);
    }

    private AFPurchaseType mapPurchaseType(String str) {
        str.getClass();
        if (str.equals("one_time_purchase")) {
            return AFPurchaseType.ONE_TIME_PURCHASE;
        }
        if (str.equals("subscription")) {
            return AFPurchaseType.SUBSCRIPTION;
        }
        return null;
    }

    private void onAttachedToEngine(Context context, BinaryMessenger binaryMessenger) {
        this.mContext = context;
        this.mEventChannel = new EventChannel(binaryMessenger, "af-events");
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "af-api");
        this.mMethodChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, "callbacks");
        this.mCallbackChannel = methodChannel2;
        methodChannel2.setMethodCallHandler(this.callbacksHandler);
    }

    private void performOnDeepLinking(MethodCall methodCall, MethodChannel.Result result) {
        Activity activity = this.activity;
        if (activity == null) {
            Log.d("AppsFlyer_FlutterPlugin", "performOnDeepLinking: activity is null!");
            result.error("NO_ACTIVITY", "The current activity is null", null);
            return;
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            AppsFlyerLib.getInstance().performOnDeepLinking(intent, this.mApplication);
            result.success(null);
        } else {
            Log.d("AppsFlyer_FlutterPlugin", "performOnDeepLinking: intent is null!");
            result.error("NO_INTENT", "The intent is null", null);
        }
    }

    private void registerValidatorListener() {
        AppsFlyerLib.getInstance().registerValidatorListener(this.mContext, new AppsFlyerInAppPurchaseValidatorListener() { // from class: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin.9
            @Override // com.appsflyer.AppsFlyerInAppPurchaseValidatorListener
            public void onValidateInApp() {
                if (AppsflyerSdkPlugin.this.validatePurchaseCallback.booleanValue()) {
                    AppsflyerSdkPlugin.this.runOnUIThread(new JSONObject(), "validatePurchase", "success");
                }
            }

            @Override // com.appsflyer.AppsFlyerInAppPurchaseValidatorListener
            public void onValidateInAppFailure(String str) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error", str);
                    if (AppsflyerSdkPlugin.this.validatePurchaseCallback.booleanValue()) {
                        AppsflyerSdkPlugin.this.runOnUIThread(jSONObject, "validatePurchase", "failure");
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> replaceNullValues(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Object> next = it.next();
            map2.put(next.getKey(), next.getValue() == null ? JSONObject.NULL : next.getValue());
            it.remove();
        }
        return map2;
    }

    private <T> T requireNonNullArgument(MethodCall methodCall, String str) {
        T t10 = (T) methodCall.argument(str);
        if (t10 != null) {
            return t10;
        }
        Log.e("AppsFlyer_FlutterPlugin", C1443e.o(new StringBuilder("Exception occurred when trying to: "), methodCall.method, "->", str, " must not be null"));
        throw new IllegalArgumentException(C1443e.o(new StringBuilder("["), methodCall.method, "]: ", str, " must not be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnUIThread(final Object obj, final String str, final String str2) {
        this.uiThreadHandler.post(new Runnable() { // from class: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin.7
            @Override // java.lang.Runnable
            public void run() {
                if (AppsflyerSdkPlugin.this.mCallbackChannel == null) {
                    Log.e("AppsFlyer_FlutterPlugin", "CallbackChannel is null, cannot invoke method: " + str);
                    return;
                }
                Log.d("AppsFlyer_FlutterPlugin", "Calling invokeMethod with: " + obj);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    if (str.equals("onDeepLinking")) {
                        DeepLinkResult deepLinkResult = (DeepLinkResult) obj;
                        jSONObject.put("deepLinkStatus", deepLinkResult.getStatus().toString());
                        if (deepLinkResult.getError() != null) {
                            jSONObject.put("deepLinkError", deepLinkResult.getError().toString());
                        }
                        if (deepLinkResult.getStatus() == DeepLinkResult.Status.FOUND) {
                            jSONObject.put("deepLinkObj", deepLinkResult.getDeepLink().getClickEvent());
                        }
                    } else {
                        jSONObject.put("status", str2);
                        jSONObject.put("data", obj.toString());
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                AppsflyerSdkPlugin.this.mCallbackChannel.invokeMethod("callListener", jSONObject.toString());
            }
        });
    }

    private void sendCachedCallbacksToDart() {
        DeepLinkResult deepLinkResult = cachedDeepLinkResult;
        if (deepLinkResult != null) {
            this.afDeepLinkListener.onDeepLinking(deepLinkResult);
            cachedDeepLinkResult = null;
        }
        Map<String, Object> map = cachedOnConversionDataSuccess;
        if (map != null) {
            this.afConversionListener.onConversionDataSuccess(map);
            cachedOnConversionDataSuccess = null;
        }
        Map<String, String> map2 = cachedOnAppOpenAttribution;
        if (map2 != null) {
            this.afConversionListener.onAppOpenAttribution(map2);
            cachedOnAppOpenAttribution = null;
        }
        String str = cachedOnAttributionFailure;
        if (str != null) {
            this.afConversionListener.onAttributionFailure(str);
            cachedOnAttributionFailure = null;
        }
        String str2 = cachedOnConversionDataFail;
        if (str2 != null) {
            this.afConversionListener.onConversionDataFail(str2);
            cachedOnConversionDataFail = null;
        }
    }

    private void sendPushNotificationData(MethodCall methodCall, MethodChannel.Result result) {
        String str;
        Map map = (Map) methodCall.arguments;
        if (map == null) {
            Log.d("AppsFlyer_FlutterPlugin", "Push payload is null");
            return;
        }
        try {
            Bundle bundleJsonToBundle = jsonToBundle(new JSONObject(map));
            Activity activity = this.activity;
            if (activity != null) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    intent.putExtras(bundleJsonToBundle);
                    this.activity.setIntent(intent);
                    AppsFlyerLib.getInstance().sendPushNotificationData(this.activity);
                    str = null;
                } else {
                    str = "The intent is null. Push payload has not been sent!";
                }
            } else {
                str = "The activity is null. Push payload has not been sent!";
            }
            if (str != null) {
                Log.d("AppsFlyer_FlutterPlugin", str);
            } else {
                result.success(null);
            }
        } catch (JSONException unused) {
            Log.d("AppsFlyer_FlutterPlugin", "Can't parse pushPayload to bundle");
        }
    }

    private void setAdditionalData(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setAdditionalData((HashMap) methodCall.argument("customData"));
        result.success(null);
    }

    private void setAndroidIdData(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setAndroidIdData((String) methodCall.argument("androidId"));
        result.success(null);
    }

    private void setAppInivteOneLinkID(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("oneLinkID");
        if (str == null || str.length() == 0) {
            result.success(null);
            return;
        }
        AppsFlyerLib.getInstance().setAppInviteOneLink(str);
        if (this.mCallbacks.containsKey("setAppInviteOneLinkIDCallback")) {
            runOnUIThread(buildJsonResponse("success", "success"), "setAppInviteOneLinkIDCallback", "success");
        }
    }

    private void setCollectAndroidId(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setCollectAndroidID(((Boolean) methodCall.argument("isCollect")).booleanValue());
        result.success(null);
    }

    private void setCollectIMEI(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setCollectIMEI(((Boolean) methodCall.argument("isCollect")).booleanValue());
        result.success(null);
    }

    private void setCurrencyCode(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setCurrencyCode((String) methodCall.argument(AppsFlyerProperties.CURRENCY_CODE));
        result.success(null);
    }

    private void setCustomerIdAndLogSession(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setCustomerIdAndLogSession((String) methodCall.argument("id"), this.mContext);
        result.success(null);
    }

    private void setCustomerUserId(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setCustomerUserId((String) methodCall.argument("id"));
        result.success(null);
    }

    private void setDisableAdvertisingIdentifiers(MethodCall methodCall, MethodChannel.Result result) {
        Boolean bool = (Boolean) methodCall.arguments;
        bool.booleanValue();
        this.isSetDisableAdvertisingIdentifiersEnable = bool;
        if (bool.booleanValue()) {
            AppsFlyerLib.getInstance().setDisableAdvertisingIdentifiers(true);
        } else {
            AppsFlyerLib.getInstance().setDisableAdvertisingIdentifiers(false);
        }
        result.success(null);
    }

    private void setDisableNetworkData(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setDisableNetworkData(((Boolean) methodCall.arguments).booleanValue());
        result.success(null);
    }

    private void setHost(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setHost((String) methodCall.argument("hostPrefix"), (String) methodCall.argument("hostName"));
    }

    private void setImeiData(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setImeiData((String) methodCall.argument("imei"));
        result.success(null);
    }

    private void setIsUpdate(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setIsUpdate(((Boolean) methodCall.argument("isUpdate")).booleanValue());
        result.success(null);
    }

    private void setMinTimeBetweenSessions(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setMinTimeBetweenSessions(((Integer) methodCall.argument("seconds")).intValue());
        result.success(null);
    }

    private void setOneLinkCustomDomain(MethodCall methodCall, MethodChannel.Result result) {
        ArrayList arrayList = (ArrayList) methodCall.arguments;
        AppsFlyerLib.getInstance().setOneLinkCustomDomain((String[]) arrayList.toArray(new String[arrayList.size()]));
        result.success(null);
    }

    private void setOutOfStore(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.arguments;
        if (str != null) {
            AppsFlyerLib.getInstance().setOutOfStore(str);
        }
        result.success(null);
    }

    private void setPartnerData(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("partnerId");
        HashMap map = (HashMap) methodCall.argument("partnersData");
        if (map != null) {
            AppsFlyerLib.getInstance().setPartnerData(str, map);
        }
        result.success(null);
    }

    private void setPushNotification(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().sendPushNotificationData(this.activity);
        result.success(null);
    }

    private void setResolveDeepLinkURLs(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setResolveDeepLinkURLs((String[]) ((ArrayList) methodCall.arguments).toArray(new String[0]));
        result.success(null);
    }

    private void setSharingFilter(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setSharingFilter(new String[0]);
        result.success(null);
    }

    private void setSharingFilterForAllPartners(MethodChannel.Result result) {
        AppsFlyerLib.getInstance().setSharingFilterForAllPartners();
        result.success(null);
    }

    private void setSharingFilterForPartners(MethodCall methodCall, MethodChannel.Result result) {
        Object obj = methodCall.arguments;
        if (obj != null) {
            ArrayList arrayList = (ArrayList) obj;
            AppsFlyerLib.getInstance().setSharingFilterForPartners((String[]) arrayList.toArray(new String[arrayList.size()]));
        }
        result.success(null);
    }

    private void setUserEmails(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerProperties.EmailsCryptType emailsCryptType;
        List list = (List) methodCall.argument("emails");
        int iIntValue = ((Integer) methodCall.argument("cryptType")).intValue();
        if (iIntValue == 0) {
            emailsCryptType = AppsFlyerProperties.EmailsCryptType.NONE;
        } else {
            if (iIntValue != 1) {
                throw new InvalidParameterException("You can use only NONE or SHA256 for EmailsCryptType on android");
            }
            emailsCryptType = AppsFlyerProperties.EmailsCryptType.SHA256;
        }
        if (list != null) {
            AppsFlyerLib.getInstance().setUserEmails(emailsCryptType, (String[]) list.toArray(new String[0]));
        }
        result.success(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startListening(Object obj, MethodChannel.Result result) {
        String str = (String) obj;
        if (str.equals("onInstallConversionData")) {
            this.gcdCallback = Boolean.TRUE;
        }
        if (str.equals("onAppOpenAttribution")) {
            this.oaoaCallback = Boolean.TRUE;
        }
        if (str.equals("onDeepLinking")) {
            this.udlCallback = Boolean.TRUE;
        }
        if (str.equals("validatePurchase")) {
            this.validatePurchaseCallback = Boolean.TRUE;
        }
        HashMap map = new HashMap();
        map.put("id", str);
        this.mCallbacks.put(str, map);
        result.success(null);
    }

    private void startSDK(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().start(this.activity);
        result.success(null);
    }

    private void startSDKwithHandler(MethodCall methodCall, MethodChannel.Result result) {
        try {
            AppsFlyerLib.getInstance().start(this.activity, null, new AnonymousClass5());
            result.success(null);
        } catch (Throwable th) {
            result.error("UNEXPECTED_ERROR", th.getMessage(), null);
        }
    }

    private void stop(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().stop(((Boolean) methodCall.argument("isStopped")).booleanValue(), this.mContext);
        result.success(null);
    }

    private void updateServerUninstallToken(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().updateServerUninstallToken(this.mContext, (String) methodCall.argument("token"));
        result.success(null);
    }

    private void validateAndLogInAppPurchase(MethodCall methodCall, MethodChannel.Result result) {
        registerValidatorListener();
        AppsFlyerLib.getInstance().validateAndLogInAppPurchase(this.mContext, (String) methodCall.argument("publicKey"), (String) methodCall.argument("signature"), (String) methodCall.argument("purchaseData"), (String) methodCall.argument("price"), (String) methodCall.argument("currency"), (Map) methodCall.argument("additionalParameters"));
        result.success(null);
    }

    private void validateAndLogInAppPurchaseV2(MethodCall methodCall, final MethodChannel.Result result) {
        try {
            Map map = (Map) methodCall.argument("purchaseDetails");
            Map<String, String> map2 = (Map) methodCall.argument("additionalParameters");
            if (map == null) {
                result.error("INVALID_ARGUMENTS", "Purchase details cannot be null", null);
                return;
            }
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            String str = (String) map.get("purchaseType");
            String str2 = (String) map.get("purchaseToken");
            String str3 = (String) map.get("productId");
            if (str != null && str2 != null && str3 != null) {
                AFPurchaseType aFPurchaseTypeMapPurchaseType = mapPurchaseType(str);
                if (aFPurchaseTypeMapPurchaseType == null) {
                    result.error("INVALID_PURCHASE_TYPE", "Invalid purchase type: " + str + ". Expected: 'subscription' or 'one_time_purchase'", null);
                    return;
                }
                AFPurchaseDetails aFPurchaseDetails = new AFPurchaseDetails(aFPurchaseTypeMapPurchaseType, str2, str3);
                Log.d("AppsFlyer_FlutterPlugin", "validateAndLogInAppPurchaseV2 called with " + map);
                AppsFlyerLib.getInstance().validateAndLogInAppPurchase(aFPurchaseDetails, map2, new AppsFlyerInAppPurchaseValidationCallback() { // from class: com.appsflyer.appsflyersdk.AppsflyerSdkPlugin.8
                    @Override // com.appsflyer.AppsFlyerInAppPurchaseValidationCallback
                    public void onInAppPurchaseValidationError(@NonNull Map<String, ?> map3) {
                        Log.d("AppsFlyer_FlutterPlugin", "Purchase validation V2 returned error");
                        String str4 = map3.containsKey("error_message") ? (String) map3.get("error_message") : "Purchase validation failed";
                        HashMap map4 = new HashMap();
                        for (Map.Entry<String, ?> entry : map3.entrySet()) {
                            map4.put(entry.getKey(), entry.getValue());
                        }
                        result.error("VALIDATION_ERROR", str4, map4);
                    }

                    @Override // com.appsflyer.AppsFlyerInAppPurchaseValidationCallback
                    public void onInAppPurchaseValidationFinished(@NonNull Map<String, ?> map3) {
                        Log.d("AppsFlyer_FlutterPlugin", "Purchase validation V2 response arrived");
                        HashMap map4 = new HashMap();
                        for (Map.Entry<String, ?> entry : map3.entrySet()) {
                            map4.put(entry.getKey(), entry.getValue());
                        }
                        result.success(map4);
                    }
                });
                return;
            }
            result.error("INVALID_ARGUMENTS", "Purchase details must contain purchaseType, purchaseToken, and productId", null);
        } catch (Exception e10) {
            Log.e("AppsFlyer_FlutterPlugin", "Error in validateAndLogInAppPurchaseV2: " + e10.getMessage(), e10);
            result.error("VALIDATION_ERROR", "Purchase validation failed: " + e10.getMessage(), null);
        }
    }

    private void waitForCustomerUserId(MethodCall methodCall, MethodChannel.Result result) {
        AppsFlyerLib.getInstance().waitForCustomerUserId(((Boolean) methodCall.argument("wait")).booleanValue());
        result.success(null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.activity = activityPluginBinding.getActivity();
        this.mApplication = activityPluginBinding.getActivity().getApplication();
        activityPluginBinding.addOnNewIntentListener(this.onNewIntentListener);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        onAttachedToEngine(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
        AppsFlyerPurchaseConnector.INSTANCE.onAttachedToEngine(flutterPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.activity = null;
        saveCallbacks = true;
        AppsFlyerLib.getInstance().unregisterConversionListener();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.mMethodChannel.setMethodCallHandler(null);
        this.mMethodChannel = null;
        this.mEventChannel.setStreamHandler(null);
        this.mEventChannel = null;
        AppsFlyerPurchaseConnector.INSTANCE.onDetachedFromEngine(flutterPluginBinding);
        this.mContext = null;
        this.mApplication = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (this.activity == null) {
            Log.d("AppsFlyer_FlutterPlugin", LogMessages.ACTIVITY_NOT_ATTACHED_TO_ENGINE);
            result.error("NO_ACTIVITY", "The current activity is null", null);
        }
        String str = methodCall.method;
        str.getClass();
        switch (str) {
            case "setAppInviteOneLinkID":
                setAppInivteOneLinkID(methodCall, result);
                break;
            case "validateAndLogInAppAndroidPurchase":
                validateAndLogInAppPurchase(methodCall, result);
                break;
            case "setSharingFilterForPartners":
                setSharingFilterForPartners(methodCall, result);
                break;
            case "setPushNotification":
                setPushNotification(methodCall, result);
                break;
            case "disableAppSetId":
                disableAppSetId(methodCall, result);
                break;
            case "getHostPrefix":
                getHostPrefix(result);
                break;
            case "setPartnerData":
                setPartnerData(methodCall, result);
                break;
            case "setOneLinkCustomDomain":
                setOneLinkCustomDomain(methodCall, result);
                break;
            case "getOutOfStore":
                getOutOfStore(result);
                break;
            case "enableFacebookDeferredApplinks":
                enableFacebookDeferredApplinks(methodCall, result);
                break;
            case "setCurrencyCode":
                setCurrencyCode(methodCall, result);
                break;
            case "sendPushNotificationData":
                sendPushNotificationData(methodCall, result);
                break;
            case "setCollectIMEI":
                setCollectIMEI(methodCall, result);
                break;
            case "logCrossPromotionAndOpenStore":
                logCrossPromotionAndOpenStore(methodCall, result);
                break;
            case "setOutOfStore":
                setOutOfStore(methodCall, result);
                break;
            case "setConsentData":
                setConsentData(methodCall, result);
                break;
            case "getSDKVersion":
                getSdkVersion(result);
                break;
            case "logAdRevenue":
                logAdRevenue(methodCall, result);
                break;
            case "logCrossPromotionImpression":
                logCrossPromotionImpression(methodCall, result);
                break;
            case "setDisableNetworkData":
                setDisableNetworkData(methodCall, result);
                break;
            case "stop":
                stop(methodCall, result);
                break;
            case "setDisableAdvertisingIdentifiers":
                setDisableAdvertisingIdentifiers(methodCall, result);
                break;
            case "setAndroidIdData":
                setAndroidIdData(methodCall, result);
                break;
            case "setSharingFilter":
                setSharingFilter(methodCall, result);
                break;
            case "anonymizeUser":
                anonymizeUser(methodCall, result);
                break;
            case "updateServerUninstallToken":
                updateServerUninstallToken(methodCall, result);
                break;
            case "setMinTimeBetweenSessions":
                setMinTimeBetweenSessions(methodCall, result);
                break;
            case "waitForCustomerUserId":
                waitForCustomerUserId(methodCall, result);
                break;
            case "setSharingFilterForAllPartners":
                setSharingFilterForAllPartners(result);
                break;
            case "setCustomerIdAndLogSession":
                setCustomerIdAndLogSession(methodCall, result);
                break;
            case "setCustomerUserId":
                setCustomerUserId(methodCall, result);
                break;
            case "setConsentDataV2":
                setConsentDataV2(methodCall, result);
                break;
            case "generateInviteLink":
                generateInviteLink(methodCall, result);
                break;
            case "enableTCFDataCollection":
                enableTCFDataCollection(methodCall, result);
                break;
            case "setResolveDeepLinkURLs":
                setResolveDeepLinkURLs(methodCall, result);
                break;
            case "setImeiData":
                setImeiData(methodCall, result);
                break;
            case "startSDK":
                startSDK(methodCall, result);
                break;
            case "performOnDeepLinking":
                performOnDeepLinking(methodCall, result);
                break;
            case "startSDKwithHandler":
                startSDKwithHandler(methodCall, result);
                break;
            case "setUserEmails":
                setUserEmails(methodCall, result);
                break;
            case "getHostName":
                getHostName(result);
                break;
            case "addPushNotificationDeepLinkPath":
                addPushNotificationDeepLinkPath(methodCall, result);
                break;
            case "setIsUpdate":
                setIsUpdate(methodCall, result);
                break;
            case "setCollectAndroidId":
                setCollectAndroidId(methodCall, result);
                break;
            case "initSdk":
                initSdk(methodCall, result);
                break;
            case "setHost":
                setHost(methodCall, result);
                break;
            case "logEvent":
                logEvent(methodCall, result);
                break;
            case "getAppsFlyerUID":
                getAppsFlyerUID(result);
                break;
            case "validateAndLogInAppPurchaseV2":
                validateAndLogInAppPurchaseV2(methodCall, result);
                break;
            case "setAdditionalData":
                setAdditionalData(methodCall, result);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        sendCachedCallbacksToDart();
        activityPluginBinding.addOnNewIntentListener(this.onNewIntentListener);
        this.activity = activityPluginBinding.getActivity();
    }

    @Deprecated
    public void setConsentData(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) ((Map) methodCall.arguments).get("consentData");
        boolean zBooleanValue = ((Boolean) map.get("isUserSubjectToGDPR")).booleanValue();
        Boolean bool = (Boolean) map.get("hasConsentForDataUsage");
        Boolean bool2 = (Boolean) map.get("hasConsentForAdsPersonalization");
        AppsFlyerLib.getInstance().setConsentData((!zBooleanValue || bool == null || bool2 == null) ? AppsFlyerConsent.forNonGDPRUser() : AppsFlyerConsent.forGDPRUser(bool.booleanValue(), bool2.booleanValue()));
        result.success(null);
    }

    public void setConsentDataV2(MethodCall methodCall, MethodChannel.Result result) {
        try {
            AppsFlyerLib.getInstance().setConsentData(getAppsFlyerConsentFromCall(methodCall));
            result.success(null);
        } catch (Exception e10) {
            Log.e("AppsFlyer_FlutterPlugin", LogMessages.ERROR_WHILE_SETTING_CONSENT + e10.getMessage(), e10);
            result.error("CONSENT_ERROR", LogMessages.ERROR_WHILE_SETTING_CONSENT + e10.getMessage(), null);
        }
    }
}
