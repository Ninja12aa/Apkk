package io.sentry;

import f5.C0984g;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1178s0 implements ITransaction {

    /* renamed from: a, reason: collision with root package name */
    public static final C1178s0 f10314a = new Object();

    @Override // io.sentry.ISpan
    public final y1 a() {
        return null;
    }

    @Override // io.sentry.ITransaction
    public final ISpan b() {
        return null;
    }

    @Override // io.sentry.ISpan
    public final ISpan c(String str, String str2, P0 p02, Instrumenter instrumenter, C0984g c0984g) {
        return C1175q0.f10242a;
    }

    @Override // io.sentry.ISpan
    public final TraceContext d() {
        return new TraceContext(SentryId.EMPTY_ID, "", null, null, null, null, null, null, null, null);
    }

    @Override // io.sentry.ISpan
    public final SentryTraceHeader f() {
        return new SentryTraceHeader(SentryId.EMPTY_ID, SpanId.f8727L, Boolean.FALSE);
    }

    @Override // io.sentry.ITransaction
    public final String getName() {
        return "";
    }

    @Override // io.sentry.ISpan
    public final ISpan h(String str, P0 p02, Instrumenter instrumenter) {
        return C1175q0.f10242a;
    }

    @Override // io.sentry.ISpan
    public final boolean i() {
        return true;
    }

    @Override // io.sentry.ISpan
    public final boolean isNoOp() {
        return true;
    }

    @Override // io.sentry.ITransaction
    public final SentryId j() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISpan
    public final String l() {
        return null;
    }

    @Override // io.sentry.ISpan
    public final w1 o() {
        return new w1(SentryId.EMPTY_ID, SpanId.f8727L, "op", null);
    }

    @Override // io.sentry.ISpan
    public final P0 r() {
        return new n1();
    }

    @Override // io.sentry.ISpan
    public final BaggageHeader v() {
        return null;
    }

    @Override // io.sentry.ISpan
    public final P0 x() {
        return new n1();
    }

    @Override // io.sentry.ITransaction
    public final void m() {
    }

    @Override // io.sentry.ISpan
    public final void u() {
    }

    @Override // io.sentry.ISpan
    public final void w() {
    }

    @Override // io.sentry.ISpan
    public final void e(String str) {
    }

    @Override // io.sentry.ISpan
    public final void p(y1 y1Var) {
    }

    @Override // io.sentry.ISpan
    public final void addFeatureFlag(String str, Boolean bool) {
    }

    @Override // io.sentry.ISpan
    public final void g(String str, Object obj) {
    }

    @Override // io.sentry.ITransaction
    public final void q(String str, io.sentry.protocol.x xVar) {
    }

    @Override // io.sentry.ISpan
    public final void s(String str, Number number) {
    }

    @Override // io.sentry.ISpan
    public final void t(y1 y1Var, P0 p02) {
    }

    @Override // io.sentry.ITransaction
    public final void k(y1 y1Var, boolean z3, Hint hint) {
    }

    @Override // io.sentry.ISpan
    public final void n(String str, Long l4, X x6) {
    }
}
