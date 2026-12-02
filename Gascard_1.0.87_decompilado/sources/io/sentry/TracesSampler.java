package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class TracesSampler {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f8745a;

    public TracesSampler(SentryOptions sentryOptions) {
        this.f8745a = sentryOptions;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TracesSamplingDecision a(SamplingContext samplingContext) {
        Double sample;
        Double d6;
        boolean z3;
        Double d7;
        TracesSamplingDecision tracesSamplingDecision;
        Double d8 = samplingContext.f8662b;
        TransactionContext transactionContext = samplingContext.f8661a;
        TracesSamplingDecision tracesSamplingDecision2 = transactionContext.f10464Q;
        if (tracesSamplingDecision2 != null) {
            return io.sentry.util.a.b(tracesSamplingDecision2);
        }
        SentryOptions sentryOptions = this.f8745a;
        if (sentryOptions.getProfilesSampler() != null) {
            try {
                sample = sentryOptions.getProfilesSampler().sample(samplingContext);
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Error in the 'ProfilesSamplerCallback' callback.", th);
            }
            if (sample == null) {
                sample = sentryOptions.getProfilesSampleRate();
            }
            d6 = sample;
            boolean z4 = false;
            if (d6 == null && d6.doubleValue() >= d8.doubleValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
            Boolean valueOf = Boolean.valueOf(z3);
            if (sentryOptions.getTracesSampler() != null) {
                try {
                    d7 = sentryOptions.getTracesSampler().sample(samplingContext);
                } catch (Throwable th2) {
                    sentryOptions.getLogger().E(SentryLevel.ERROR, "Error in the 'TracesSamplerCallback' callback.", th2);
                    d7 = null;
                }
                if (d7 != null) {
                    if (d7.doubleValue() >= d8.doubleValue()) {
                        z4 = true;
                    }
                    return new TracesSamplingDecision(Boolean.valueOf(z4), d7, d8, valueOf, d6);
                }
            }
            Double d9 = null;
            tracesSamplingDecision = transactionContext.f8754k0;
            if (tracesSamplingDecision == null) {
                return io.sentry.util.a.b(tracesSamplingDecision);
            }
            Double tracesSampleRate = sentryOptions.getTracesSampleRate();
            double pow = Math.pow(2.0d, sentryOptions.getBackpressureMonitor().a());
            if (tracesSampleRate != null) {
                d9 = Double.valueOf(tracesSampleRate.doubleValue() / pow);
            }
            Double d10 = d9;
            if (d10 != null) {
                if (d10.doubleValue() >= d8.doubleValue()) {
                    z4 = true;
                }
                return new TracesSamplingDecision(Boolean.valueOf(z4), d10, d8, valueOf, d6);
            }
            Boolean bool = Boolean.FALSE;
            return new TracesSamplingDecision(bool, null, d8, bool, null);
        }
        sample = null;
        if (sample == null) {
        }
        d6 = sample;
        boolean z42 = false;
        if (d6 == null) {
        }
        z3 = false;
        Boolean valueOf2 = Boolean.valueOf(z3);
        if (sentryOptions.getTracesSampler() != null) {
        }
        Double d92 = null;
        tracesSamplingDecision = transactionContext.f8754k0;
        if (tracesSamplingDecision == null) {
        }
    }

    public final boolean b(double d6) {
        Double profileSessionSampleRate = this.f8745a.getProfileSessionSampleRate();
        if (profileSessionSampleRate != null && profileSessionSampleRate.doubleValue() >= d6) {
            return true;
        }
        return false;
    }
}
