package io.flutter.plugins.firebase.performance;

import F4.j;
import F4.p;
import X2.AbstractC0323t;
import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.metrics.HttpMetric;
import com.google.firebase.perf.metrics.Trace;
import e.c;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugins.firebase.analytics.e;
import io.flutter.plugins.firebase.analytics.g;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi;
import java.util.HashMap;
import java.util.Map;
import k3.AbstractC1497j;
import k3.C1498k;
import k3.C1504q;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class FlutterFirebasePerformancePlugin implements FlutterFirebasePlugin, FlutterPlugin, FirebasePerformanceHostApi {
    private static final String METHOD_CHANNEL_NAME = "plugins.flutter.io/firebase_performance";
    private static int _httpMetricHandle;
    private static int _traceHandle;
    private BinaryMessenger binaryMessenger;
    public static final Companion Companion = new Companion(null);
    private static final HashMap<Integer, HttpMetric> _httpMetrics = new HashMap<>();
    private static final HashMap<Integer, Trace> _traces = new HashMap<>();

    public static final class Companion {

        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HttpMethod.values().length];
                try {
                    iArr[HttpMethod.CONNECT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HttpMethod.DELETE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[HttpMethod.GET.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[HttpMethod.HEAD.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[HttpMethod.OPTIONS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[HttpMethod.PATCH.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[HttpMethod.POST.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[HttpMethod.PUT.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[HttpMethod.TRACE.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String parseHttpMethod(HttpMethod httpMethod) {
            switch (WhenMappings.$EnumSwitchMapping$0[httpMethod.ordinal()]) {
                case 1:
                    return FirebasePerformance.HttpMethod.CONNECT;
                case 2:
                    return FirebasePerformance.HttpMethod.DELETE;
                case 3:
                    return FirebasePerformance.HttpMethod.GET;
                case 4:
                    return FirebasePerformance.HttpMethod.HEAD;
                case 5:
                    return FirebasePerformance.HttpMethod.OPTIONS;
                case 6:
                    return FirebasePerformance.HttpMethod.PATCH;
                case 7:
                    return FirebasePerformance.HttpMethod.POST;
                case 8:
                    return FirebasePerformance.HttpMethod.PUT;
                case 9:
                    return FirebasePerformance.HttpMethod.TRACE;
                default:
                    throw new F4.f();
            }
        }

        public final int get_httpMetricHandle() {
            return FlutterFirebasePerformancePlugin._httpMetricHandle;
        }

        public final HashMap<Integer, HttpMetric> get_httpMetrics() {
            return FlutterFirebasePerformancePlugin._httpMetrics;
        }

        public final int get_traceHandle() {
            return FlutterFirebasePerformancePlugin._traceHandle;
        }

        public final HashMap<Integer, Trace> get_traces() {
            return FlutterFirebasePerformancePlugin._traces;
        }

        public final void set_httpMetricHandle(int i5) {
            FlutterFirebasePerformancePlugin._httpMetricHandle = i5;
        }

        public final void set_traceHandle(int i5) {
            FlutterFirebasePerformancePlugin._traceHandle = i5;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$14(C1498k c1498k) {
        try {
            for (Trace trace : _traces.values()) {
                l.e(trace, "next(...)");
                trace.stop();
            }
            _traces.clear();
            for (HttpMetric httpMetric : _httpMetrics.values()) {
                l.e(httpMetric, "next(...)");
                httpMetric.stop();
            }
            _httpMetrics.clear();
            c1498k.b(null);
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$13(C1498k c1498k) {
        try {
            c1498k.b(new HashMap());
        } catch (Exception e6) {
            c1498k.a(e6);
        }
    }

    private final <T> void handleFailure(R4.l lVar, Exception exc) {
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError("firebase_performance", exc != null ? exc.getMessage() : "An unknown error occurred", null)), lVar);
    }

    private final void initInstance(BinaryMessenger binaryMessenger) {
        FlutterFirebasePluginRegistry.registerPlugin(METHOD_CHANNEL_NAME, this);
        this.binaryMessenger = binaryMessenger;
        FirebasePerformanceHostApi.Companion.setUp$default(FirebasePerformanceHostApi.Companion, binaryMessenger, this, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isPerformanceCollectionEnabled$lambda$1(R4.l lVar, FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin) {
        try {
            lVar.invoke(new j(Boolean.valueOf(FirebasePerformance.getInstance().isPerformanceCollectionEnabled())));
        } catch (Exception e6) {
            flutterFirebasePerformancePlugin.handleFailure(lVar, e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPerformanceCollectionEnabled$lambda$0(boolean z2, R4.l lVar, FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin) {
        try {
            FirebasePerformance.getInstance().setPerformanceCollectionEnabled(z2);
            lVar.invoke(new j(p.f1660a));
        } catch (Exception e6) {
            flutterFirebasePerformancePlugin.handleFailure(lVar, e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startHttpMetric$lambda$6(HttpMetricOptions httpMetricOptions, R4.l lVar, FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin) {
        try {
            HttpMetric newHttpMetric = FirebasePerformance.getInstance().newHttpMetric(httpMetricOptions.getUrl(), Companion.parseHttpMethod(httpMetricOptions.getHttpMethod()));
            l.e(newHttpMetric, "newHttpMetric(...)");
            newHttpMetric.start();
            int i5 = _httpMetricHandle;
            _httpMetricHandle = i5 + 1;
            _httpMetrics.put(Integer.valueOf(i5), newHttpMetric);
            lVar.invoke(new j(Long.valueOf(i5)));
        } catch (Exception e6) {
            flutterFirebasePerformancePlugin.handleFailure(lVar, e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTrace$lambda$2(String str, R4.l lVar, FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin) {
        try {
            Trace newTrace = FirebasePerformance.getInstance().newTrace(str);
            l.e(newTrace, "newTrace(...)");
            newTrace.start();
            int i5 = _traceHandle;
            _traceHandle = i5 + 1;
            _traces.put(Integer.valueOf(i5), newTrace);
            lVar.invoke(new j(Long.valueOf(i5)));
        } catch (Exception e6) {
            flutterFirebasePerformancePlugin.handleFailure(lVar, e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopHttpMetric$lambda$12(long j, R4.l lVar, HttpMetricAttributes httpMetricAttributes, FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin) {
        try {
            int i5 = (int) j;
            HttpMetric httpMetric = _httpMetrics.get(Integer.valueOf(i5));
            p pVar = p.f1660a;
            if (httpMetric == null) {
                lVar.invoke(new j(pVar));
                return;
            }
            Long httpResponseCode = httpMetricAttributes.getHttpResponseCode();
            if (httpResponseCode != null) {
                httpMetric.setHttpResponseCode((int) httpResponseCode.longValue());
            }
            Long requestPayloadSize = httpMetricAttributes.getRequestPayloadSize();
            if (requestPayloadSize != null) {
                httpMetric.setRequestPayloadSize(requestPayloadSize.longValue());
            }
            String responseContentType = httpMetricAttributes.getResponseContentType();
            if (responseContentType != null) {
                httpMetric.setResponseContentType(responseContentType);
            }
            Long responsePayloadSize = httpMetricAttributes.getResponsePayloadSize();
            if (responsePayloadSize != null) {
                httpMetric.setResponsePayloadSize(responsePayloadSize.longValue());
            }
            Map<String, String> attributes = httpMetricAttributes.getAttributes();
            if (attributes != null) {
                for (Map.Entry<String, String> entry : attributes.entrySet()) {
                    httpMetric.putAttribute(entry.getKey(), entry.getValue());
                }
            }
            httpMetric.stop();
            _httpMetrics.remove(Integer.valueOf(i5));
            lVar.invoke(new j(pVar));
        } catch (Exception e6) {
            flutterFirebasePerformancePlugin.handleFailure(lVar, e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopTrace$lambda$5(long j, R4.l lVar, TraceAttributes traceAttributes, FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin) {
        try {
            int i5 = (int) j;
            Trace trace = _traces.get(Integer.valueOf(i5));
            p pVar = p.f1660a;
            if (trace == null) {
                lVar.invoke(new j(pVar));
                return;
            }
            Map<String, String> attributes = traceAttributes.getAttributes();
            if (attributes != null) {
                for (Map.Entry<String, String> entry : attributes.entrySet()) {
                    trace.putAttribute(entry.getKey(), entry.getValue());
                }
            }
            Map<String, Long> metrics = traceAttributes.getMetrics();
            if (metrics != null) {
                for (Map.Entry<String, Long> entry2 : metrics.entrySet()) {
                    trace.putMetric(entry2.getKey(), entry2.getValue().longValue());
                }
            }
            trace.stop();
            _traces.remove(Integer.valueOf(i5));
            lVar.invoke(new j(pVar));
        } catch (Exception e6) {
            flutterFirebasePerformancePlugin.handleFailure(lVar, e6);
        }
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public AbstractC1497j didReinitializeFirebaseCore() {
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(6, c1498k));
        C1504q c1504q = c1498k.f10495a;
        l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public AbstractC1497j getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp) {
        l.f(firebaseApp, "firebaseApp");
        C1498k c1498k = new C1498k();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(7, c1498k));
        C1504q c1504q = c1498k.f10495a;
        l.e(c1504q, "getTask(...)");
        return c1504q;
    }

    @Override // io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi
    public void isPerformanceCollectionEnabled(R4.l callback) {
        l.f(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(4, callback, this));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        l.f(binding, "binding");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        l.e(binaryMessenger, "getBinaryMessenger(...)");
        initInstance(binaryMessenger);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        l.f(binding, "binding");
        this.binaryMessenger = null;
        FirebasePerformanceHostApi.Companion companion = FirebasePerformanceHostApi.Companion;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        l.e(binaryMessenger, "getBinaryMessenger(...)");
        FirebasePerformanceHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi
    public void setPerformanceCollectionEnabled(boolean z2, R4.l callback) {
        l.f(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new g(z2, callback, this));
    }

    @Override // io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi
    public void startHttpMetric(HttpMetricOptions options, R4.l callback) {
        l.f(options, "options");
        l.f(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new io.flutter.plugins.firebase.crashlytics.c(options, callback, this, 3));
    }

    @Override // io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi
    public void startTrace(String name, R4.l callback) {
        l.f(name, "name");
        l.f(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new io.flutter.plugins.firebase.crashlytics.c(name, callback, this, 2));
    }

    @Override // io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi
    public void stopHttpMetric(long j, HttpMetricAttributes attributes, R4.l callback) {
        l.f(attributes, "attributes");
        l.f(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new io.flutter.plugins.firebase.messaging.a(j, callback, attributes, this, 1));
    }

    @Override // io.flutter.plugins.firebase.performance.FirebasePerformanceHostApi
    public void stopTrace(long j, TraceAttributes attributes, R4.l callback) {
        l.f(attributes, "attributes");
        l.f(callback, "callback");
        FlutterFirebasePlugin.cachedThreadPool.execute(new io.flutter.plugins.firebase.messaging.a(j, callback, attributes, this, 2));
    }
}
