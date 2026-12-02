package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.W0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface IClientReportRecorder {
    void b(DiscardReason discardReason, DataCategory dataCategory);

    void d(DiscardReason discardReason, DataCategory dataCategory, long j);

    SentryEnvelope g(SentryEnvelope sentryEnvelope);

    void h(DiscardReason discardReason, W0 w02);

    void k(DiscardReason discardReason, SentryEnvelope sentryEnvelope);
}
