package io.sentry.flutter;

import G5.i;
import H1.h;
import O2.I7;
import O3.n;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IScope;
import io.sentry.Integration;
import io.sentry.JsonObjectReader;
import io.sentry.ObjectReader;
import io.sentry.ScopesAdapter;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.core.InternalSentrySdk;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.p0;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.android.core.performance.f;
import io.sentry.android.core.performance.g;
import io.sentry.android.replay.Recorder;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.j1;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;
import s5.C1678f;
import t5.AbstractC1729h;
import t5.AbstractC1731j;
import t5.AbstractC1735n;
import t5.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryFlutterPlugin implements InterfaceC0783a, d, d5.a {
    private static final long NATIVE_CRASH_WAIT_TIME = 500;
    private static WeakReference<Activity> activity;
    private static Context applicationContext;
    private static Long pluginRegistrationTime;
    private static ReplayIntegration replay;
    private MethodChannel channel;
    private Context context;
    public static final Companion Companion = new Companion(null);
    private static final Lazy breadcrumbDeserializer$delegate = I7.b(new Q4.b(2));
    private static final Lazy userDeserializer$delegate = I7.b(new Q4.b(3));

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void addTimeSpanToMap(TimeSpan timeSpan, Map<String, Object> map) {
            String str;
            if (timeSpan.c() != null && (str = timeSpan.f9354H) != null) {
                map.put(str, s.e(new C1678f("startTimestampMsSinceEpoch", Long.valueOf(timeSpan.f9355L)), new C1678f("stopTimestampMsSinceEpoch", Long.valueOf(timeSpan.b()))));
            }
        }

        private final double adjustReplaySizeToBlockSize(double d6) {
            double d7 = 16;
            double d8 = d6 % d7;
            if (d8 <= 8.0d) {
                return d6 - d8;
            }
            return (d7 - d8) + d6;
        }

        private final Breadcrumb.Deserializer getBreadcrumbDeserializer() {
            return (Breadcrumb.Deserializer) SentryFlutterPlugin.breadcrumbDeserializer$delegate.getValue();
        }

        private final User.Deserializer getUserDeserializer() {
            return (User.Deserializer) SentryFlutterPlugin.userDeserializer$delegate.getValue();
        }

        private final JsonObjectReader jsonObjectReader(byte[] bArr) {
            return new JsonObjectReader(new InputStreamReader(new ByteArrayInputStream(bArr), O5.a.f3301a));
        }

        private final Object parseJsonBytes(byte[] bArr) {
            JsonObjectReader jsonObjectReader = jsonObjectReader(bArr);
            try {
                Object y2 = jsonObjectReader.y();
                h.b(jsonObjectReader, null);
                return y2;
            } finally {
            }
        }

        public static final void removeContext$lambda$4(String str, IScope iScope) {
            i.f("scope", iScope);
            iScope.removeContexts(str);
        }

        private final Map<String, Object> serialize(DebugImage debugImage) {
            return s.e(new C1678f("image_addr", debugImage.getImageAddr()), new C1678f("image_size", debugImage.getImageSize()), new C1678f("code_file", debugImage.getCodeFile()), new C1678f("type", debugImage.getType()), new C1678f("debug_id", debugImage.getDebugId()), new C1678f("code_id", debugImage.getCodeId()), new C1678f("debug_file", debugImage.getDebugFile()));
        }

        public static final void setContextFromJsonBytes$lambda$3(String str, Object obj, IScope iScope) {
            i.f("scope", iScope);
            SentryFlutterPlugin.Companion.setContextValue(iScope, str, obj);
        }

        private final void setContextValue(IScope iScope, String str, Object obj) {
            if (obj == null) {
                iScope.setContexts(str, (Object) null);
                return;
            }
            if (obj instanceof Boolean) {
                iScope.setContexts(str, (Boolean) obj);
                return;
            }
            if (obj instanceof String) {
                iScope.setContexts(str, (String) obj);
                return;
            }
            if (obj instanceof Number) {
                iScope.setContexts(str, (Number) obj);
                return;
            }
            if (obj instanceof Collection) {
                iScope.setContexts(str, (Collection) obj);
                return;
            }
            if (obj instanceof Object[]) {
                iScope.setContexts(str, (Object[]) obj);
            } else if (obj instanceof Character) {
                iScope.setContexts(str, (Character) obj);
            } else {
                iScope.setContexts(str, obj);
            }
        }

        public static final SentryEvent setupBeforeSend$lambda$0(SentryEvent sentryEvent, Hint hint) {
            String str;
            i.f("event", sentryEvent);
            i.f("<unused var>", hint);
            SdkVersion sdk = sentryEvent.getSdk();
            if (sdk != null) {
                str = sdk.getName();
            } else {
                str = null;
            }
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1079289216) {
                    if (hashCode != 214992565) {
                        if (hashCode == 1378491996 && str.equals("sentry.dart.flutter")) {
                            sentryEvent.setTag("event.origin", "flutter");
                            sentryEvent.setTag("event.environment", "dart");
                            return sentryEvent;
                        }
                    } else if (str.equals("sentry.native.android.flutter")) {
                        sentryEvent.setTag("event.origin", "android");
                        sentryEvent.setTag("event.environment", "native");
                        return sentryEvent;
                    }
                } else if (str.equals("sentry.java.android.flutter")) {
                    sentryEvent.setTag("event.origin", "android");
                    sentryEvent.setTag("event.environment", SentryBaseEvent.DEFAULT_PLATFORM);
                }
            }
            return sentryEvent;
        }

        public static final boolean setupReplay$lambda$5(Integration integration) {
            return integration instanceof ReplayIntegration;
        }

        public static final Recorder setupReplay$lambda$6(SafeReplayRecorderCallbacks safeReplayRecorderCallbacks) {
            ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
            i.c(replayIntegration);
            return new c(safeReplayRecorderCallbacks, replayIntegration);
        }

        public final void addBreadcrumbFromJsonBytes(byte[] bArr) {
            i.f("bytes", bArr);
            try {
                SentryOptions options = ScopesAdapter.getInstance().getOptions();
                i.e("getOptions(...)", options);
                JsonObjectReader jsonObjectReader = jsonObjectReader(bArr);
                try {
                    Breadcrumb deserialize = SentryFlutterPlugin.Companion.getBreadcrumbDeserializer().deserialize((ObjectReader) jsonObjectReader, options.getLogger());
                    h.b(jsonObjectReader, null);
                    i.e("use(...)", deserialize);
                    Sentry.addBreadcrumb(deserialize);
                } finally {
                }
            } catch (Exception e5) {
                Log.e("Sentry", "Failed to add breadcrumb from JSON bytes", e5);
            }
        }

        public final void crash() {
            RuntimeException runtimeException = new RuntimeException("FlutterSentry Native Integration: Sample RuntimeException");
            Thread thread = Looper.getMainLooper().getThread();
            i.e("getThread(...)", thread);
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = thread.getUncaughtExceptionHandler();
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, runtimeException);
            }
            thread.join(SentryFlutterPlugin.NATIVE_CRASH_WAIT_TIME);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v8, types: [io.sentry.android.core.performance.TimeSpan, java.lang.Object] */
        public final byte[] fetchNativeAppStartAsBytes() {
            boolean z3;
            g c6 = g.c();
            i.e("getInstance(...)", c6);
            if (Boolean.TRUE.equals(c6.f9371L) && c6.f9373Q.a() <= 60000) {
                TimeSpan timeSpan = c6.f9373Q;
                i.e("getAppStartTimeSpan(...)", timeSpan);
                j1 c7 = timeSpan.c();
                if (c6.f9370H == f.COLD) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (c7 == null) {
                    Log.w("Sentry", "App start won't be sent due to missing appStartTime");
                    return null;
                }
                C1678f[] c1678fArr = {new C1678f("pluginRegistrationTime", SentryFlutterPlugin.pluginRegistrationTime), new C1678f("appStartTime", Double.valueOf(c7.f9958H / 1000000.0d)), new C1678f("isColdStart", Boolean.valueOf(z3))};
                LinkedHashMap linkedHashMap = new LinkedHashMap(s.c(3));
                s.f(linkedHashMap, c1678fArr);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                ?? obj = new Object();
                obj.f9354H = "Process Initialization";
                obj.f9355L = timeSpan.f9355L;
                obj.g(timeSpan.f9356M);
                obj.f9357Q = g.f9368r0;
                addTimeSpanToMap(obj, linkedHashMap2);
                TimeSpan timeSpan2 = c6.f9375Y;
                i.e("getApplicationOnCreateTimeSpan(...)", timeSpan2);
                addTimeSpanToMap(timeSpan2, linkedHashMap2);
                ArrayList arrayList = new ArrayList(c6.f9376Z.values());
                Collections.sort(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    TimeSpan timeSpan3 = (TimeSpan) it.next();
                    Companion companion = SentryFlutterPlugin.Companion;
                    i.c(timeSpan3);
                    companion.addTimeSpanToMap(timeSpan3, linkedHashMap2);
                }
                ArrayList arrayList2 = new ArrayList(c6.f9377a0);
                Collections.sort(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    io.sentry.android.core.performance.c cVar = (io.sentry.android.core.performance.c) it2.next();
                    Companion companion2 = SentryFlutterPlugin.Companion;
                    companion2.addTimeSpanToMap(cVar.f9363H, linkedHashMap2);
                    companion2.addTimeSpanToMap(cVar.f9364L, linkedHashMap2);
                }
                linkedHashMap.put("nativeSpanTimes", linkedHashMap2);
                String jSONObject = new JSONObject(linkedHashMap).toString();
                i.e("toString(...)", jSONObject);
                byte[] bytes = jSONObject.getBytes(O5.a.f3301a);
                i.e("getBytes(...)", bytes);
                return bytes;
            }
            Log.w("Sentry", "Invalid app start data: app not launched in foreground or app start took too long (>60s)");
            return null;
        }

        public final Context getApplicationContext() {
            return SentryFlutterPlugin.applicationContext;
        }

        public final Integer getDisplayRefreshRate() {
            Display display;
            Activity activity;
            Window window;
            WindowManager windowManager;
            Display display2;
            Activity activity2;
            if (Build.VERSION.SDK_INT >= 30) {
                WeakReference weakReference = SentryFlutterPlugin.activity;
                if (weakReference != null && (activity2 = (Activity) weakReference.get()) != null) {
                    display2 = activity2.getDisplay();
                } else {
                    display2 = null;
                }
                if (display2 != null) {
                    return Integer.valueOf((int) display2.getRefreshRate());
                }
            } else {
                WeakReference weakReference2 = SentryFlutterPlugin.activity;
                if (weakReference2 != null && (activity = (Activity) weakReference2.get()) != null && (window = activity.getWindow()) != null && (windowManager = window.getWindowManager()) != null) {
                    display = windowManager.getDefaultDisplay();
                } else {
                    display = null;
                }
                if (display != null) {
                    return Integer.valueOf((int) display.getRefreshRate());
                }
            }
            return null;
        }

        public final byte[] loadContextsAsBytes() {
            SentryOptions options = ScopesAdapter.getInstance().getOptions();
            i.e("getOptions(...)", options);
            Context applicationContext = getApplicationContext();
            if ((options instanceof SentryAndroidOptions) && applicationContext != null) {
                Map<String, Object> serializeScope = InternalSentrySdk.serializeScope(applicationContext, (SentryAndroidOptions) options, InternalSentrySdk.getCurrentScope());
                i.e("serializeScope(...)", serializeScope);
                try {
                    String jSONObject = new JSONObject(serializeScope).toString();
                    i.e("toString(...)", jSONObject);
                    byte[] bytes = jSONObject.getBytes(O5.a.f3301a);
                    i.e("getBytes(...)", bytes);
                    return bytes;
                } catch (Exception e5) {
                    Log.e("Sentry", "Failed to serialize scope", e5);
                }
            }
            return null;
        }

        public final byte[] loadDebugImagesAsBytes(Set<String> set) {
            List<DebugImage> list;
            List<Map<String, Object>> serialize;
            List<DebugImage> list2;
            i.f("addresses", set);
            SentryOptions options = ScopesAdapter.getInstance().getOptions();
            i.d("null cannot be cast to non-null type io.sentry.android.core.SentryAndroidOptions", options);
            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) options;
            if (set.isEmpty()) {
                List d6 = sentryAndroidOptions.getDebugImagesLoader().d();
                if (d6 != null) {
                    list2 = AbstractC1729h.x(d6);
                } else {
                    list2 = null;
                }
                serialize = serialize(list2);
            } else {
                Iterable c6 = sentryAndroidOptions.getDebugImagesLoader().c(set);
                if (c6 != null) {
                    if (((HashSet) c6).isEmpty()) {
                        c6 = sentryAndroidOptions.getDebugImagesLoader().d();
                    }
                    if (c6 != null) {
                        list = AbstractC1729h.x(c6);
                        serialize = serialize(list);
                    }
                }
                list = null;
                serialize = serialize(list);
            }
            try {
                String jSONArray = new JSONArray((Collection) serialize).toString();
                i.e("toString(...)", jSONArray);
                byte[] bytes = jSONArray.getBytes(O5.a.f3301a);
                i.e("getBytes(...)", bytes);
                return bytes;
            } catch (Exception e5) {
                Log.e("Sentry", "Failed to serialize debug images", e5);
                return null;
            }
        }

        public final ReplayIntegration privateSentryGetReplayIntegration() {
            return SentryFlutterPlugin.replay;
        }

        public final void removeContext(String str) {
            i.f("key", str);
            Sentry.configureScope(new n(str, 19));
        }

        public final void setContextFromJsonBytes(String str, byte[] bArr) {
            i.f("key", str);
            i.f("bytes", bArr);
            try {
                Sentry.configureScope(new A.h(str, 25, parseJsonBytes(bArr)));
            } catch (Exception e5) {
                Log.e("Sentry", "Failed to set context from JSON bytes", e5);
            }
        }

        public final void setUserFromJsonBytes(byte[] bArr) {
            try {
                if (bArr == null) {
                    Sentry.setUser(null);
                    return;
                }
                SentryOptions options = ScopesAdapter.getInstance().getOptions();
                i.e("getOptions(...)", options);
                JsonObjectReader jsonObjectReader = jsonObjectReader(bArr);
                try {
                    User deserialize = SentryFlutterPlugin.Companion.getUserDeserializer().deserialize((ObjectReader) jsonObjectReader, options.getLogger());
                    h.b(jsonObjectReader, null);
                    i.e("use(...)", deserialize);
                    Sentry.setUser(deserialize);
                } finally {
                }
            } catch (Exception e5) {
                Log.e("Sentry", "Failed to set user from JSON bytes", e5);
            }
        }

        public final void setupBeforeSend(SentryAndroidOptions sentryAndroidOptions) {
            i.f(RRWebOptionsEvent.EVENT_TAG, sentryAndroidOptions);
            sentryAndroidOptions.setBeforeSend(new p0(8));
        }

        public final void setupReplay(SentryAndroidOptions sentryAndroidOptions, ReplayRecorderCallbacks replayRecorderCallbacks) {
            i.f(RRWebOptionsEvent.EVENT_TAG, sentryAndroidOptions);
            tearDownReplayIntegration();
            List<Integration> integrations = sentryAndroidOptions.getIntegrations();
            i.e("getIntegrations(...)", integrations);
            AbstractC1735n.i(integrations, new N5.h(4));
            SentryReplayOptions sessionReplay = sentryAndroidOptions.getSessionReplay();
            i.e("getSessionReplay(...)", sessionReplay);
            if ((sessionReplay.isSessionReplayEnabled() || sessionReplay.isSessionReplayForErrorsEnabled()) && replayRecorderCallbacks != null) {
                Context context = SentryFlutterPlugin.applicationContext;
                if (context == null) {
                    Log.w("Sentry", "setupReplay called before applicationContext initialized");
                    return;
                }
                SafeReplayRecorderCallbacks safeReplayRecorderCallbacks = new SafeReplayRecorderCallbacks(replayRecorderCallbacks);
                Context applicationContext = context.getApplicationContext();
                i.e("getApplicationContext(...)", applicationContext);
                SentryFlutterPlugin.replay = new ReplayIntegration(applicationContext, io.sentry.transport.d.f10359H, new C.a(3, safeReplayRecorderCallbacks), null);
                ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
                i.c(replayIntegration);
                replayIntegration.setBreadcrumbConverter(new io.sentry.android.replay.d());
                ReplayIntegration replayIntegration2 = SentryFlutterPlugin.replay;
                i.c(replayIntegration2);
                sentryAndroidOptions.addIntegration(replayIntegration2);
                sentryAndroidOptions.setReplayController(SentryFlutterPlugin.replay);
                return;
            }
            sentryAndroidOptions.setReplayController(null);
        }

        public final void tearDownReplayIntegration() {
            AtomicInteger atomicInteger = SafeReplayRecorderCallbacks.f9899c;
            SafeReplayRecorderCallbacks.f9899c.incrementAndGet();
            try {
                ReplayIntegration replayIntegration = SentryFlutterPlugin.replay;
                if (replayIntegration != null) {
                    replayIntegration.close();
                }
            } catch (Exception e5) {
                Log.w("Sentry", "Failed to close existing ReplayIntegration", e5);
            } finally {
                SentryFlutterPlugin.replay = null;
            }
        }

        private Companion() {
        }

        private final List<Map<String, Object>> serialize(List<DebugImage> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(AbstractC1731j.f(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SentryFlutterPlugin.Companion.serialize((DebugImage) it.next()));
            }
            return arrayList;
        }
    }

    public static final void addBreadcrumbFromJsonBytes(byte[] bArr) {
        Companion.addBreadcrumbFromJsonBytes(bArr);
    }

    public static final Breadcrumb.Deserializer breadcrumbDeserializer_delegate$lambda$0() {
        return new Breadcrumb.Deserializer();
    }

    private final void closeNativeSdk(MethodChannel.Result result) {
        ScopesAdapter.getInstance().close();
        result.a("");
    }

    public static final void crash() {
        Companion.crash();
    }

    public static final byte[] fetchNativeAppStartAsBytes() {
        return Companion.fetchNativeAppStartAsBytes();
    }

    public static final Context getApplicationContext() {
        return Companion.getApplicationContext();
    }

    public static final Integer getDisplayRefreshRate() {
        return Companion.getDisplayRefreshRate();
    }

    public static final byte[] loadContextsAsBytes() {
        return Companion.loadContextsAsBytes();
    }

    public static final byte[] loadDebugImagesAsBytes(Set<String> set) {
        return Companion.loadDebugImagesAsBytes(set);
    }

    public static final ReplayIntegration privateSentryGetReplayIntegration() {
        return Companion.privateSentryGetReplayIntegration();
    }

    public static final void removeContext(String str) {
        Companion.removeContext(str);
    }

    public static final void setContextFromJsonBytes(String str, byte[] bArr) {
        Companion.setContextFromJsonBytes(str, bArr);
    }

    public static final void setUserFromJsonBytes(byte[] bArr) {
        Companion.setUserFromJsonBytes(bArr);
    }

    public static final void setupBeforeSend(SentryAndroidOptions sentryAndroidOptions) {
        Companion.setupBeforeSend(sentryAndroidOptions);
    }

    public static final void setupReplay(SentryAndroidOptions sentryAndroidOptions, ReplayRecorderCallbacks replayRecorderCallbacks) {
        Companion.setupReplay(sentryAndroidOptions, replayRecorderCallbacks);
    }

    public static final User.Deserializer userDeserializer_delegate$lambda$1() {
        return new User.Deserializer();
    }

    @Override // d5.a
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        i.f("binding", activityPluginBinding);
        activity = new WeakReference<>(activityPluginBinding.f());
    }

    @Override // c5.InterfaceC0783a
    public void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("flutterPluginBinding", flutterPlugin$FlutterPluginBinding);
        pluginRegistrationTime = Long.valueOf(System.currentTimeMillis());
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        i.e("getApplicationContext(...)", context);
        this.context = context;
        applicationContext = context;
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "sentry_flutter");
        this.channel = methodChannel;
        methodChannel.b(this);
    }

    @Override // d5.a
    public void onDetachedFromActivity() {
        activity = null;
    }

    @Override // c5.InterfaceC0783a
    public void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        if (this.channel == null) {
            return;
        }
        Companion.tearDownReplayIntegration();
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.b(null);
            applicationContext = null;
        } else {
            i.i("channel");
            throw null;
        }
    }

    @Override // io.flutter.plugin.common.d
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        i.f("call", methodCall);
        i.f("result", result);
        if (i.a(methodCall.f7810a, "closeNativeSdk")) {
            closeNativeSdk(result);
        } else {
            result.b();
        }
    }

    @Override // d5.a
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        i.f("binding", activityPluginBinding);
    }

    @Override // d5.a
    public void onDetachedFromActivityForConfigChanges() {
    }
}
