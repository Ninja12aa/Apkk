package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c extends w0 {
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int STATE_CANCELED = 3;
    private static final int STATE_IDLE = 0;
    private static final int STATE_IN_QUEUE = 1;
    private static final int STATE_TIMED_OUT = 2;
    private static final int TIMEOUT_WRITE_SIZE = 65536;

    @NotNull
    private static final Condition condition;

    @Nullable
    private static c idleSentinel;

    @NotNull
    private static final ReentrantLock lock;

    @JvmField
    public int index = -1;
    private int state;
    private long timeoutAt;

    @NotNull
    private static final a Companion = new a(null);

    @NotNull
    private static final q0 queue = new q0();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(c cVar, long j6, boolean z6) {
            if (d() == null) {
                h(new c());
                new b().start();
            }
            long nanoTime = System.nanoTime();
            if (j6 != 0 && z6) {
                cVar.timeoutAt = nanoTime + Math.min(j6, cVar.deadlineNanoTime() - nanoTime);
            } else if (j6 != 0) {
                cVar.timeoutAt = nanoTime + j6;
            } else if (z6) {
                cVar.timeoutAt = cVar.deadlineNanoTime();
            } else {
                throw new AssertionError();
            }
            f().a(cVar);
            if (cVar.index == 1) {
                c().signal();
            }
        }

        public final c b() {
            c b7 = f().b();
            if (b7 == null) {
                long nanoTime = System.nanoTime();
                c().await(c.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
                if (f().b() != null || System.nanoTime() - nanoTime < c.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return d();
            }
            long remainingNanos$okio = b7.remainingNanos$okio(System.nanoTime());
            if (remainingNanos$okio > 0) {
                c().await(remainingNanos$okio, TimeUnit.NANOSECONDS);
                return null;
            }
            f().e(b7);
            b7.state = 2;
            return b7;
        }

        public final Condition c() {
            return c.condition;
        }

        public final c d() {
            return c.idleSentinel;
        }

        public final ReentrantLock e() {
            return c.lock;
        }

        public final q0 f() {
            return c.queue;
        }

        public final void h(c cVar) {
            c.idleSentinel = cVar;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock e6;
            c b7;
            while (true) {
                try {
                    e6 = c.Companion.e();
                    e6.lock();
                    try {
                        b7 = c.Companion.b();
                    } finally {
                        e6.unlock();
                    }
                } catch (InterruptedException unused) {
                }
                if (b7 == c.Companion.d()) {
                    c.Companion.h(null);
                    return;
                }
                g5.r rVar = g5.r.f11914a;
                e6.unlock();
                if (b7 != null) {
                    b7.timedOut();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: okio.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0162c implements Sink {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Sink f14163e;

        C0162c(Sink sink) {
            this.f14163e = sink;
        }

        @Override // okio.Sink
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c timeout() {
            return c.this;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            c cVar = c.this;
            Sink sink = this.f14163e;
            cVar.enter();
            try {
                sink.close();
                g5.r rVar = g5.r.f11914a;
                if (!cVar.exit()) {
                } else {
                    throw cVar.access$newTimeoutException(null);
                }
            } catch (IOException e6) {
                if (!cVar.exit()) {
                    throw e6;
                }
                throw cVar.access$newTimeoutException(e6);
            } finally {
                cVar.exit();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() {
            c cVar = c.this;
            Sink sink = this.f14163e;
            cVar.enter();
            try {
                sink.flush();
                g5.r rVar = g5.r.f11914a;
                if (!cVar.exit()) {
                } else {
                    throw cVar.access$newTimeoutException(null);
                }
            } catch (IOException e6) {
                if (!cVar.exit()) {
                    throw e6;
                }
                throw cVar.access$newTimeoutException(e6);
            } finally {
                cVar.exit();
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f14163e + ')';
        }

        @Override // okio.Sink
        public void write(e eVar, long j6) {
            s5.h.f(eVar, "source");
            okio.b.b(eVar.size(), 0L, j6);
            while (true) {
                long j7 = 0;
                if (j6 > 0) {
                    t0 t0Var = eVar.f14166b;
                    s5.h.c(t0Var);
                    while (true) {
                        if (j7 >= 65536) {
                            break;
                        }
                        j7 += t0Var.f14248c - t0Var.f14247b;
                        if (j7 >= j6) {
                            j7 = j6;
                            break;
                        } else {
                            t0Var = t0Var.f14251f;
                            s5.h.c(t0Var);
                        }
                    }
                    c cVar = c.this;
                    Sink sink = this.f14163e;
                    cVar.enter();
                    try {
                        try {
                            sink.write(eVar, j7);
                            g5.r rVar = g5.r.f11914a;
                            if (!cVar.exit()) {
                                j6 -= j7;
                            } else {
                                throw cVar.access$newTimeoutException(null);
                            }
                        } catch (IOException e6) {
                            if (!cVar.exit()) {
                                throw e6;
                            }
                            throw cVar.access$newTimeoutException(e6);
                        }
                    } catch (Throwable th) {
                        cVar.exit();
                        throw th;
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d implements Source {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Source f14165e;

        d(Source source) {
            this.f14165e = source;
        }

        @Override // okio.Source
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c timeout() {
            return c.this;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            c cVar = c.this;
            Source source = this.f14165e;
            cVar.enter();
            try {
                source.close();
                g5.r rVar = g5.r.f11914a;
                if (!cVar.exit()) {
                } else {
                    throw cVar.access$newTimeoutException(null);
                }
            } catch (IOException e6) {
                if (!cVar.exit()) {
                    throw e6;
                }
                throw cVar.access$newTimeoutException(e6);
            } finally {
                cVar.exit();
            }
        }

        @Override // okio.Source
        public long read(e eVar, long j6) {
            s5.h.f(eVar, "sink");
            c cVar = c.this;
            Source source = this.f14165e;
            cVar.enter();
            try {
                long read = source.read(eVar, j6);
                if (!cVar.exit()) {
                    return read;
                }
                throw cVar.access$newTimeoutException(null);
            } catch (IOException e6) {
                if (!cVar.exit()) {
                    throw e6;
                }
                throw cVar.access$newTimeoutException(e6);
            } finally {
                cVar.exit();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f14165e + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        s5.h.e(newCondition, "newCondition(...)");
        condition = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    @PublishedApi
    @NotNull
    public final IOException access$newTimeoutException(@Nullable IOException iOException) {
        return newTimeoutException(iOException);
    }

    @Override // okio.w0
    public void cancel() {
        super.cancel();
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            if (this.state == 1) {
                queue.e(this);
                this.state = 3;
            }
            g5.r rVar = g5.r.f11914a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void enter() {
        long timeoutNanos = timeoutNanos();
        boolean hasDeadline = hasDeadline();
        if (timeoutNanos == 0 && !hasDeadline) {
            return;
        }
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            if (this.state == 0) {
                this.state = 1;
                Companion.g(this, timeoutNanos, hasDeadline);
                g5.r rVar = g5.r.f11914a;
                return;
            }
            throw new IllegalStateException("Unbalanced enter/exit");
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean exit() {
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            int i6 = this.state;
            boolean z6 = false;
            this.state = 0;
            if (i6 == 1) {
                queue.e(this);
                return false;
            }
            if (i6 == 2) {
                z6 = true;
            }
            return z6;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    protected IOException newTimeoutException(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final long remainingNanos$okio(long j6) {
        return this.timeoutAt - j6;
    }

    @NotNull
    public final Sink sink(@NotNull Sink sink) {
        s5.h.f(sink, "sink");
        return new C0162c(sink);
    }

    @NotNull
    public final Source source(@NotNull Source source) {
        s5.h.f(source, "source");
        return new d(source);
    }

    public final <T> T withTimeout(@NotNull Function0<? extends T> function0) {
        s5.h.f(function0, "block");
        enter();
        try {
            try {
                T t6 = (T) function0.invoke();
                s5.g.b(1);
                if (!exit()) {
                    s5.g.a(1);
                    return t6;
                }
                throw access$newTimeoutException(null);
            } catch (IOException e6) {
                if (!exit()) {
                    throw e6;
                }
                throw access$newTimeoutException(e6);
            }
        } catch (Throwable th) {
            s5.g.b(1);
            exit();
            s5.g.a(1);
            throw th;
        }
    }

    protected void timedOut() {
    }
}
