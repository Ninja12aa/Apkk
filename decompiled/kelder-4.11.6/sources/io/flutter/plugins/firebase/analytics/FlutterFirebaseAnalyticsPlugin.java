package io.flutter.plugins.firebase.analytics;

import B.Y;
import D.RunnableC0092l0;
import F4.j;
import F4.p;
import R4.l;
import X2.AbstractC0323t;
import X2.AbstractC0352x4;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import k3.AbstractC1497j;
import k3.C1498k;
import k3.C1504q;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class FlutterFirebaseAnalyticsPlugin implements FlutterFirebasePlugin, FlutterPlugin, FirebaseAnalyticsHostApi {
    private FirebaseAnalytics analytics;
    private MethodChannel channel;
    private BinaryMessenger messenger;

    private final Bundle createBundleFromMap(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                bundle.putString(key, (String) value);
            } else if (value instanceof Integer) {
                bundle.putLong(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                bundle.putLong(key, ((Number) value).longValue());
            } else if (value instanceof Double) {
                bundle.putDouble(key, ((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                bundle.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value == null) {
                bundle.putString(key, null);
            } else if (value instanceof Iterable) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) value) {
                    if (obj instanceof Map) {
                        Bundle createBundleFromMap = createBundleFromMap((Map) obj);
                        if (createBundleFromMap != null) {
                            arrayList.add(createBundleFromMap);
                        }
                    } else if (obj != null) {
                        throw new IllegalArgumentException("Unsupported value type: " + obj.getClass().getCanonicalName() + " in list at key " + key);
                    }
                }
                bundle.putParcelableArray(key, (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            } else {
                if (!(value instanceof Map)) {
                    throw new IllegalArgumentException(AbstractC1781v.d("Unsupported value type: ", value.getClass().getCanonicalName()));
                }
                bundle.putParcelable(key, createBundleFromMap((Map) value));
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$1(C1498k c1498k) {
        try {
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAppInstanceId$lambda$21(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleTypedTaskResult(task, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$0(C1498k c1498k) {
        try {
            c1498k.b(new HashMap());
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSessionId$lambda$22(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleTypedTaskResult(task, lVar);
    }

    private final AbstractC1497j handleGetAppInstanceId() {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f(c1498k, this, 0));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetAppInstanceId$lambda$11(C1498k c1498k, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                c1498k.b(AbstractC0352x4.a(firebaseAnalytics.getAppInstanceId()));
            } else {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleGetSessionId() {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f(c1498k, this, 2));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetSessionId$lambda$2(C1498k c1498k, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                c1498k.b(AbstractC0352x4.a(firebaseAnalytics.getSessionId()));
            } else {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleLogEvent(Map<String, ? extends Object> map) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new d(map, this, c1498k, 0));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLogEvent$lambda$3(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1498k c1498k) {
        try {
            Object obj = map.get(Constants.EVENT_NAME);
            Objects.requireNonNull(obj);
            String str = (String) obj;
            Bundle createBundleFromMap = flutterFirebaseAnalyticsPlugin.createBundleFromMap((Map) map.get(Constants.PARAMETERS));
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
            firebaseAnalytics.logEvent(str, createBundleFromMap);
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleResetAnalyticsData() {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f(this, c1498k));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleResetAnalyticsData$lambda$8(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1498k c1498k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
            firebaseAnalytics.resetAnalyticsData();
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleSetAnalyticsCollectionEnabled(boolean z2) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(0, this, c1498k, z2));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetAnalyticsCollectionEnabled$lambda$5(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, boolean z2, C1498k c1498k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
            firebaseAnalytics.setAnalyticsCollectionEnabled(z2);
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleSetConsent(Map<String, Boolean> map) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new d(map, this, c1498k, 2));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetConsent$lambda$9(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1498k c1498k) {
        try {
            Boolean bool = (Boolean) map.get(Constants.AD_STORAGE_CONSENT_GRANTED);
            Boolean bool2 = (Boolean) map.get(Constants.ANALYTICS_STORAGE_CONSENT_GRANTED);
            Boolean bool3 = (Boolean) map.get(Constants.AD_PERSONALIZATION_SIGNALS_CONSENT_GRANTED);
            Boolean bool4 = (Boolean) map.get(Constants.AD_USER_DATA_CONSENT_GRANTED);
            HashMap hashMap = new HashMap();
            if (bool != null) {
                hashMap.put(FirebaseAnalytics.ConsentType.AD_STORAGE, bool.booleanValue() ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
            }
            if (bool2 != null) {
                hashMap.put(FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE, bool2.booleanValue() ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
            }
            if (bool3 != null) {
                hashMap.put(FirebaseAnalytics.ConsentType.AD_PERSONALIZATION, bool3.booleanValue() ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
            }
            if (bool4 != null) {
                hashMap.put(FirebaseAnalytics.ConsentType.AD_USER_DATA, bool4.booleanValue() ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
            }
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
            firebaseAnalytics.setConsent(hashMap);
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleSetDefaultEventParameters(Map<String, ? extends Object> map) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new d(this, map, c1498k));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetDefaultEventParameters$lambda$10(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Map map, C1498k c1498k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
            firebaseAnalytics.setDefaultEventParameters(flutterFirebaseAnalyticsPlugin.createBundleFromMap(map));
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleSetSessionTimeoutDuration(long j) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new com.facebook.appevents.internal.a(this, j, c1498k));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetSessionTimeoutDuration$lambda$6(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, long j, C1498k c1498k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
            firebaseAnalytics.setSessionTimeoutDuration(j);
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleSetUserId(String str) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0092l0(this, str, c1498k, 27));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetUserId$lambda$4(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, String str, C1498k c1498k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
            firebaseAnalytics.setUserId(str);
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final AbstractC1497j handleSetUserProperty(String str, String str2) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Y(this, str, str2, c1498k, 5));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetUserProperty$lambda$7(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, String str, String str2, C1498k c1498k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                kotlin.jvm.internal.l.k("analytics");
                throw null;
            }
            firebaseAnalytics.setUserProperty(str, str2);
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final <T> void handleTypedTaskResult(AbstractC1497j abstractC1497j, l lVar) {
        String str;
        if (abstractC1497j.k()) {
            lVar.invoke(new j(abstractC1497j.i()));
            return;
        }
        Exception h6 = abstractC1497j.h();
        if (h6 == null || (str = h6.getMessage()) == null) {
            str = "An unknown error occurred";
        }
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError("firebase_analytics", str, null)), lVar);
    }

    private final void handleVoidTaskResult(AbstractC1497j abstractC1497j, l lVar) {
        String str;
        if (abstractC1497j.k()) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Exception h6 = abstractC1497j.h();
        if (h6 == null || (str = h6.getMessage()) == null) {
            str = "An unknown error occurred";
        }
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError("firebase_analytics", str, null)), lVar);
    }

    private final void initInstance(BinaryMessenger binaryMessenger, Context context) {
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        kotlin.jvm.internal.l.e(firebaseAnalytics, "getInstance(...)");
        this.analytics = firebaseAnalytics;
        this.channel = new MethodChannel(binaryMessenger, "plugins.flutter.io/firebase_analytics");
        FirebaseAnalyticsHostApi.Companion.setUp$default(FirebaseAnalyticsHostApi.Companion, binaryMessenger, this, null, 4, null);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_analytics", this);
        this.messenger = binaryMessenger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logEvent$lambda$13(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resetAnalyticsData$lambda$17(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnalyticsCollectionEnabled$lambda$16(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setConsent$lambda$19(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDefaultEventParameters$lambda$20(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSessionTimeoutDuration$lambda$18(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserId$lambda$14(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserProperty$lambda$15(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, AbstractC1497j task) {
        kotlin.jvm.internal.l.f(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, lVar);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public AbstractC1497j didReinitializeFirebaseCore() {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(1, c1498k));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void getAppInstanceId(l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        handleGetAppInstanceId().c(new c(this, callback, 9));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public AbstractC1497j getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp) {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(0, c1498k));
        C1504q c1504q = c1498k.f10495a;
        kotlin.jvm.internal.l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void getSessionId(l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        handleGetSessionId().c(new c(this, callback, 4));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void initiateOnDeviceConversionMeasurement(Map<String, String> arguments, l callback) {
        kotlin.jvm.internal.l.f(arguments, "arguments");
        kotlin.jvm.internal.l.f(callback, "callback");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.", null)), callback);
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void logEvent(Map<String, ? extends Object> event, l callback) {
        kotlin.jvm.internal.l.f(event, "event");
        kotlin.jvm.internal.l.f(callback, "callback");
        handleLogEvent(event).c(new c(this, callback, 3));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void logTransaction(String transactionId, l callback) {
        kotlin.jvm.internal.l.f(transactionId, "transactionId");
        kotlin.jvm.internal.l.f(callback, "callback");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError("unimplemented", "logTransaction is only available on iOS.", null)), callback);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.l.f(binding, "binding");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.l.e(binaryMessenger, "getBinaryMessenger(...)");
        Context applicationContext = binding.getApplicationContext();
        kotlin.jvm.internal.l.e(applicationContext, "getApplicationContext(...)");
        initInstance(binaryMessenger, applicationContext);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.l.f(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        BinaryMessenger binaryMessenger = this.messenger;
        if (binaryMessenger == null) {
            throw new IllegalStateException("Required value was null.");
        }
        FirebaseAnalyticsHostApi.Companion companion = FirebaseAnalyticsHostApi.Companion;
        kotlin.jvm.internal.l.c(binaryMessenger);
        FirebaseAnalyticsHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.channel = null;
        this.messenger = null;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void resetAnalyticsData(l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        handleResetAnalyticsData().c(new c(this, callback, 2));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setAnalyticsCollectionEnabled(boolean z2, l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        handleSetAnalyticsCollectionEnabled(z2).c(new c(this, callback, 6));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setConsent(Map<String, Boolean> consent, l callback) {
        kotlin.jvm.internal.l.f(consent, "consent");
        kotlin.jvm.internal.l.f(callback, "callback");
        handleSetConsent(consent).c(new c(this, callback, 0));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setDefaultEventParameters(Map<String, ? extends Object> map, l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        handleSetDefaultEventParameters(map).c(new c(this, callback, 1));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setSessionTimeoutDuration(long j, l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        handleSetSessionTimeoutDuration(j).c(new c(this, callback, 8));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setUserId(String str, l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        handleSetUserId(str).c(new c(this, callback, 7));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setUserProperty(String name, String str, l callback) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(callback, "callback");
        handleSetUserProperty(name, str).c(new c(this, callback, 5));
    }
}
