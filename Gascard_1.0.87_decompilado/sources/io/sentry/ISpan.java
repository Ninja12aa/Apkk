package io.sentry;

import f5.C0984g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ISpan {
    y1 a();

    void addFeatureFlag(String str, Boolean bool);

    ISpan c(String str, String str2, P0 p02, Instrumenter instrumenter, C0984g c0984g);

    TraceContext d();

    void e(String str);

    SentryTraceHeader f();

    void g(String str, Object obj);

    ISpan h(String str, P0 p02, Instrumenter instrumenter);

    boolean i();

    boolean isNoOp();

    String l();

    void n(String str, Long l4, X x6);

    w1 o();

    void p(y1 y1Var);

    P0 r();

    void s(String str, Number number);

    void t(y1 y1Var, P0 p02);

    void u();

    BaggageHeader v();

    void w();

    P0 x();
}
