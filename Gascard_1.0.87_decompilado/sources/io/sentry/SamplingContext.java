package io.sentry;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SamplingContext {

    /* renamed from: a, reason: collision with root package name */
    public final TransactionContext f8661a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f8662b;

    public SamplingContext(TransactionContext transactionContext, Double d6) {
        io.sentry.util.a.s("transactionContexts is required", transactionContext);
        this.f8661a = transactionContext;
        this.f8662b = d6;
        Map map = Collections.EMPTY_MAP;
    }
}
