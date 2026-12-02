package io.sentry;

import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface CompositePerformanceCollector {
    void a(u1 u1Var);

    void b(s1 s1Var);

    void c(String str);

    void close();

    void d(u1 u1Var);

    List e(ITransaction iTransaction);

    List f(String str);
}
