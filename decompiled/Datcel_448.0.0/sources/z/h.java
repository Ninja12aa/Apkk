package z;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public abstract class h implements Future {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f17893d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f17894e = Logger.getLogger(h.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public static final u2.i f17895f;

    /* renamed from: t, reason: collision with root package name */
    public static final Object f17896t;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f17897a;

    /* renamed from: b, reason: collision with root package name */
    public volatile d f17898b;

    /* renamed from: c, reason: collision with root package name */
    public volatile g f17899c;

    static {
        u2.i fVar;
        try {
            fVar = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            fVar = new f();
        }
        f17895f = fVar;
        if (th != null) {
            f17894e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f17896t = new Object();
    }

    public static void c(h hVar) {
        g gVar;
        d dVar;
        do {
            gVar = hVar.f17899c;
        } while (!f17895f.h(hVar, gVar, g.f17890c));
        while (gVar != null) {
            Thread thread = gVar.f17891a;
            if (thread != null) {
                gVar.f17891a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f17892b;
        }
        hVar.b();
        do {
            dVar = hVar.f17898b;
        } while (!f17895f.f(hVar, dVar, d.f17883b));
        d dVar2 = null;
        while (dVar != null) {
            d dVar3 = dVar.f17884a;
            dVar.f17884a = dVar2;
            dVar2 = dVar;
            dVar = dVar3;
        }
        while (dVar2 != null) {
            dVar2 = dVar2.f17884a;
            try {
                throw null;
            } catch (RuntimeException e9) {
                f17894e.log(Level.SEVERE, "RuntimeException while executing runnable " + ((Object) null) + " with executor null", (Throwable) e9);
            }
        }
    }

    public static Object d(Object obj) {
        if (obj instanceof C1549a) {
            CancellationException cancellationException = ((C1549a) obj).f17881b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f17882a);
        }
        if (obj == f17896t) {
            return null;
        }
        return obj;
    }

    public static Object i(h hVar) {
        Object obj;
        boolean z8 = false;
        while (true) {
            try {
                obj = hVar.get();
                break;
            } catch (InterruptedException unused) {
                z8 = true;
            } catch (Throwable th) {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object i9 = i(this);
            sb.append("SUCCESS, result=[");
            sb.append(i9 == this ? "this future" : String.valueOf(i9));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e9) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e9.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e10) {
            sb.append("FAILURE, cause=[");
            sb.append(e10.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        Object obj = this.f17897a;
        if (obj != null) {
            return false;
        }
        if (!f17895f.g(this, obj, f17893d ? new C1549a(z8, new CancellationException("Future.cancel() was called.")) : z8 ? C1549a.f17878c : C1549a.f17879d)) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j9, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j9);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f17897a;
        if (obj != null) {
            return d(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            g gVar = this.f17899c;
            g gVar2 = g.f17890c;
            if (gVar != gVar2) {
                g gVar3 = new g();
                do {
                    u2.i iVar = f17895f;
                    iVar.A(gVar3, gVar);
                    if (iVar.h(this, gVar, gVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                k(gVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f17897a;
                            if (obj2 != null) {
                                return d(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        k(gVar3);
                    } else {
                        gVar = this.f17899c;
                    }
                } while (gVar != gVar2);
            }
            return d(this.f17897a);
        }
        while (nanos > 0) {
            Object obj3 = this.f17897a;
            if (obj3 != null) {
                return d(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String hVar = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j9 + StringUtils.SPACE + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String c3 = AbstractC1330t.c(str, " (plus ");
            long j10 = -nanos;
            long convert = timeUnit.convert(j10, TimeUnit.NANOSECONDS);
            long nanos2 = j10 - timeUnit.toNanos(convert);
            boolean z8 = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str2 = c3 + convert + StringUtils.SPACE + lowerCase;
                if (z8) {
                    str2 = AbstractC1330t.c(str2, ",");
                }
                c3 = AbstractC1330t.c(str2, StringUtils.SPACE);
            }
            if (z8) {
                c3 = c3 + nanos2 + " nanoseconds ";
            }
            str = AbstractC1330t.c(c3, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC1330t.c(str, " but future completed as timeout expired"));
        }
        throw new TimeoutException(AbstractC1330t.d(str, " for ", hVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f17897a instanceof C1549a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f17897a != null;
    }

    public final void k(g gVar) {
        gVar.f17891a = null;
        while (true) {
            g gVar2 = this.f17899c;
            if (gVar2 == g.f17890c) {
                return;
            }
            g gVar3 = null;
            while (gVar2 != null) {
                g gVar4 = gVar2.f17892b;
                if (gVar2.f17891a != null) {
                    gVar3 = gVar2;
                } else if (gVar3 != null) {
                    gVar3.f17892b = gVar4;
                    if (gVar3.f17891a == null) {
                        break;
                    }
                } else if (!f17895f.h(this, gVar2, gVar4)) {
                    break;
                }
                gVar2 = gVar4;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f17897a instanceof C1549a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e9) {
                str = "Exception thrown from implementation: " + e9.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f17897a;
            if (obj2 != null) {
                return d(obj2);
            }
            g gVar = this.f17899c;
            g gVar2 = g.f17890c;
            if (gVar != gVar2) {
                g gVar3 = new g();
                do {
                    u2.i iVar = f17895f;
                    iVar.A(gVar3, gVar);
                    if (iVar.h(this, gVar, gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f17897a;
                            } else {
                                k(gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return d(obj);
                    }
                    gVar = this.f17899c;
                } while (gVar != gVar2);
            }
            return d(this.f17897a);
        }
        throw new InterruptedException();
    }
}
