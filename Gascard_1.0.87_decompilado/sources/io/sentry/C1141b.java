package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1141b {

    /* renamed from: i, reason: collision with root package name */
    public static final G2.j f9783i = new G2.j(5);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f9784a;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f9785b;

    /* renamed from: c, reason: collision with root package name */
    public Double f9786c;

    /* renamed from: d, reason: collision with root package name */
    public Double f9787d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9788e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9789f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f9790g;

    /* renamed from: h, reason: collision with root package name */
    public final ILogger f9791h;

    public C1141b(ILogger iLogger) {
        this(new ConcurrentHashMap(), null, null, null, false, iLogger);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1141b a(ILogger iLogger, String str, boolean z3) {
        Double d6;
        Double d7;
        String b6;
        Double d8;
        String trim;
        String decode;
        String decode2;
        double parseDouble;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ArrayList arrayList = new ArrayList();
        boolean z4 = false;
        int i6 = 0;
        z4 = false;
        if (str != null) {
            try {
                boolean z6 = false;
                d8 = null;
                d7 = null;
                for (String str2 : str.split(",", -1)) {
                    try {
                        if (str2.trim().startsWith("sentry-")) {
                            try {
                                int indexOf = str2.indexOf("=");
                                trim = str2.substring(i6, indexOf).trim();
                                decode = URLDecoder.decode(trim, "UTF-8");
                                decode2 = URLDecoder.decode(str2.substring(indexOf + 1).trim(), "UTF-8");
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                if ("sentry-sample_rate".equals(decode)) {
                                    if (decode2 != null) {
                                        try {
                                            parseDouble = Double.parseDouble(decode2);
                                        } catch (NumberFormatException unused) {
                                        }
                                        if (io.sentry.util.a.n(Double.valueOf(parseDouble), false)) {
                                            d8 = Double.valueOf(parseDouble);
                                            i6 = 0;
                                        }
                                    }
                                    d8 = null;
                                    i6 = 0;
                                } else if ("sentry-sample_rand".equals(decode)) {
                                    if (decode2 != null) {
                                        try {
                                            double parseDouble2 = Double.parseDouble(decode2);
                                            i6 = 0;
                                            i6 = 0;
                                            i6 = 0;
                                            try {
                                                if (io.sentry.util.a.n(Double.valueOf(parseDouble2), false)) {
                                                    d7 = Double.valueOf(parseDouble2);
                                                }
                                            } catch (NumberFormatException unused2) {
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                        d7 = null;
                                    }
                                    i6 = 0;
                                    d7 = null;
                                } else {
                                    i6 = 0;
                                    concurrentHashMap.put(decode, decode2);
                                }
                                if (!"sentry-sample_rand".equalsIgnoreCase(trim)) {
                                    z6 = true;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i6 = 0;
                                iLogger.C(SentryLevel.ERROR, th, "Unable to decode baggage key value pair %s", str2);
                            }
                        } else if (z3) {
                            arrayList.add(str2.trim());
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z4 = z6;
                        iLogger.C(SentryLevel.ERROR, th, "Unable to decode baggage header %s", str);
                        d6 = d8;
                        if (!arrayList.isEmpty()) {
                        }
                        return new C1141b(concurrentHashMap, d6, d7, b6, z4, iLogger);
                    }
                }
                z4 = z6;
            } catch (Throwable th4) {
                th = th4;
                d8 = null;
                d7 = null;
            }
            d6 = d8;
        } else {
            d6 = null;
            d7 = null;
        }
        if (!arrayList.isEmpty()) {
            b6 = null;
        } else {
            b6 = io.sentry.util.p.b(arrayList);
        }
        return new C1141b(concurrentHashMap, d6, d7, b6, z4, iLogger);
    }

    public static String c(Double d6) {
        if (!io.sentry.util.a.n(d6, false)) {
            return null;
        }
        return ((DecimalFormat) f9783i.get()).format(d6);
    }

    public final String b(String str) {
        return (String) this.f9784a.get(str);
    }

    public final void d(String str, String str2) {
        if (this.f9789f) {
            ConcurrentHashMap concurrentHashMap = this.f9784a;
            if (str2 == null) {
                concurrentHashMap.remove(str);
            } else {
                concurrentHashMap.put(str, str2);
            }
        }
    }

    public final void e(SentryId sentryId, SentryId sentryId2, SentryOptions sentryOptions, TracesSamplingDecision tracesSamplingDecision, String str, io.sentry.protocol.x xVar) {
        Double d6;
        Boolean bool;
        String obj;
        d("sentry-trace_id", sentryId.toString());
        d("sentry-public_key", sentryOptions.retrieveParsedDsn().f8501b);
        d("sentry-release", sentryOptions.getRelease());
        d("sentry-environment", sentryOptions.getEnvironment());
        Double d7 = null;
        if (xVar == null || io.sentry.protocol.x.URL.equals(xVar)) {
            str = null;
        }
        d("sentry-transaction", str);
        if (sentryId2 != null && !SentryId.EMPTY_ID.equals(sentryId2)) {
            d("sentry-replay_id", sentryId2.toString());
        }
        d("sentry-org_id", sentryOptions.getEffectiveOrgId());
        if (tracesSamplingDecision == null) {
            d6 = null;
        } else {
            d6 = tracesSamplingDecision.f8747b;
        }
        if (this.f9789f) {
            this.f9786c = d6;
        }
        if (tracesSamplingDecision == null) {
            bool = null;
        } else {
            bool = tracesSamplingDecision.f8746a;
        }
        Charset charset = io.sentry.util.p.f10414a;
        if (bool == null) {
            obj = null;
        } else {
            obj = bool.toString();
        }
        d("sentry-sampled", obj);
        if (tracesSamplingDecision != null) {
            d7 = tracesSamplingDecision.f8748c;
        }
        if (this.f9789f) {
            this.f9787d = d7;
        }
    }

    public final TraceContext f() {
        String b6 = b("sentry-trace_id");
        String b7 = b("sentry-replay_id");
        String b8 = b("sentry-public_key");
        SentryId sentryId = null;
        if (b6 == null || b8 == null) {
            return null;
        }
        SentryId sentryId2 = new SentryId(b6);
        String b9 = b("sentry-release");
        String b10 = b("sentry-environment");
        String b11 = b("sentry-user_id");
        String b12 = b("sentry-transaction");
        String c6 = c(this.f9786c);
        String b13 = b("sentry-sampled");
        if (b7 != null) {
            sentryId = new SentryId(b7);
        }
        TraceContext traceContext = new TraceContext(sentryId2, b8, b9, b10, b11, b12, c6, b13, sentryId, c(this.f9787d));
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9785b;
        autoClosableReentrantLock.a();
        try {
            for (Map.Entry entry : this.f9784a.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!AbstractC1099a.f8810a.contains(str) && str2 != null) {
                    concurrentHashMap.put(str.replaceFirst("sentry-", ""), str2);
                }
            }
            autoClosableReentrantLock.close();
            traceContext.f8744d0 = concurrentHashMap;
            return traceContext;
        } finally {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public C1141b(ConcurrentHashMap concurrentHashMap, Double d6, Double d7, String str, boolean z3, ILogger iLogger) {
        this.f9785b = new Object();
        this.f9784a = concurrentHashMap;
        this.f9786c = d6;
        this.f9787d = d7;
        this.f9791h = iLogger;
        this.f9788e = str;
        this.f9789f = true;
        this.f9790g = z3;
    }
}
