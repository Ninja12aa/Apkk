package io.sentry.android.core;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import io.sentry.ILogger;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final ILogger f9400a;

    /* renamed from: b, reason: collision with root package name */
    public final ISentryExecutorService f9401b;

    /* renamed from: c, reason: collision with root package name */
    public final ProfilingManager f9402c;

    /* renamed from: d, reason: collision with root package name */
    public final CancellationSignal f9403d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f9404e;

    /* renamed from: f, reason: collision with root package name */
    public volatile ProfilingResult f9405f;

    /* renamed from: g, reason: collision with root package name */
    public Consumer f9406g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f9407h;

    /* renamed from: i, reason: collision with root package name */
    public volatile io.sentry.android.core.internal.profiling.a f9408i;

    public s0(Context context, ILogger iLogger, ISentryExecutorService iSentryExecutorService) {
        ProfilingManager profilingManager = (ProfilingManager) context.getSystemService("profiling");
        this.f9403d = new CancellationSignal();
        this.f9404e = new Object();
        this.f9405f = null;
        this.f9406g = null;
        this.f9407h = false;
        this.f9408i = null;
        this.f9400a = iLogger;
        this.f9401b = iSentryExecutorService;
        this.f9402c = profilingManager;
    }

    public static String a(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        if (i6 != 7) {
                            if (i6 != 8) {
                                return "UNKNOWN_ERROR_CODE";
                            }
                            return "ERROR_UNKNOWN";
                        }
                        return "ERROR_FAILED_INVALID_REQUEST";
                    }
                    return "ERROR_FAILED_POST_PROCESSING";
                }
                return "ERROR_FAILED_PROFILING_IN_PROGRESS";
            }
            return "ERROR_FAILED_RATE_LIMIT_PROCESS";
        }
        return "ERROR_FAILED_RATE_LIMIT_SYSTEM";
    }

    public final File b(ProfilingResult profilingResult) {
        int errorCode = profilingResult.getErrorCode();
        io.sentry.android.core.internal.profiling.a aVar = this.f9408i;
        if (errorCode != 0) {
            if (errorCode != 1 && errorCode != 2) {
                this.f9400a.r(SentryLevel.WARNING, "Perfetto profiling failed with %s (error code %d): %s. See https://developer.android.com/reference/android/os/ProfilingResult", a(errorCode), Integer.valueOf(errorCode), profilingResult.getErrorMessage());
            } else {
                this.f9400a.r(SentryLevel.INFO, "Perfetto profiling failed: %s. To disable during development run: adb shell device_config put profiling_testing rate_limiter.disabled true", a(errorCode));
            }
            return null;
        }
        String resultFilePath = profilingResult.getResultFilePath();
        if (resultFilePath == null) {
            if (aVar != null) {
                aVar.a(io.sentry.profiling.c.NOT_RECORDED);
            }
            this.f9400a.r(SentryLevel.WARNING, "Perfetto profiling result file path is null.", new Object[0]);
            return null;
        }
        File file = new File(resultFilePath);
        if (file.exists() && file.length() != 0) {
            return file;
        }
        if (aVar != null) {
            aVar.a(io.sentry.profiling.c.NOT_RECORDED);
        }
        this.f9400a.r(SentryLevel.WARNING, "Perfetto trace file does not exist or is empty.", new Object[0]);
        return null;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final boolean c(io.sentry.android.core.internal.profiling.a aVar) {
        if (this.f9407h) {
            this.f9400a.r(SentryLevel.WARNING, "PerfettoProfiler was already started.", new Object[0]);
            return false;
        }
        this.f9407h = true;
        if (this.f9402c == null) {
            this.f9400a.r(SentryLevel.WARNING, "ProfilingManager is not available.", new Object[0]);
            return false;
        }
        this.f9408i = aVar;
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_DURATION_MS", (int) 60000);
        bundle.putInt("KEY_FREQUENCY_HZ", 101);
        try {
            this.f9402c.requestProfiling(3, bundle, "sentry-profiling", this.f9403d, (Executor) new Object(), new Consumer() { // from class: io.sentry.android.core.q0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    s0 s0Var = s0.this;
                    ProfilingResult profilingResult = (ProfilingResult) obj;
                    s0Var.f9400a.r(SentryLevel.DEBUG, "Perfetto ProfilingResult received: errorCode=%d, filePath=%s", Integer.valueOf(profilingResult.getErrorCode()), profilingResult.getResultFilePath());
                    io.sentry.android.core.internal.profiling.a aVar2 = s0Var.f9408i;
                    if (aVar2 != null && profilingResult.getErrorCode() != 0) {
                        aVar2.a(io.sentry.profiling.c.NOT_RECORDED);
                    }
                    synchronized (s0Var.f9404e) {
                        try {
                            s0Var.f9405f = profilingResult;
                            Consumer consumer = s0Var.f9406g;
                            if (consumer != null) {
                                consumer.accept(s0Var.b(profilingResult));
                                s0Var.f9406g = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
            return true;
        } catch (Throwable th) {
            this.f9400a.E(SentryLevel.ERROR, "Failed to request Profiling.", th);
            this.f9408i = null;
            return false;
        }
    }
}
