package io.sentry;

import io.sentry.protocol.SentryTransaction;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface EventProcessor {
    default Long getOrder() {
        return null;
    }

    default SentryReplayEvent a(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return sentryReplayEvent;
    }

    default SentryTransaction b(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }

    default SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        return sentryEvent;
    }
}
