package t4;

import G4.j;
import G4.t;
import H1.O;
import H1.P;
import H1.w;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.UserDataStore;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Currency;
import java.util.Map;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: S, reason: collision with root package name */
    public MethodChannel f11838S;

    /* renamed from: T, reason: collision with root package name */
    public AppEventsLogger f11839T;

    /* renamed from: U, reason: collision with root package name */
    public String f11840U;

    /* renamed from: V, reason: collision with root package name */
    public Application f11841V;

    public static Bundle a(Map map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            String str = (String) entry.getKey();
            if (value != null) {
                if (value instanceof String) {
                    bundle.putString(str, (String) value);
                } else if (value instanceof Integer) {
                    bundle.putInt(str, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    bundle.putLong(str, ((Number) value).longValue());
                } else if (value instanceof Double) {
                    bundle.putDouble(str, ((Number) value).doubleValue());
                } else if (value instanceof Boolean) {
                    bundle.putBoolean(str, ((Boolean) value).booleanValue());
                } else {
                    boolean z2 = value instanceof Map;
                    if (!z2) {
                        throw new IllegalArgumentException("Unsupported value type: " + v.a(value.getClass()));
                    }
                    Bundle a3 = a(z2 ? (Map) value : null);
                    if (a3 != null) {
                        bundle.putBundle(str, a3);
                    }
                }
            }
        }
        return bundle;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        l.f(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter.oddbit.id/facebook_app_events");
        this.f11838S = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = flutterPluginBinding.getApplicationContext().getApplicationContext();
        this.f11841V = applicationContext instanceof Application ? (Application) applicationContext : null;
        AppEventsLogger.Companion companion = AppEventsLogger.Companion;
        Context applicationContext2 = flutterPluginBinding.getApplicationContext();
        l.e(applicationContext2, "getApplicationContext(...)");
        this.f11839T = companion.newLogger(applicationContext2);
        Context applicationContext3 = flutterPluginBinding.getApplicationContext();
        l.e(applicationContext3, "getApplicationContext(...)");
        this.f11840U = companion.getAnonymousAppDeviceGUID(applicationContext3);
        w.j("v24.0");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        l.f(binding, "binding");
        this.f11841V = null;
        MethodChannel methodChannel = this.f11838S;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        } else {
            l.k("channel");
            throw null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        l.f(call, "call");
        l.f(result, "result");
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -2129152299:
                    if (str.equals("getApplicationId")) {
                        AppEventsLogger appEventsLogger = this.f11839T;
                        if (appEventsLogger != null) {
                            result.success(appEventsLogger.getApplicationId());
                            return;
                        } else {
                            l.k("appEventsLogger");
                            throw null;
                        }
                    }
                    break;
                case -1529535789:
                    if (str.equals("clearUserID")) {
                        AppEventsLogger.Companion.clearUserID();
                        result.success(null);
                        return;
                    }
                    break;
                case -1146936274:
                    if (str.equals("activateApp")) {
                        Application application = this.f11841V;
                        if (application == null) {
                            result.error("missing_application", "could not activate app: Android application is missing", null);
                            return;
                        }
                        Object argument = call.argument("applicationId");
                        AppEventsLogger.Companion.activateApp(application, argument instanceof String ? (String) argument : null);
                        result.success(null);
                        return;
                    }
                    break;
                case -1005195390:
                    if (str.equals("clearUserData")) {
                        AppEventsLogger.Companion.clearUserData();
                        result.success(null);
                        return;
                    }
                    break;
                case -811628443:
                    if (str.equals("logPurchase")) {
                        Double d4 = (Double) call.argument("amount");
                        BigDecimal bigDecimal = d4 != null ? new BigDecimal(String.valueOf(d4.doubleValue())) : null;
                        String str2 = (String) call.argument(FirebaseAnalytics.Param.CURRENCY);
                        if (bigDecimal == null || str2 == null) {
                            result.error("INVALID_ARGUMENT", "Amount and currency are required", null);
                            return;
                        }
                        Currency currency = Currency.getInstance(str2);
                        Bundle a3 = a((Map) call.argument(Constants.PARAMETERS));
                        if (a3 == null) {
                            a3 = new Bundle();
                        }
                        AppEventsLogger appEventsLogger2 = this.f11839T;
                        if (appEventsLogger2 == null) {
                            l.k("appEventsLogger");
                            throw null;
                        }
                        appEventsLogger2.logPurchase(bigDecimal, currency, a3);
                        result.success(null);
                        return;
                    }
                    break;
                case -375431886:
                    if (str.equals("getAnonymousId")) {
                        String str3 = this.f11840U;
                        if (str3 != null) {
                            result.success(str3);
                            return;
                        } else {
                            l.k("anonymousId");
                            throw null;
                        }
                    }
                    break;
                case 97532676:
                    if (str.equals("flush")) {
                        AppEventsLogger appEventsLogger3 = this.f11839T;
                        if (appEventsLogger3 == null) {
                            l.k("appEventsLogger");
                            throw null;
                        }
                        appEventsLogger3.flush();
                        result.success(null);
                        return;
                    }
                    break;
                case 162121866:
                    if (str.equals("setGraphApiVersion")) {
                        Object obj = call.arguments;
                        String str4 = obj instanceof String ? (String) obj : null;
                        if (str4 == null) {
                            result.error("INVALID_ARGUMENT", "Graph API version string is required", null);
                            return;
                        } else {
                            w.j(str4);
                            result.success(null);
                            return;
                        }
                    }
                    break;
                case 645367080:
                    if (str.equals("setUserID")) {
                        Object obj2 = call.arguments;
                        String str5 = obj2 instanceof String ? (String) obj2 : null;
                        if (str5 == null) {
                            result.error("INVALID_ARGUMENT", "User ID is required", null);
                            return;
                        } else {
                            AppEventsLogger.Companion.setUserID(str5);
                            result.success(null);
                            return;
                        }
                    }
                    break;
                case 792787386:
                    if (str.equals("setAutoLogAppEventsEnabled")) {
                        Object obj3 = call.arguments;
                        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                        r10 = bool != null ? bool.booleanValue() : false;
                        w wVar = w.f1987a;
                        P p6 = P.f1883a;
                        if (!S1.a.b(P.class)) {
                            try {
                                O o6 = P.f1887e;
                                o6.f1881c = Boolean.valueOf(r10);
                                o6.f1882d = System.currentTimeMillis();
                                boolean z2 = P.f1884b.get();
                                P p7 = P.f1883a;
                                if (z2) {
                                    p7.m(o6);
                                } else {
                                    p7.e();
                                }
                            } catch (Throwable th) {
                                S1.a.a(P.class, th);
                            }
                        }
                        if (r10) {
                            ActivityLifecycleTracker.startTracking((Application) w.a(), w.b());
                        }
                        result.success(null);
                        return;
                    }
                    break;
                case 1413464691:
                    if (str.equals("logPushNotificationOpen")) {
                        String str6 = (String) call.argument("action");
                        Bundle a6 = a((Map) call.argument("payload"));
                        if (a6 == null) {
                            result.error("INVALID_ARGUMENT", "Payload is required", null);
                            return;
                        }
                        if (str6 != null) {
                            AppEventsLogger appEventsLogger4 = this.f11839T;
                            if (appEventsLogger4 == null) {
                                l.k("appEventsLogger");
                                throw null;
                            }
                            appEventsLogger4.logPushNotificationOpen(a6, str6);
                        } else {
                            AppEventsLogger appEventsLogger5 = this.f11839T;
                            if (appEventsLogger5 == null) {
                                l.k("appEventsLogger");
                                throw null;
                            }
                            appEventsLogger5.logPushNotificationOpen(a6);
                        }
                        result.success(null);
                        return;
                    }
                    break;
                case 1722355863:
                    if (str.equals("setUserData")) {
                        Object obj4 = call.arguments;
                        Map map = obj4 instanceof Map ? (Map) obj4 : null;
                        if (map == null) {
                            map = t.f1730S;
                        }
                        Bundle a7 = a(map);
                        AppEventsLogger.Companion.setUserData(a7 != null ? a7.getString("email") : null, a7 != null ? a7.getString("firstName") : null, a7 != null ? a7.getString("lastName") : null, a7 != null ? a7.getString("phone") : null, a7 != null ? a7.getString("dateOfBirth") : null, a7 != null ? a7.getString("gender") : null, a7 != null ? a7.getString("city") : null, a7 != null ? a7.getString(RemoteConfigConstants.ResponseFieldKey.STATE) : null, a7 != null ? a7.getString("zip") : null, a7 != null ? a7.getString(UserDataStore.COUNTRY) : null);
                        result.success(null);
                        return;
                    }
                    break;
                case 1817723455:
                    if (str.equals("setDataProcessingOptions")) {
                        ArrayList arrayList = (ArrayList) call.argument("options");
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        Integer num = (Integer) call.argument(UserDataStore.COUNTRY);
                        int intValue = num != null ? num.intValue() : 0;
                        Integer num2 = (Integer) call.argument(RemoteConfigConstants.ResponseFieldKey.STATE);
                        int intValue2 = num2 != null ? num2.intValue() : 0;
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        w wVar2 = w.f1987a;
                        if (!S1.a.b(w.class)) {
                            if (strArr == null) {
                                try {
                                    strArr = new String[0];
                                } catch (Throwable th2) {
                                    S1.a.a(w.class, th2);
                                }
                            }
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("data_processing_options", new JSONArray((Collection) j.k(strArr)));
                                jSONObject.put("data_processing_options_country", intValue);
                                jSONObject.put("data_processing_options_state", intValue2);
                                Context context = w.f1994h;
                                if (context == null) {
                                    l.k("applicationContext");
                                    throw null;
                                }
                                context.getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).edit().putString("data_processing_options", jSONObject.toString()).apply();
                            } catch (JSONException unused) {
                            }
                        }
                        result.success(null);
                        return;
                    }
                    break;
                case 1989757366:
                    if (str.equals("logEvent")) {
                        String str7 = (String) call.argument(Constants.NAME);
                        if (str7 == null) {
                            result.error("INVALID_ARGUMENT", "Event name is required and cannot be null.", null);
                            return;
                        }
                        Map map2 = (Map) call.argument(Constants.PARAMETERS);
                        Double d6 = (Double) call.argument(AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM);
                        if (d6 != null && map2 != null) {
                            Bundle a8 = a(map2);
                            AppEventsLogger appEventsLogger6 = this.f11839T;
                            if (appEventsLogger6 == null) {
                                l.k("appEventsLogger");
                                throw null;
                            }
                            appEventsLogger6.logEvent(str7, d6.doubleValue(), a8);
                        } else if (d6 != null) {
                            AppEventsLogger appEventsLogger7 = this.f11839T;
                            if (appEventsLogger7 == null) {
                                l.k("appEventsLogger");
                                throw null;
                            }
                            appEventsLogger7.logEvent(str7, d6.doubleValue());
                        } else if (map2 != null) {
                            Bundle a9 = a(map2);
                            AppEventsLogger appEventsLogger8 = this.f11839T;
                            if (appEventsLogger8 == null) {
                                l.k("appEventsLogger");
                                throw null;
                            }
                            appEventsLogger8.logEvent(str7, a9);
                        } else {
                            AppEventsLogger appEventsLogger9 = this.f11839T;
                            if (appEventsLogger9 == null) {
                                l.k("appEventsLogger");
                                throw null;
                            }
                            appEventsLogger9.logEvent(str7);
                        }
                        result.success(null);
                        return;
                    }
                    break;
                case 2126113028:
                    if (str.equals("setAdvertiserTracking")) {
                        Boolean bool2 = (Boolean) call.argument("enabled");
                        boolean booleanValue = bool2 != null ? bool2.booleanValue() : false;
                        Boolean bool3 = (Boolean) call.argument("collectId");
                        boolean booleanValue2 = bool3 != null ? bool3.booleanValue() : true;
                        if (booleanValue && booleanValue2) {
                            r10 = true;
                        }
                        w wVar3 = w.f1987a;
                        P p8 = P.f1883a;
                        if (!S1.a.b(P.class)) {
                            try {
                                O o7 = P.f1888f;
                                o7.f1881c = Boolean.valueOf(r10);
                                o7.f1882d = System.currentTimeMillis();
                                boolean z6 = P.f1884b.get();
                                P p9 = P.f1883a;
                                if (z6) {
                                    p9.m(o7);
                                } else {
                                    p9.e();
                                }
                            } catch (Throwable th3) {
                                S1.a.a(P.class, th3);
                            }
                        }
                        result.success(null);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
