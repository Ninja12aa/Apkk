package io.sentry.cache;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface IEnvelopeCache extends Iterable {
    void C(SentryEnvelope sentryEnvelope, Hint hint);

    default boolean L(SentryEnvelope sentryEnvelope, Hint hint) {
        C(sentryEnvelope, hint);
        return true;
    }

    void c(SentryEnvelope sentryEnvelope);
}
