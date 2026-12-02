package io.sentry.android.core;

import io.sentry.EventProcessor;
import io.sentry.SentryEvent;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.SentrySpan;
import io.sentry.protocol.SentryTransaction;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class PerformanceAndroidEventProcessor implements EventProcessor {
    private boolean sentStartMeasurement = false;
    private final boolean tracingEnabled;

    @Override // io.sentry.EventProcessor
    public /* synthetic */ SentryEvent process(SentryEvent sentryEvent, Object obj) {
        return EventProcessor.CC.$default$process(this, sentryEvent, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PerformanceAndroidEventProcessor(final SentryAndroidOptions options) {
        this.tracingEnabled = options.isTracingEnabled();
    }

    @Override // io.sentry.EventProcessor
    public synchronized SentryTransaction process(SentryTransaction transaction, Object hint) {
        Long appStartInterval;
        if (!this.sentStartMeasurement && this.tracingEnabled && hasAppStartSpan(transaction.getSpans()) && (appStartInterval = AppStartState.getInstance().getAppStartInterval()) != null) {
            transaction.getMeasurements().put(AppStartState.getInstance().isColdStart() ? "app_start_cold" : "app_start_warm", new MeasurementValue((float) appStartInterval.longValue()));
            this.sentStartMeasurement = true;
        }
        return transaction;
    }

    private boolean hasAppStartSpan(final List<SentrySpan> spans) {
        for (SentrySpan sentrySpan : spans) {
            if (sentrySpan.getOp().contentEquals("app.start.cold") || sentrySpan.getOp().contentEquals("app.start.warm")) {
                return true;
            }
        }
        return false;
    }
}
