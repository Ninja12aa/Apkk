package okio;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class o extends w0 {

    /* renamed from: a, reason: collision with root package name */
    private w0 f14207a;

    public o(w0 w0Var) {
        s5.h.f(w0Var, "delegate");
        this.f14207a = w0Var;
    }

    public final w0 a() {
        return this.f14207a;
    }

    @Override // okio.w0
    public void awaitSignal(Condition condition) {
        s5.h.f(condition, "condition");
        this.f14207a.awaitSignal(condition);
    }

    public final o b(w0 w0Var) {
        s5.h.f(w0Var, "delegate");
        this.f14207a = w0Var;
        return this;
    }

    @Override // okio.w0
    public w0 clearDeadline() {
        return this.f14207a.clearDeadline();
    }

    @Override // okio.w0
    public w0 clearTimeout() {
        return this.f14207a.clearTimeout();
    }

    @Override // okio.w0
    public long deadlineNanoTime() {
        return this.f14207a.deadlineNanoTime();
    }

    @Override // okio.w0
    public boolean hasDeadline() {
        return this.f14207a.hasDeadline();
    }

    @Override // okio.w0
    public void throwIfReached() {
        this.f14207a.throwIfReached();
    }

    @Override // okio.w0
    public w0 timeout(long j6, TimeUnit timeUnit) {
        s5.h.f(timeUnit, "unit");
        return this.f14207a.timeout(j6, timeUnit);
    }

    @Override // okio.w0
    public long timeoutNanos() {
        return this.f14207a.timeoutNanos();
    }

    @Override // okio.w0
    public void waitUntilNotified(Object obj) {
        s5.h.f(obj, "monitor");
        this.f14207a.waitUntilNotified(obj);
    }

    @Override // okio.w0
    public w0 deadlineNanoTime(long j6) {
        return this.f14207a.deadlineNanoTime(j6);
    }
}
