package io.sentry;

import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ITransactionProfiler {
    ProfilingTraceData a(s1 s1Var, List list, SentryOptions sentryOptions);

    void close();

    boolean d();

    void f(ITransaction iTransaction);

    void start();
}
