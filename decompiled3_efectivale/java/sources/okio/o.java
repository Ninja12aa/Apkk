package okio;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class o extends w0 {

    /* renamed from: a, reason: collision with root package name */
    private w0 f14204a;

    public o(w0 w0Var) {
        s5.h.f(w0Var, "delegate");
        this.f14204a = w0Var;
    }

    public final w0 a() {
        return this.f14204a;
    }

    @Override // okio.w0
    public void awaitSignal(Condition condition) {
        s5.h.f(condition, "condition");
        this.f14204a.awaitSignal(condition);
    }

    public final o b(w0 w0Var) {
        s5.h.f(w0Var, "delegate");
        this.f14204a = w0Var;
        return this;
    }

    @Override // okio.w0
    public w0 clearDeadline() {
        return this.f14204a.clearDeadline();
    }

    @Override // okio.w0
    public w0 clearTimeout() {
        return this.f14204a.clearTimeout();
    }

    @Override // okio.w0
    public long deadlineNanoTime() {
        return this.f14204a.deadlineNanoTime();
    }

    @Override // okio.w0
    public boolean hasDeadline() {
        return this.f14204a.hasDeadline();
    }

    @Override // okio.w0
    public void throwIfReached() {
        this.f14204a.throwIfReached();
    }

    @Override // okio.w0
    public w0 timeout(long j6, TimeUnit timeUnit) {
        s5.h.f(timeUnit, "unit");
        return this.f14204a.timeout(j6, timeUnit);
    }

    @Override // okio.w0
    public long timeoutNanos() {
        return this.f14204a.timeoutNanos();
    }

    @Override // okio.w0
    public void waitUntilNotified(Object obj) {
        s5.h.f(obj, "monitor");
        this.f14204a.waitUntilNotified(obj);
    }

    @Override // okio.w0
    public w0 deadlineNanoTime(long j6) {
        return this.f14204a.deadlineNanoTime(j6);
    }
}
