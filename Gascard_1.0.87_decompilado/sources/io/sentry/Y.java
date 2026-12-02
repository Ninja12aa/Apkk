package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.transport.RateLimiter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y implements IAppStartExtender, IDistributionApi, ReplayController, ITransactionProfiler, ITransportFactory, ILogger {

    /* renamed from: H, reason: collision with root package name */
    public static final Y f8802H = new Object();

    /* renamed from: L, reason: collision with root package name */
    public static final Y f8803L = new Object();

    /* renamed from: M, reason: collision with root package name */
    public static final Y f8804M = new Object();

    /* renamed from: Q, reason: collision with root package name */
    public static final Y f8805Q = new Object();

    @Override // io.sentry.ILogger
    public void C(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        PrintStream printStream = System.out;
        String format = String.format(str, objArr);
        String th2 = th.toString();
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        printStream.println(sentryLevel + ": " + format + " \n " + th2 + "\n" + stringWriter.toString());
    }

    @Override // io.sentry.ILogger
    public void E(SentryLevel sentryLevel, String str, Throwable th) {
        if (th == null) {
            r(sentryLevel, str, new Object[0]);
            return;
        }
        PrintStream printStream = System.out;
        String format = String.format(str, th.toString());
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        printStream.println(sentryLevel + ": " + format + "\n" + stringWriter.toString());
    }

    @Override // io.sentry.ITransactionProfiler
    public ProfilingTraceData a(s1 s1Var, List list, SentryOptions sentryOptions) {
        return null;
    }

    @Override // io.sentry.ITransportFactory
    public io.sentry.transport.f b(SentryOptions sentryOptions, V0.a aVar) {
        return new io.sentry.transport.c(sentryOptions, new RateLimiter(sentryOptions), sentryOptions.getTransportGate(), aVar);
    }

    @Override // io.sentry.ReplayController
    public SentryId captureReplay(Boolean bool) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ITransactionProfiler
    public boolean d() {
        return false;
    }

    @Override // io.sentry.IAppStartExtender
    public ISpan g() {
        return null;
    }

    @Override // io.sentry.ReplayController
    public ReplayBreadcrumbConverter getBreadcrumbConverter() {
        return C1157h0.f9913a;
    }

    @Override // io.sentry.ReplayController
    public SentryId getReplayId() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ReplayController
    public boolean isDebugMaskingOverlayEnabled() {
        return false;
    }

    @Override // io.sentry.ILogger
    public void r(SentryLevel sentryLevel, String str, Object... objArr) {
        System.out.println(sentryLevel + ": " + String.format(str, objArr));
    }

    @Override // io.sentry.ILogger
    public boolean x(SentryLevel sentryLevel) {
        return true;
    }

    @Override // io.sentry.IAppStartExtender
    public void c() {
    }

    @Override // io.sentry.ITransactionProfiler
    public void close() {
    }

    @Override // io.sentry.IAppStartExtender
    public void e() {
    }

    @Override // io.sentry.ReplayController
    public void onAppBackgrounded() {
    }

    @Override // io.sentry.ReplayController
    public void onAppSessionEnded() {
    }

    @Override // io.sentry.ITransactionProfiler
    public void start() {
    }

    @Override // io.sentry.IReplayApi
    public void stop() {
    }

    @Override // io.sentry.ITransactionProfiler
    public void f(ITransaction iTransaction) {
    }

    @Override // io.sentry.ReplayController
    public void onAppForegrounded(boolean z3) {
    }

    @Override // io.sentry.ReplayController
    public void registerSegmentName(String str) {
    }

    @Override // io.sentry.ReplayController
    public void registerTraceId(SentryId sentryId) {
    }

    @Override // io.sentry.ReplayController
    public void setBreadcrumbConverter(ReplayBreadcrumbConverter replayBreadcrumbConverter) {
    }
}
