package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.JsonObjectReader;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSampler;
import io.sentry.TracesSamplingDecision;
import io.sentry.Y0;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryPerformanceProvider extends W {

    /* renamed from: X, reason: collision with root package name */
    public static final long f8983X = SystemClock.uptimeMillis();

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f8984Y = 0;

    /* renamed from: L, reason: collision with root package name */
    public Application f8985L;

    /* renamed from: M, reason: collision with root package name */
    public final C1135x f8986M;

    /* renamed from: Q, reason: collision with root package name */
    public final Q f8987Q;

    public SentryPerformanceProvider() {
        C1135x c1135x = new C1135x(3);
        this.f8986M = c1135x;
        this.f8987Q = new Q(c1135x);
    }

    public final void a(Context context, io.sentry.K0 k02, io.sentry.android.core.performance.g gVar) {
        double d6;
        boolean z3 = k02.f8584b0;
        C1135x c1135x = this.f8986M;
        if (!z3) {
            c1135x.r(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
            return;
        }
        Y0 y02 = new Y0();
        C1118i c1118i = new C1118i(this.f8987Q, new SentryFrameMetricsCollector(context.getApplicationContext(), c1135x, this.f8987Q), c1135x, k02.f8580X, k02.f8583a0, new Z(5, y02));
        gVar.f9378b0 = null;
        gVar.f9379c0 = c1118i;
        c1135x.r(SentryLevel.DEBUG, "App start continuous profiling started.", new Object[0]);
        SentryOptions empty = SentryOptions.empty();
        if (k02.f8584b0) {
            d6 = 1.0d;
        } else {
            d6 = 0.0d;
        }
        empty.setProfileSessionSampleRate(Double.valueOf(d6));
        c1118i.b(k02.f8588f0, new TracesSampler(empty));
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (!SentryPerformanceProvider.class.getName().equals(providerInfo.authority)) {
            super.attachInfo(context, providerInfo);
            return;
        }
        throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
    }

    public final void b(Context context, io.sentry.K0 k02, io.sentry.android.core.performance.g gVar) {
        boolean z3 = k02.f8578M;
        TracesSamplingDecision tracesSamplingDecision = new TracesSamplingDecision(Boolean.valueOf(z3), k02.f8579Q, null, Boolean.valueOf(k02.f8576H), k02.f8577L);
        gVar.f9380d0 = tracesSamplingDecision;
        boolean booleanValue = tracesSamplingDecision.f8749d.booleanValue();
        C1135x c1135x = this.f8986M;
        if (booleanValue && z3) {
            Y0 y02 = new Y0();
            C1136y c1136y = new C1136y(context, this.f8987Q, new SentryFrameMetricsCollector(context, c1135x, this.f8987Q), c1135x, k02.f8580X, k02.f8581Y, k02.f8583a0, new Z(5, y02));
            gVar.f9379c0 = null;
            gVar.f9378b0 = c1136y;
            c1135x.r(SentryLevel.DEBUG, "App start profiling started.", new Object[0]);
            c1136y.start();
            return;
        }
        c1135x.r(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedReader, java.io.Reader] */
    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        ?? canRead;
        io.sentry.K0 k02;
        JsonObjectReader jsonObjectReader;
        io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
        Context context = getContext();
        c6.f9374X.g(f8983X);
        this.f8987Q.getClass();
        c6.f9373Q.g(Process.getStartUptimeMillis());
        if (context instanceof Application) {
            this.f8985L = (Application) context;
        }
        Application application = this.f8985L;
        if (application != null) {
            c6.f(application);
        }
        Context context2 = getContext();
        C1135x c1135x = this.f8986M;
        if (context2 == null) {
            c1135x.r(SentryLevel.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return true;
        }
        File file = new File(new File(context2.getCacheDir(), "sentry"), Sentry.APP_START_PROFILING_CONFIG_FILE_NAME);
        if (file.exists() && (canRead = file.canRead()) != 0) {
            try {
                try {
                    canRead = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                    try {
                        jsonObjectReader = new JsonObjectReader(canRead);
                    } catch (Exception e5) {
                        c1135x.E(SentryLevel.ERROR, "Error when deserializing", e5);
                        k02 = null;
                    }
                    try {
                        k02 = io.sentry.C0.a(jsonObjectReader, c1135x);
                        jsonObjectReader.close();
                        if (k02 == null) {
                            c1135x.r(SentryLevel.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            c1135x.r(SentryLevel.DEBUG, "Device is API 35+. Skipping legacy app-start profiling — Perfetto ProfilingManager will be initialized after Sentry.init().", new Object[0]);
                        } else if (!k02.f8587e0) {
                            c1135x.r(SentryLevel.WARNING, "enableLegacyProfiling is disabled and device is below API 35. App start profiling will not start.", new Object[0]);
                        } else if (k02.f8582Z && k02.f8586d0) {
                            a(context2, k02, c6);
                        } else if (!k02.f8581Y) {
                            c1135x.r(SentryLevel.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
                        } else if (k02.f8585c0) {
                            b(context2, k02, c6);
                        }
                        canRead.close();
                        return true;
                    } catch (Throwable th) {
                        try {
                            jsonObjectReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        canRead.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (FileNotFoundException e6) {
                c1135x.E(SentryLevel.ERROR, "App start profiling config file not found. ", e6);
                return true;
            } catch (Throwable th5) {
                c1135x.E(SentryLevel.ERROR, "Error reading app start profiling config file. ", th5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        AutoClosableReentrantLock autoClosableReentrantLock = io.sentry.android.core.performance.g.t0;
        autoClosableReentrantLock.a();
        try {
            C1136y c1136y = io.sentry.android.core.performance.g.c().f9378b0;
            if (c1136y != null) {
                c1136y.close();
            }
            C1118i c1118i = io.sentry.android.core.performance.g.c().f9379c0;
            if (c1118i != null) {
                c1118i.close(true);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
