package okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class w0 {

    @NotNull
    public static final b Companion = new b(null);

    @JvmField
    @NotNull
    public static final w0 NONE = new a();

    @Nullable
    private volatile Object cancelMark;
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        public final long a(long j6, long j7) {
            if (j6 != 0 && (j7 == 0 || j6 < j7)) {
                return j6;
            }
            return j7;
        }

        private b() {
        }
    }

    public void awaitSignal(@NotNull Condition condition) {
        s5.h.f(condition, "condition");
        try {
            boolean hasDeadline = hasDeadline();
            long timeoutNanos = timeoutNanos();
            if (!hasDeadline && timeoutNanos == 0) {
                condition.await();
                return;
            }
            if (hasDeadline && timeoutNanos != 0) {
                timeoutNanos = Math.min(timeoutNanos, deadlineNanoTime() - System.nanoTime());
            } else if (hasDeadline) {
                timeoutNanos = deadlineNanoTime() - System.nanoTime();
            }
            if (timeoutNanos > 0) {
                Object obj = this.cancelMark;
                if (condition.awaitNanos(timeoutNanos) > 0 || this.cancelMark != obj) {
                    return;
                } else {
                    throw new InterruptedIOException("timeout");
                }
            }
            throw new InterruptedIOException("timeout");
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public void cancel() {
        this.cancelMark = new Object();
    }

    @NotNull
    public w0 clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    @NotNull
    public w0 clearTimeout() {
        this.timeoutNanos = 0L;
        return this;
    }

    @NotNull
    public final w0 deadline(long j6, @NotNull TimeUnit timeUnit) {
        s5.h.f(timeUnit, "unit");
        if (j6 > 0) {
            return deadlineNanoTime(System.nanoTime() + timeUnit.toNanos(j6));
        }
        throw new IllegalArgumentException(("duration <= 0: " + j6).toString());
    }

    public long deadlineNanoTime() {
        if (this.hasDeadline) {
            return this.deadlineNanoTime;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    public final <T> T intersectWith(@NotNull w0 w0Var, @NotNull Function0<? extends T> function0) {
        s5.h.f(w0Var, "other");
        s5.h.f(function0, "block");
        long timeoutNanos = timeoutNanos();
        long a7 = Companion.a(w0Var.timeoutNanos(), timeoutNanos());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout(a7, timeUnit);
        if (hasDeadline()) {
            long deadlineNanoTime = deadlineNanoTime();
            if (w0Var.hasDeadline()) {
                deadlineNanoTime(Math.min(deadlineNanoTime(), w0Var.deadlineNanoTime()));
            }
            try {
                T t6 = (T) function0.invoke();
                s5.g.b(1);
                timeout(timeoutNanos, timeUnit);
                if (w0Var.hasDeadline()) {
                    deadlineNanoTime(deadlineNanoTime);
                }
                s5.g.a(1);
                return t6;
            } catch (Throwable th) {
                s5.g.b(1);
                timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                if (w0Var.hasDeadline()) {
                    deadlineNanoTime(deadlineNanoTime);
                }
                s5.g.a(1);
                throw th;
            }
        }
        if (w0Var.hasDeadline()) {
            deadlineNanoTime(w0Var.deadlineNanoTime());
        }
        try {
            T t7 = (T) function0.invoke();
            s5.g.b(1);
            timeout(timeoutNanos, timeUnit);
            if (w0Var.hasDeadline()) {
                clearDeadline();
            }
            s5.g.a(1);
            return t7;
        } catch (Throwable th2) {
            s5.g.b(1);
            timeout(timeoutNanos, TimeUnit.NANOSECONDS);
            if (w0Var.hasDeadline()) {
                clearDeadline();
            }
            s5.g.a(1);
            throw th2;
        }
    }

    public void throwIfReached() {
        if (!Thread.currentThread().isInterrupted()) {
            if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    @NotNull
    public w0 timeout(long j6, @NotNull TimeUnit timeUnit) {
        s5.h.f(timeUnit, "unit");
        if (j6 >= 0) {
            this.timeoutNanos = timeUnit.toNanos(j6);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j6).toString());
    }

    public long timeoutNanos() {
        return this.timeoutNanos;
    }

    public void waitUntilNotified(@NotNull Object obj) {
        s5.h.f(obj, "monitor");
        try {
            boolean hasDeadline = hasDeadline();
            long timeoutNanos = timeoutNanos();
            if (!hasDeadline && timeoutNanos == 0) {
                obj.wait();
                return;
            }
            long nanoTime = System.nanoTime();
            if (hasDeadline && timeoutNanos != 0) {
                timeoutNanos = Math.min(timeoutNanos, deadlineNanoTime() - nanoTime);
            } else if (hasDeadline) {
                timeoutNanos = deadlineNanoTime() - nanoTime;
            }
            if (timeoutNanos > 0) {
                Object obj2 = this.cancelMark;
                long j6 = timeoutNanos / 1000000;
                Long.signum(j6);
                obj.wait(j6, (int) (timeoutNanos - (1000000 * j6)));
                if (System.nanoTime() - nanoTime < timeoutNanos || this.cancelMark != obj2) {
                    return;
                } else {
                    throw new InterruptedIOException("timeout");
                }
            }
            throw new InterruptedIOException("timeout");
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    @NotNull
    public w0 deadlineNanoTime(long j6) {
        this.hasDeadline = true;
        this.deadlineNanoTime = j6;
        return this;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends w0 {
        a() {
        }

        @Override // okio.w0
        public w0 timeout(long j6, TimeUnit timeUnit) {
            s5.h.f(timeUnit, "unit");
            return this;
        }

        @Override // okio.w0
        public void throwIfReached() {
        }

        @Override // okio.w0
        public w0 deadlineNanoTime(long j6) {
            return this;
        }
    }
}
