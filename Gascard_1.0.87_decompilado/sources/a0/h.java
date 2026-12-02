package a0;

import B.AbstractC0025m0;
import O2.Z5;
import d3.InterfaceFutureC0908a;
import java.util.Locale;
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
/* loaded from: classes.dex */
public abstract class h implements InterfaceFutureC0908a {

    /* renamed from: Q, reason: collision with root package name */
    public static final boolean f5377Q = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: X, reason: collision with root package name */
    public static final Logger f5378X = Logger.getLogger(h.class.getName());

    /* renamed from: Y, reason: collision with root package name */
    public static final Z5 f5379Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final Object f5380Z;

    /* renamed from: H, reason: collision with root package name */
    public volatile Object f5381H;

    /* renamed from: L, reason: collision with root package name */
    public volatile d f5382L;

    /* renamed from: M, reason: collision with root package name */
    public volatile g f5383M;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [O2.Z5] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    static {
        ?? r32;
        try {
            th = null;
            r32 = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "M"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "L"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "H"));
        } catch (Throwable th) {
            th = th;
            r32 = new Object();
        }
        f5379Y = r32;
        if (th != null) {
            f5378X.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5380Z = new Object();
    }

    public static void d(h hVar) {
        g gVar;
        d dVar;
        d dVar2;
        d dVar3;
        do {
            gVar = hVar.f5383M;
        } while (!f5379Y.c(hVar, gVar, g.f5374c));
        while (true) {
            dVar = null;
            if (gVar == null) {
                break;
            }
            Thread thread = gVar.f5375a;
            if (thread != null) {
                gVar.f5375a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f5376b;
        }
        hVar.c();
        do {
            dVar2 = hVar.f5382L;
        } while (!f5379Y.a(hVar, dVar2, d.f5365d));
        while (true) {
            dVar3 = dVar;
            dVar = dVar2;
            if (dVar == null) {
                break;
            }
            dVar2 = dVar.f5368c;
            dVar.f5368c = dVar3;
        }
        while (dVar3 != null) {
            d dVar4 = dVar3.f5368c;
            e(dVar3.f5366a, dVar3.f5367b);
            dVar3 = dVar4;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e5) {
            f5378X.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e5);
        }
    }

    public static Object f(Object obj) {
        if (!(obj instanceof C0658a)) {
            if (!(obj instanceof c)) {
                if (obj == f5380Z) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f5364a);
        }
        Throwable th = ((C0658a) obj).f5363b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    public static Object g(h hVar) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = hVar.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // d3.InterfaceFutureC0908a
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        d dVar = this.f5382L;
        d dVar2 = d.f5365d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f5368c = dVar;
                if (f5379Y.a(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.f5382L;
                }
            } while (dVar != dVar2);
        }
        e(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        String valueOf;
        try {
            Object g6 = g(this);
            sb.append("SUCCESS, result=[");
            if (g6 == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(g6);
            }
            sb.append(valueOf);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e5) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e5.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e6) {
            sb.append("FAILURE, cause=[");
            sb.append(e6.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        boolean z4;
        C0658a c0658a;
        Object obj = this.f5381H;
        if (obj == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            if (f5377Q) {
                c0658a = new C0658a(new CancellationException("Future.cancel() was called."), z3);
            } else if (z3) {
                c0658a = C0658a.f5360c;
            } else {
                c0658a = C0658a.f5361d;
            }
            if (f5379Y.b(this, obj, c0658a)) {
                d(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        g gVar = g.f5374c;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.f5381H;
            if (obj != null) {
                return f(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                g gVar2 = this.f5383M;
                if (gVar2 != gVar) {
                    g gVar3 = new g();
                    do {
                        Z5 z52 = f5379Y;
                        z52.d(gVar3, gVar2);
                        if (z52.c(this, gVar2, gVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f5381H;
                                    if (obj2 != null) {
                                        return f(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    i(gVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            i(gVar3);
                        } else {
                            gVar2 = this.f5383M;
                        }
                    } while (gVar2 != gVar);
                }
                return f(this.f5381H);
            }
            while (nanos > 0) {
                Object obj3 = this.f5381H;
                if (obj3 != null) {
                    return f(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String hVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String l4 = AbstractC0025m0.l(str, " (plus ");
                long j6 = -nanos;
                long convert = timeUnit.convert(j6, TimeUnit.NANOSECONDS);
                long nanos2 = j6 - timeUnit.toNanos(convert);
                boolean z3 = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str2 = l4 + convert + " " + lowerCase;
                    if (z3) {
                        str2 = AbstractC0025m0.l(str2, ",");
                    }
                    l4 = AbstractC0025m0.l(str2, " ");
                }
                if (z3) {
                    l4 = l4 + nanos2 + " nanoseconds ";
                }
                str = AbstractC0025m0.l(l4, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(AbstractC0025m0.l(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(AbstractC0025m0.m(str, " for ", hVar));
        }
        throw new InterruptedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String h() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    public final void i(g gVar) {
        gVar.f5375a = null;
        while (true) {
            g gVar2 = this.f5383M;
            if (gVar2 != g.f5374c) {
                g gVar3 = null;
                while (gVar2 != null) {
                    g gVar4 = gVar2.f5376b;
                    if (gVar2.f5375a != null) {
                        gVar3 = gVar2;
                    } else if (gVar3 != null) {
                        gVar3.f5376b = gVar4;
                        if (gVar3.f5375a == null) {
                            break;
                        }
                    } else if (!f5379Y.c(this, gVar2, gVar4)) {
                        break;
                    }
                    gVar2 = gVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5381H instanceof C0658a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.f5381H != null) {
            return true;
        }
        return false;
    }

    public boolean j(Object obj) {
        if (obj == null) {
            obj = f5380Z;
        }
        if (f5379Y.b(this, null, obj)) {
            d(this);
            return true;
        }
        return false;
    }

    public boolean k(Throwable th) {
        th.getClass();
        if (f5379Y.b(this, null, new c(th))) {
            d(this);
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f5381H instanceof C0658a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                str = h();
            } catch (RuntimeException e5) {
                str = "Exception thrown from implementation: " + e5.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        g gVar = g.f5374c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5381H;
            if (obj2 != null) {
                return f(obj2);
            }
            g gVar2 = this.f5383M;
            if (gVar2 != gVar) {
                g gVar3 = new g();
                do {
                    Z5 z52 = f5379Y;
                    z52.d(gVar3, gVar2);
                    if (z52.c(this, gVar2, gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5381H;
                            } else {
                                i(gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    gVar2 = this.f5383M;
                } while (gVar2 != gVar);
            }
            return f(this.f5381H);
        }
        throw new InterruptedException();
    }
}
