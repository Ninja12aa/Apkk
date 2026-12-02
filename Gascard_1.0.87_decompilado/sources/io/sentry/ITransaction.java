package io.sentry;

import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ITransaction extends ISpan {
    ISpan b();

    String getName();

    SentryId j();

    void k(y1 y1Var, boolean z3, Hint hint);

    void m();

    void q(String str, io.sentry.protocol.x xVar);
}
