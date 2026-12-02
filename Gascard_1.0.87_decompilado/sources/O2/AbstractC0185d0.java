package O2;

import B.AbstractC0025m0;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0185d0 extends AbstractC0305p0 implements InterfaceFutureC0275m0 {

    /* renamed from: Q, reason: collision with root package name */
    public static final boolean f2780Q;

    /* renamed from: X, reason: collision with root package name */
    public static final C0265l0 f2781X;

    /* renamed from: Y, reason: collision with root package name */
    public static final AbstractC0300o5 f2782Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final Object f2783Z;

    /* renamed from: H, reason: collision with root package name */
    public volatile Object f2784H;

    /* renamed from: L, reason: collision with root package name */
    public volatile V f2785L;

    /* renamed from: M, reason: collision with root package name */
    public volatile C0175c0 f2786M;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [O2.o5] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    static {
        boolean z3;
        Throwable th;
        Throwable th2;
        ?? w6;
        try {
            z3 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z3 = false;
        }
        f2780Q = z3;
        f2781X = new C0265l0(AbstractC0185d0.class);
        try {
            th = null;
            th2 = null;
            w6 = new Object();
        } catch (Error | Exception e5) {
            try {
                th = null;
                th2 = e5;
                w6 = new W(AtomicReferenceFieldUpdater.newUpdater(C0175c0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C0175c0.class, C0175c0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0185d0.class, C0175c0.class, "M"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0185d0.class, V.class, "L"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0185d0.class, Object.class, "H"));
            } catch (Error | Exception e6) {
                th = e6;
                th2 = e5;
                w6 = new Object();
            }
        }
        f2782Y = w6;
        if (th != null) {
            C0265l0 c0265l0 = f2781X;
            Logger a6 = c0265l0.a();
            Level level = Level.SEVERE;
            a6.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            c0265l0.a().logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        f2783Z = new Object();
    }

    public static void e(AbstractC0185d0 abstractC0185d0) {
        for (C0175c0 b6 = f2782Y.b(abstractC0185d0); b6 != null; b6 = b6.f2770b) {
            Thread thread = b6.f2769a;
            if (thread != null) {
                b6.f2769a = null;
                LockSupport.unpark(thread);
            }
        }
        abstractC0185d0.c();
        V a6 = f2782Y.a(abstractC0185d0);
        V v6 = null;
        while (a6 != null) {
            V v7 = a6.f2664c;
            a6.f2664c = v6;
            v6 = a6;
            a6 = v7;
        }
        while (v6 != null) {
            Runnable runnable = v6.f2662a;
            V v8 = v6.f2664c;
            Objects.requireNonNull(runnable);
            if (!(runnable instanceof X)) {
                Executor executor = v6.f2663b;
                Objects.requireNonNull(executor);
                f(runnable, executor);
                v6 = v8;
            } else {
                throw null;
            }
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e5) {
            f2781X.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e5);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof S)) {
            if (!(obj instanceof U)) {
                if (obj == f2783Z) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((U) obj).f2647a);
        }
        Throwable th = ((S) obj).f2612b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String b() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        boolean z4;
        S s6;
        S s7;
        Object obj = this.f2784H;
        boolean z6 = obj instanceof X;
        if (obj == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z6 | z4) {
            if (f2780Q) {
                s7 = new S(new CancellationException("Future.cancel() was called."), z3);
            } else {
                if (z3) {
                    s6 = S.f2609c;
                } else {
                    s6 = S.f2610d;
                }
                s7 = s6;
                Objects.requireNonNull(s7);
            }
            while (!f2782Y.f(this, obj, s7)) {
                obj = this.f2784H;
                if (!(obj instanceof X)) {
                }
            }
            e(this);
            if (!(obj instanceof X)) {
                return true;
            }
            throw null;
        }
        return false;
    }

    public final void d(StringBuilder sb) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z3 = true;
                } catch (Throwable th) {
                    if (z3) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e5) {
                sb.append("FAILURE, cause=[");
                sb.append(e5.getCause());
                sb.append("]");
                return;
            } catch (Exception e6) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e6.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    public final void g(C0175c0 c0175c0) {
        c0175c0.f2769a = null;
        while (true) {
            C0175c0 c0175c02 = this.f2786M;
            if (c0175c02 != C0175c0.f2768c) {
                C0175c0 c0175c03 = null;
                while (c0175c02 != null) {
                    C0175c0 c0175c04 = c0175c02.f2770b;
                    if (c0175c02.f2769a != null) {
                        c0175c03 = c0175c02;
                    } else if (c0175c03 != null) {
                        c0175c03.f2770b = c0175c04;
                        if (c0175c03.f2769a == null) {
                            break;
                        }
                    } else if (!f2782Y.g(this, c0175c02, c0175c04)) {
                        break;
                    }
                    c0175c02 = c0175c04;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        C0175c0 c0175c0 = C0175c0.f2768c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f2784H;
            if ((obj2 != null) & (!(obj2 instanceof X))) {
                return h(obj2);
            }
            C0175c0 c0175c02 = this.f2786M;
            if (c0175c02 != c0175c0) {
                C0175c0 c0175c03 = new C0175c0();
                do {
                    AbstractC0300o5 abstractC0300o5 = f2782Y;
                    abstractC0300o5.c(c0175c03, c0175c02);
                    if (abstractC0300o5.g(this, c0175c02, c0175c03)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f2784H;
                            } else {
                                g(c0175c03);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof X))));
                        return h(obj);
                    }
                    c0175c02 = this.f2786M;
                } while (c0175c02 != c0175c0);
            }
            Object obj3 = this.f2784H;
            Objects.requireNonNull(obj3);
            return h(obj3);
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f2784H instanceof S;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z3;
        Object obj = this.f2784H;
        boolean z4 = obj instanceof X;
        if (obj != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        return z3 & (!z4);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String concat;
        boolean z3;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.f2784H instanceof S) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            d(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            if (this.f2784H instanceof X) {
                sb.append(", setFuture=[");
                try {
                    sb.append((Object) null);
                } catch (Exception | StackOverflowError e5) {
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e5.getClass());
                }
                sb.append("]");
            } else {
                try {
                    concat = b();
                } catch (Exception | StackOverflowError e6) {
                    concat = "Exception thrown from implementation: ".concat(String.valueOf(e6.getClass()));
                }
                if (concat != null) {
                    if (!concat.isEmpty()) {
                        z3 = false;
                        if (z3) {
                            concat = null;
                        }
                        if (concat != null) {
                            sb.append(", info=[");
                            sb.append(concat);
                            sb.append("]");
                        }
                    }
                }
                z3 = true;
                if (z3) {
                }
                if (concat != null) {
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                d(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        boolean z3;
        long j6;
        C0175c0 c0175c0 = C0175c0.f2768c;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.f2784H;
            if ((obj != null) & (!(obj instanceof X))) {
                return h(obj);
            }
            long j7 = 0;
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C0175c0 c0175c02 = this.f2786M;
                if (c0175c02 != c0175c0) {
                    C0175c0 c0175c03 = new C0175c0();
                    z3 = true;
                    while (true) {
                        AbstractC0300o5 abstractC0300o5 = f2782Y;
                        abstractC0300o5.c(c0175c03, c0175c02);
                        if (abstractC0300o5.g(this, c0175c02, c0175c03)) {
                            j6 = j7;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f2784H;
                                    if ((obj2 != null) & (!(obj2 instanceof X))) {
                                        return h(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    g(c0175c03);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(c0175c03);
                        } else {
                            long j8 = j7;
                            c0175c02 = this.f2786M;
                            if (c0175c02 == c0175c0) {
                                break;
                            }
                            j7 = j8;
                        }
                    }
                }
                Object obj3 = this.f2784H;
                Objects.requireNonNull(obj3);
                return h(obj3);
            }
            z3 = true;
            j6 = 0;
            while (nanos > j6) {
                Object obj4 = this.f2784H;
                if ((obj4 != null ? z3 : false) & (!(obj4 instanceof X))) {
                    return h(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String abstractC0185d0 = toString();
            String obj5 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj5.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j6) {
                String concat = str.concat(" (plus ");
                long j9 = -nanos;
                long convert = timeUnit.convert(j9, TimeUnit.NANOSECONDS);
                long nanos2 = j9 - timeUnit.toNanos(convert);
                if (convert != j6 && nanos2 <= 1000) {
                    z3 = false;
                }
                if (convert > j6) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z3) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z3) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(AbstractC0025m0.m(str, " for ", abstractC0185d0));
        }
        throw new InterruptedException();
    }

    public void c() {
    }
}
