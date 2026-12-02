package io.sentry;

import B.AbstractC0025m0;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K0 implements T {

    /* renamed from: H, reason: collision with root package name */
    public boolean f8576H;

    /* renamed from: L, reason: collision with root package name */
    public Double f8577L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f8578M;

    /* renamed from: Q, reason: collision with root package name */
    public Double f8579Q;

    /* renamed from: X, reason: collision with root package name */
    public String f8580X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8581Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f8582Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f8583a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f8584b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f8585c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f8586d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f8587e0;

    /* renamed from: f0, reason: collision with root package name */
    public ProfileLifecycle f8588f0;

    /* renamed from: g0, reason: collision with root package name */
    public ConcurrentHashMap f8589g0;

    public K0(SentryOptions sentryOptions, TracesSamplingDecision tracesSamplingDecision) {
        this.f8578M = tracesSamplingDecision.f8746a.booleanValue();
        this.f8579Q = tracesSamplingDecision.f8747b;
        this.f8576H = tracesSamplingDecision.f8749d.booleanValue();
        this.f8577L = tracesSamplingDecision.f8750e;
        this.f8584b0 = sentryOptions.getInternalTracesSampler().b(io.sentry.util.n.a().c());
        this.f8580X = sentryOptions.getProfilingTracesDirPath();
        this.f8581Y = sentryOptions.isProfilingEnabled();
        this.f8582Z = sentryOptions.isContinuousProfilingEnabled();
        this.f8588f0 = sentryOptions.getProfileLifecycle();
        this.f8583a0 = sentryOptions.getProfilingTracesHz();
        this.f8585c0 = sentryOptions.isEnableAppStartProfiling();
        this.f8586d0 = sentryOptions.isStartProfilerOnAppStart();
        this.f8587e0 = sentryOptions.isEnableLegacyProfiling();
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("profile_sampled").v(iLogger, Boolean.valueOf(this.f8576H));
        objectWriter.H("profile_sample_rate").v(iLogger, this.f8577L);
        objectWriter.H("continuous_profile_sampled").v(iLogger, Boolean.valueOf(this.f8584b0));
        objectWriter.H("trace_sampled").v(iLogger, Boolean.valueOf(this.f8578M));
        objectWriter.H("trace_sample_rate").v(iLogger, this.f8579Q);
        objectWriter.H("profiling_traces_dir_path").v(iLogger, this.f8580X);
        objectWriter.H("is_profiling_enabled").v(iLogger, Boolean.valueOf(this.f8581Y));
        objectWriter.H("is_continuous_profiling_enabled").v(iLogger, Boolean.valueOf(this.f8582Z));
        objectWriter.H("profile_lifecycle").v(iLogger, this.f8588f0.name());
        objectWriter.H("profiling_traces_hz").v(iLogger, Integer.valueOf(this.f8583a0));
        objectWriter.H("is_enable_app_start_profiling").v(iLogger, Boolean.valueOf(this.f8585c0));
        objectWriter.H("is_start_profiler_on_app_start").v(iLogger, Boolean.valueOf(this.f8586d0));
        objectWriter.H("enable_legacy_profiling").v(iLogger, Boolean.valueOf(this.f8587e0));
        ConcurrentHashMap concurrentHashMap = this.f8589g0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f8589g0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
