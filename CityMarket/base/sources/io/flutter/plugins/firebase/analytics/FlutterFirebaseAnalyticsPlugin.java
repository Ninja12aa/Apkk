package io.flutter.plugins.firebase.analytics;

import B.l;
import F.E;
import O.RunnableC0950a;
import W5.C1246k;
import W5.K;
import W5.m;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.internal.j;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.internal.measurement.C1641f6;
import com.google.android.gms.internal.measurement.C1675h6;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.android.gms.internal.measurement.D5;
import com.google.android.gms.internal.measurement.H5;
import com.google.android.gms.internal.measurement.J5;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.M5;
import com.google.android.gms.internal.measurement.Z5;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.A;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlutterFirebaseAnalyticsPlugin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J$\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0011H\u0002J$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140!H\u0002J\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0002J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0006\u0010%\u001a\u00020&H\u0002J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0006\u0010(\u001a\u00020\u001eH\u0002J \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0006\u0010*\u001a\u00020\u00132\b\u0010+\u001a\u0004\u0018\u00010\u0013H\u0002J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011H\u0002J$\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010&0!H\u0002J&\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u0016\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010!H\u0002J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011H\u0002J\"\u00101\u001a\u0004\u0018\u0001022\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010!H\u0002J2\u00104\u001a\u00020\r2\u000e\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00112\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0002J8\u00109\u001a\u00020\r\"\u0004\b\u0000\u0010:2\f\u00105\u001a\b\u0012\u0004\u0012\u0002H:0\u00112\u001a\u00106\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H:08\u0012\u0004\u0012\u00020\r07H\u0002J8\u0010;\u001a\u00020\r2\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140!2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J,\u0010=\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J4\u0010>\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00132\b\u0010+\u001a\u0004\u0018\u00010\u00132\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J*\u0010?\u001a\u00020\r2\u0006\u0010%\u001a\u00020&2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J\"\u0010@\u001a\u00020\r2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J*\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u001e2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J8\u0010C\u001a\u00020\r2\u0014\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010&0!2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J:\u0010E\u001a\u00020\r2\u0016\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010!2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J$\u0010F\u001a\u00020\r2\u001a\u00106\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001308\u0012\u0004\u0012\u00020\r07H\u0016J$\u0010G\u001a\u00020\r2\u001a\u00106\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e08\u0012\u0004\u0012\u00020\r07H\u0016J8\u0010H\u001a\u00020\r2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00130!2\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016J*\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u00132\u0018\u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r08\u0012\u0004\u0012\u00020\r07H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lio/flutter/plugins/firebase/analytics/FlutterFirebaseAnalyticsPlugin;", "Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugins/firebase/analytics/FirebaseAnalyticsHostApi;", "<init>", "()V", "analytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", AppsFlyerProperties.CHANNEL, "Lio/flutter/plugin/common/MethodChannel;", "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "initInstance", "", "context", "Landroid/content/Context;", "getPluginConstantsForFirebaseApp", "Lcom/google/android/gms/tasks/Task;", "", "", "", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "didReinitializeFirebaseCore", "Ljava/lang/Void;", "onAttachedToEngine", "binding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onDetachedFromEngine", "handleGetSessionId", "", "handleLogEvent", "arguments", "", "handleSetUserId", Constants.USER_ID, "handleSetAnalyticsCollectionEnabled", "enabled", "", "handleSetSessionTimeoutDuration", Constants.MILLISECONDS, "handleSetUserProperty", Constants.NAME, "value", "handleResetAnalyticsData", "handleSetConsent", "handleSetDefaultEventParameters", Constants.PARAMETERS, "handleGetAppInstanceId", "createBundleFromMap", "Landroid/os/Bundle;", "map", "handleVoidTaskResult", "task", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "handleTypedTaskResult", "T", "logEvent", "event", "setUserId", "setUserProperty", "setAnalyticsCollectionEnabled", "resetAnalyticsData", "setSessionTimeoutDuration", "timeout", "setConsent", "consent", "setDefaultEventParameters", "getAppInstanceId", "getSessionId", "initiateOnDeviceConversionMeasurement", "logTransaction", "transactionId", "firebase_analytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FlutterFirebaseAnalyticsPlugin implements FlutterFirebasePlugin, FlutterPlugin, FirebaseAnalyticsHostApi {
    private FirebaseAnalytics analytics;

    @Nullable
    private MethodChannel channel;

    @Nullable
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
                        Bundle bundleCreateBundleFromMap = createBundleFromMap((Map) obj);
                        if (bundleCreateBundleFromMap != null) {
                            arrayList.add(bundleCreateBundleFromMap);
                        }
                    } else if (obj != null) {
                        throw new IllegalArgumentException(j.m("Unsupported value type: ", obj.getClass().getCanonicalName(), " in list at key ", key));
                    }
                }
                bundle.putParcelableArray(key, (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            } else {
                if (!(value instanceof Map)) {
                    throw new IllegalArgumentException(l.k("Unsupported value type: ", value.getClass().getCanonicalName()));
                }
                bundle.putParcelable(key, createBundleFromMap((Map) value));
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$0(C1246k c1246k) {
        try {
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAppInstanceId$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleTypedTaskResult(task, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$0(C1246k c1246k) {
        try {
            c1246k.b(new HashMap());
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSessionId$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleTypedTaskResult(task, function1);
    }

    private final Task<String> handleGetAppInstanceId() {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(c1246k, this));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetAppInstanceId$lambda$0(C1246k c1246k, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        K kD;
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            try {
                kD = m.c(firebaseAnalytics.b(), new p197m7.b(firebaseAnalytics));
            } catch (RuntimeException e10) {
                C1860s6 c1860s6 = firebaseAnalytics.f21413a;
                c1860s6.getClass();
                c1860s6.a(new Z5(c1860s6, false, 5, "Failed to schedule task for getAppInstanceId", null, null, null));
                kD = m.d(e10);
            }
            c1246k.b(m.a(kD));
        } catch (Exception e11) {
            c1246k.a(e11);
        }
    }

    private final Task<Long> handleGetSessionId() {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new A(8, c1246k, this));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetSessionId$lambda$0(C1246k c1246k, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        K kD;
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            try {
                kD = m.c(firebaseAnalytics.b(), new p197m7.c(firebaseAnalytics));
            } catch (RuntimeException e10) {
                C1860s6 c1860s6 = firebaseAnalytics.f21413a;
                c1860s6.getClass();
                c1860s6.a(new Z5(c1860s6, false, 5, "Failed to schedule task for getSessionId", null, null, null));
                kD = m.d(e10);
            }
            c1246k.b(m.a(kD));
        } catch (Exception e11) {
            c1246k.a(e11);
        }
    }

    private final Task<Void> handleLogEvent(Map<String, ? extends Object> arguments) {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0950a(9, arguments, this, c1246k));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLogEvent$lambda$0(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1246k c1246k) {
        try {
            Object obj = map.get(Constants.EVENT_NAME);
            Objects.requireNonNull(obj);
            String str = (String) obj;
            Bundle bundleCreateBundleFromMap = flutterFirebaseAnalyticsPlugin.createBundleFromMap((Map) map.get(Constants.PARAMETERS));
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            C1860s6 c1860s6 = firebaseAnalytics.f21413a;
            c1860s6.getClass();
            c1860s6.a(new C1675h6(c1860s6, null, null, null, str, bundleCreateBundleFromMap, false, true));
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final Task<Void> handleResetAnalyticsData() {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(this, c1246k));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleResetAnalyticsData$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1246k c1246k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            C1860s6 c1860s6 = firebaseAnalytics.f21413a;
            c1860s6.getClass();
            c1860s6.a(new L5(c1860s6));
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final Task<Void> handleSetAnalyticsCollectionEnabled(final boolean enabled) {
        final C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.analytics.i
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseAnalyticsPlugin.handleSetAnalyticsCollectionEnabled$lambda$0(this.f28995a, enabled, c1246k);
            }
        });
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetAnalyticsCollectionEnabled$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, boolean z10, C1246k c1246k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            Boolean boolValueOf = Boolean.valueOf(z10);
            C1860s6 c1860s6 = firebaseAnalytics.f21413a;
            c1860s6.getClass();
            c1860s6.a(new J5(c1860s6, boolValueOf));
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final Task<Void> handleSetConsent(Map<String, Boolean> arguments) {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new K3.b(5, arguments, this, c1246k));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetConsent$lambda$0(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1246k c1246k) {
        try {
            Boolean bool = (Boolean) map.get(Constants.AD_STORAGE_CONSENT_GRANTED);
            Boolean bool2 = (Boolean) map.get(Constants.ANALYTICS_STORAGE_CONSENT_GRANTED);
            Boolean bool3 = (Boolean) map.get(Constants.AD_PERSONALIZATION_SIGNALS_CONSENT_GRANTED);
            Boolean bool4 = (Boolean) map.get(Constants.AD_USER_DATA_CONSENT_GRANTED);
            HashMap map2 = new HashMap();
            if (bool != null) {
                map2.put(FirebaseAnalytics.ConsentType.AD_STORAGE, bool.booleanValue() ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
            }
            if (bool2 != null) {
                map2.put(FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE, bool2.booleanValue() ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
            }
            if (bool3 != null) {
                map2.put(FirebaseAnalytics.ConsentType.AD_PERSONALIZATION, bool3.booleanValue() ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
            }
            if (bool4 != null) {
                map2.put(FirebaseAnalytics.ConsentType.AD_USER_DATA, bool4.booleanValue() ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED);
            }
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            firebaseAnalytics.a(map2);
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final Task<Void> handleSetDefaultEventParameters(Map<String, ? extends Object> parameters) {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Cc.g(7, this, parameters, c1246k));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetDefaultEventParameters$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Map map, C1246k c1246k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            Bundle bundleCreateBundleFromMap = flutterFirebaseAnalyticsPlugin.createBundleFromMap(map);
            if (bundleCreateBundleFromMap != null) {
                bundleCreateBundleFromMap = new Bundle(bundleCreateBundleFromMap);
            }
            C1860s6 c1860s6 = firebaseAnalytics.f21413a;
            c1860s6.getClass();
            c1860s6.a(new C1641f6(c1860s6, bundleCreateBundleFromMap));
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final Task<Void> handleSetSessionTimeoutDuration(final long milliseconds) {
        final C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: io.flutter.plugins.firebase.analytics.h
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseAnalyticsPlugin.handleSetSessionTimeoutDuration$lambda$0(this.f28992a, milliseconds, c1246k);
            }
        });
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetSessionTimeoutDuration$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, long j10, C1246k c1246k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            C1860s6 c1860s6 = firebaseAnalytics.f21413a;
            c1860s6.getClass();
            c1860s6.a(new M5(c1860s6, j10));
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final Task<Void> handleSetUserId(String userId) {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0950a(10, this, userId, c1246k));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetUserId$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, String str, C1246k c1246k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            C1860s6 c1860s6 = firebaseAnalytics.f21413a;
            c1860s6.getClass();
            c1860s6.a(new H5(c1860s6, str));
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final Task<Void> handleSetUserProperty(String name, String value) {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Cc.i(this, name, value, c1246k, 7));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetUserProperty$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, String str, String str2, C1246k c1246k) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                Intrinsics.l("analytics");
                throw null;
            }
            C1860s6 c1860s6 = firebaseAnalytics.f21413a;
            c1860s6.getClass();
            c1860s6.a(new D5(c1860s6, null, str, str2, false));
            c1246k.b(null);
        } catch (Exception e10) {
            c1246k.a(e10);
        }
    }

    private final <T> void handleTypedTaskResult(Task<T> task, Function1<? super Result<? extends T>, Unit> callback) {
        String message;
        if (task.isSuccessful()) {
            Result.a aVar = Result.f10350b;
            callback.invoke(Result.a(task.getResult()));
            return;
        }
        Exception exception = task.getException();
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "An unknown error occurred";
        }
        Result.a aVar2 = Result.f10350b;
        callback.invoke(Result.a(q.a(new FlutterError("firebase_analytics", message, null))));
    }

    private final void handleVoidTaskResult(Task<Void> task, Function1<? super Result<Unit>, Unit> callback) {
        String message;
        if (task.isSuccessful()) {
            Result.a aVar = Result.f10350b;
            callback.invoke(Result.a(Unit.f31176a));
            return;
        }
        Exception exception = task.getException();
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "An unknown error occurred";
        }
        Result.a aVar2 = Result.f10350b;
        callback.invoke(Result.a(q.a(new FlutterError("firebase_analytics", message, null))));
    }

    private final void initInstance(BinaryMessenger messenger, Context context) {
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        this.analytics = firebaseAnalytics;
        this.channel = new MethodChannel(messenger, "plugins.flutter.io/firebase_analytics");
        FirebaseAnalyticsHostApi.Companion.setUp$default(FirebaseAnalyticsHostApi.INSTANCE, messenger, this, null, 4, null);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_analytics", this);
        this.messenger = messenger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logEvent$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resetAnalyticsData$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnalyticsCollectionEnabled$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setConsent$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDefaultEventParameters$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSessionTimeoutDuration$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserId$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserProperty$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, function1);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    @NotNull
    public Task<Void> didReinitializeFirebaseCore() {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new E(c1246k, 29));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void getAppInstanceId(@NotNull Function1<? super Result<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleGetAppInstanceId().addOnCompleteListener(new f(this, callback, 1));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    @NotNull
    public Task<Map<String, Object>> getPluginConstantsForFirebaseApp(@Nullable p183l7.f fVar) {
        C1246k c1246k = new C1246k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Cc.j(1, c1246k));
        K k10 = c1246k.f8920a;
        Intrinsics.checkNotNullExpressionValue(k10, "getTask(...)");
        return k10;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void getSessionId(@NotNull Function1<? super Result<Long>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleGetSessionId().addOnCompleteListener(new d(this, callback, 0));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void initiateOnDeviceConversionMeasurement(@NotNull Map<String, String> arguments, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Result.a aVar = Result.f10350b;
        callback.invoke(Result.a(q.a(new FlutterError("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.", null))));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void logEvent(@NotNull Map<String, ? extends Object> event, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleLogEvent(event).addOnCompleteListener(new e(this, callback, 1));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void logTransaction(@NotNull String transactionId, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Result.a aVar = Result.f10350b;
        callback.invoke(Result.a(q.a(new FlutterError("unimplemented", "logTransaction is only available on iOS.", null))));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        Context applicationContext = binding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        initInstance(binaryMessenger, applicationContext);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        BinaryMessenger binaryMessenger = this.messenger;
        if (binaryMessenger == null) {
            throw new IllegalStateException("Required value was null.");
        }
        FirebaseAnalyticsHostApi.Companion companion = FirebaseAnalyticsHostApi.INSTANCE;
        Intrinsics.c(binaryMessenger);
        FirebaseAnalyticsHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.channel = null;
        this.messenger = null;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void resetAnalyticsData(@NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleResetAnalyticsData().addOnCompleteListener(new f(this, callback, 0));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setAnalyticsCollectionEnabled(boolean enabled, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleSetAnalyticsCollectionEnabled(enabled).addOnCompleteListener(new d(this, callback, 1));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setConsent(@NotNull Map<String, Boolean> consent, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleSetConsent(consent).addOnCompleteListener(new d(this, callback, 3));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setDefaultEventParameters(@Nullable Map<String, ? extends Object> parameters, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleSetDefaultEventParameters(parameters).addOnCompleteListener(new e(this, callback, 0));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setSessionTimeoutDuration(long timeout, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleSetSessionTimeoutDuration(timeout).addOnCompleteListener(new e(this, callback, 3));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setUserId(@Nullable String userId, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleSetUserId(userId).addOnCompleteListener(new d(this, callback, 2));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setUserProperty(@NotNull String name, @Nullable String value, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleSetUserProperty(name, value).addOnCompleteListener(new e(this, callback, 2));
    }
}
