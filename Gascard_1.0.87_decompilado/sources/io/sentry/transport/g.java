package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.cache.IEnvelopeCache;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements IEnvelopeCache {

    /* renamed from: H, reason: collision with root package name */
    public static final g f10365H = new Object();

    @Override // io.sentry.cache.IEnvelopeCache
    public final boolean L(SentryEnvelope sentryEnvelope, Hint hint) {
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Collections.emptyIterator();
    }

    @Override // io.sentry.cache.IEnvelopeCache
    public final void c(SentryEnvelope sentryEnvelope) {
    }

    @Override // io.sentry.cache.IEnvelopeCache
    public final void C(SentryEnvelope sentryEnvelope, Hint hint) {
    }
}
