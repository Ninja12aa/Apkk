package r3;

import B.AbstractC0020i;
import X2.E4;
import Y2.AbstractC0474m0;
import com.google.common.util.concurrent.ListenableFuture;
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
import s3.AbstractC1733a;

/* loaded from: classes.dex */
public abstract class r extends AbstractC1733a implements ListenableFuture {

    /* renamed from: V, reason: collision with root package name */
    public static final boolean f11683V;

    /* renamed from: W, reason: collision with root package name */
    public static final Q f11684W;

    /* renamed from: X, reason: collision with root package name */
    public static final AbstractC0474m0 f11685X;

    /* renamed from: Y, reason: collision with root package name */
    public static final Object f11686Y;

    /* renamed from: S, reason: collision with root package name */
    public volatile Object f11687S;

    /* renamed from: T, reason: collision with root package name */
    public volatile C1703g f11688T;

    /* renamed from: U, reason: collision with root package name */
    public volatile C1713q f11689U;

    static {
        boolean z2;
        Throwable th;
        AbstractC0474m0 c1705i;
        try {
            z2 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z2 = false;
        }
        f11683V = z2;
        f11684W = new Q(r.class);
        Throwable th2 = null;
        try {
            c1705i = new C1712p();
            th = null;
        } catch (Error | Exception e6) {
            th = e6;
            try {
                c1705i = new C1700d(AtomicReferenceFieldUpdater.newUpdater(C1713q.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1713q.class, C1713q.class, "b"), AtomicReferenceFieldUpdater.newUpdater(r.class, C1713q.class, "U"), AtomicReferenceFieldUpdater.newUpdater(r.class, C1703g.class, "T"), AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "S"));
            } catch (Error | Exception e7) {
                th2 = e7;
                c1705i = new C1705i();
            }
        }
        f11685X = c1705i;
        if (th2 != null) {
            Q q2 = f11684W;
            Logger a3 = q2.a();
            Level level = Level.SEVERE;
            a3.log(level, "UnsafeAtomicHelper is broken!", th);
            q2.a().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
        f11686Y = new Object();
    }

    public static void e(r rVar, boolean z2) {
        C1703g c1703g = null;
        while (true) {
            rVar.getClass();
            for (C1713q e6 = f11685X.e(rVar); e6 != null; e6 = e6.f11682b) {
                Thread thread = e6.f11681a;
                if (thread != null) {
                    e6.f11681a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z2) {
                rVar.j();
                z2 = false;
            }
            rVar.c();
            C1703g c1703g2 = c1703g;
            C1703g d4 = f11685X.d(rVar);
            C1703g c1703g3 = c1703g2;
            while (d4 != null) {
                C1703g c1703g4 = d4.f11671c;
                d4.f11671c = c1703g3;
                c1703g3 = d4;
                d4 = c1703g4;
            }
            while (c1703g3 != null) {
                c1703g = c1703g3.f11671c;
                Runnable runnable = c1703g3.f11669a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC1704h) {
                    RunnableC1704h runnableC1704h = (RunnableC1704h) runnable;
                    rVar = runnableC1704h.f11672S;
                    if (rVar.f11687S == runnableC1704h) {
                        if (f11685X.b(rVar, runnableC1704h, h(runnableC1704h.f11673T))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c1703g3.f11670b;
                    Objects.requireNonNull(executor);
                    f(runnable, executor);
                }
                c1703g3 = c1703g;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e6) {
            f11684W.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e6);
        }
    }

    public static Object g(Object obj) {
        if (obj instanceof C1701e) {
            RuntimeException runtimeException = ((C1701e) obj).f11665b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof C1702f) {
            throw new ExecutionException(((C1702f) obj).f11667a);
        }
        if (obj == f11686Y) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(ListenableFuture listenableFuture) {
        Throwable a3;
        if (listenableFuture instanceof InterfaceC1706j) {
            Object obj = ((r) listenableFuture).f11687S;
            if (obj instanceof C1701e) {
                C1701e c1701e = (C1701e) obj;
                if (c1701e.f11664a) {
                    obj = c1701e.f11665b != null ? new C1701e(false, c1701e.f11665b) : C1701e.f11663d;
                }
            }
            Objects.requireNonNull(obj);
            return obj;
        }
        if ((listenableFuture instanceof AbstractC1733a) && (a3 = ((AbstractC1733a) listenableFuture).a()) != null) {
            return new C1702f(a3);
        }
        boolean isCancelled = listenableFuture.isCancelled();
        if ((!f11683V) && isCancelled) {
            C1701e c1701e2 = C1701e.f11663d;
            Objects.requireNonNull(c1701e2);
            return c1701e2;
        }
        try {
            try {
                try {
                    Object i5 = i(listenableFuture);
                    if (!isCancelled) {
                        return i5 == null ? f11686Y : i5;
                    }
                    return new C1701e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture));
                } catch (Error | Exception e6) {
                    e = e6;
                    return new C1702f(e);
                }
            } catch (Error e7) {
                e = e7;
                return new C1702f(e);
            }
        } catch (CancellationException e8) {
            if (isCancelled) {
                return new C1701e(false, e8);
            }
            return new C1702f(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e8));
        } catch (ExecutionException e9) {
            if (!isCancelled) {
                return new C1702f(e9.getCause());
            }
            return new C1701e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture, e9));
        }
    }

    public static Object i(ListenableFuture listenableFuture) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = listenableFuture.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // s3.AbstractC1733a
    public final Throwable a() {
        if (!(this instanceof InterfaceC1706j)) {
            return null;
        }
        Object obj = this.f11687S;
        if (obj instanceof C1702f) {
            return ((C1702f) obj).f11667a;
        }
        return null;
    }

    public void addListener(Runnable runnable, Executor executor) {
        C1703g c1703g;
        C1703g c1703g2;
        E4.f(executor, "Executor was null.");
        if (!isDone() && (c1703g = this.f11688T) != (c1703g2 = C1703g.f11668d)) {
            C1703g c1703g3 = new C1703g(runnable, executor);
            do {
                c1703g3.f11671c = c1703g;
                if (f11685X.a(this, c1703g, c1703g3)) {
                    return;
                } else {
                    c1703g = this.f11688T;
                }
            } while (c1703g != c1703g2);
        }
        f(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object i5 = i(this);
            sb.append("SUCCESS, result=[");
            d(sb, i5);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e6) {
            sb.append("FAILURE, cause=[");
            sb.append(e6.getCause());
            sb.append("]");
        } catch (Exception e7) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e7.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f11687S
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r2
        L9:
            boolean r4 = r0 instanceof r3.RunnableC1704h
            r3 = r3 | r4
            if (r3 == 0) goto L5e
            boolean r3 = r3.r.f11683V
            if (r3 == 0) goto L1f
            r3.e r3 = new r3.e
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r8, r4)
            goto L29
        L1f:
            if (r8 == 0) goto L24
            r3.e r3 = r3.C1701e.f11662c
            goto L26
        L24:
            r3.e r3 = r3.C1701e.f11663d
        L26:
            java.util.Objects.requireNonNull(r3)
        L29:
            r4 = r7
            r5 = r2
        L2b:
            Y2.m0 r6 = r3.r.f11685X
            boolean r6 = r6.b(r4, r0, r3)
            if (r6 == 0) goto L57
            e(r4, r8)
            boolean r4 = r0 instanceof r3.RunnableC1704h
            if (r4 == 0) goto L56
            r3.h r0 = (r3.RunnableC1704h) r0
            com.google.common.util.concurrent.ListenableFuture r0 = r0.f11673T
            boolean r4 = r0 instanceof r3.InterfaceC1706j
            if (r4 == 0) goto L53
            r4 = r0
            r3.r r4 = (r3.r) r4
            java.lang.Object r0 = r4.f11687S
            if (r0 != 0) goto L4b
            r5 = r1
            goto L4c
        L4b:
            r5 = r2
        L4c:
            boolean r6 = r0 instanceof r3.RunnableC1704h
            r5 = r5 | r6
            if (r5 == 0) goto L56
            r5 = r1
            goto L2b
        L53:
            r0.cancel(r8)
        L56:
            return r1
        L57:
            java.lang.Object r0 = r4.f11687S
            boolean r6 = r0 instanceof r3.RunnableC1704h
            if (r6 != 0) goto L2b
            return r5
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.r.cancel(boolean):boolean");
    }

    public final void d(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    public Object get(long j, TimeUnit timeUnit) {
        boolean z2;
        long j6;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f11687S;
        if ((obj != null) && (!(obj instanceof RunnableC1704h))) {
            return g(obj);
        }
        long j7 = 0;
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1713q c1713q = this.f11689U;
            C1713q c1713q2 = C1713q.f11680c;
            if (c1713q != c1713q2) {
                C1713q c1713q3 = new C1713q();
                z2 = true;
                while (true) {
                    AbstractC0474m0 abstractC0474m0 = f11685X;
                    abstractC0474m0.f(c1713q3, c1713q);
                    if (abstractC0474m0.c(this, c1713q, c1713q3)) {
                        j6 = j7;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                l(c1713q3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f11687S;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC1704h))) {
                                return g(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        l(c1713q3);
                    } else {
                        long j8 = j7;
                        c1713q = this.f11689U;
                        if (c1713q == c1713q2) {
                            break;
                        }
                        j7 = j8;
                    }
                }
            }
            Object obj3 = this.f11687S;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        z2 = true;
        j6 = 0;
        while (nanos > j6) {
            Object obj4 = this.f11687S;
            if ((obj4 != null ? z2 : false) && (!(obj4 instanceof RunnableC1704h))) {
                return g(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String rVar = toString();
        String obj5 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj5.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < j6) {
            String i5 = AbstractC0020i.i(str, " (plus ");
            long j9 = -nanos;
            long convert = timeUnit.convert(j9, TimeUnit.NANOSECONDS);
            long nanos2 = j9 - timeUnit.toNanos(convert);
            boolean z6 = (convert == j6 || nanos2 > 1000) ? z2 : false;
            if (convert > j6) {
                String str2 = i5 + convert + " " + lowerCase;
                if (z6) {
                    str2 = AbstractC0020i.i(str2, ",");
                }
                i5 = AbstractC0020i.i(str2, " ");
            }
            if (z6) {
                i5 = i5 + nanos2 + " nanoseconds ";
            }
            str = AbstractC0020i.i(i5, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC0020i.i(str, " but future completed as timeout expired"));
        }
        throw new TimeoutException(str + " for " + rVar);
    }

    public boolean isCancelled() {
        return this.f11687S instanceof C1701e;
    }

    public boolean isDone() {
        return (!(r0 instanceof RunnableC1704h)) & (this.f11687S != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String k() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void l(C1713q c1713q) {
        c1713q.f11681a = null;
        while (true) {
            C1713q c1713q2 = this.f11689U;
            if (c1713q2 == C1713q.f11680c) {
                return;
            }
            C1713q c1713q3 = null;
            while (c1713q2 != null) {
                C1713q c1713q4 = c1713q2.f11682b;
                if (c1713q2.f11681a != null) {
                    c1713q3 = c1713q2;
                } else if (c1713q3 != null) {
                    c1713q3.f11682b = c1713q4;
                    if (c1713q3.f11681a == null) {
                        break;
                    }
                } else if (!f11685X.c(this, c1713q2, c1713q4)) {
                    break;
                }
                c1713q2 = c1713q4;
            }
            return;
        }
    }

    public boolean m(Object obj) {
        if (obj == null) {
            obj = f11686Y;
        }
        if (!f11685X.b(this, null, obj)) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean n(Throwable th) {
        th.getClass();
        if (!f11685X.b(this, null, new C1702f(th))) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean o(ListenableFuture listenableFuture) {
        C1702f c1702f;
        listenableFuture.getClass();
        Object obj = this.f11687S;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (f11685X.b(this, null, h(listenableFuture))) {
                    e(this, false);
                    return true;
                }
                return false;
            }
            RunnableC1704h runnableC1704h = new RunnableC1704h(this, listenableFuture);
            if (f11685X.b(this, null, runnableC1704h)) {
                try {
                    listenableFuture.addListener(runnableC1704h, C.f11609S);
                    return true;
                } catch (Throwable th) {
                    try {
                        c1702f = new C1702f(th);
                    } catch (Error | Exception unused) {
                        c1702f = C1702f.f11666b;
                    }
                    f11685X.b(this, runnableC1704h, c1702f);
                    return true;
                }
            }
            obj = this.f11687S;
        }
        if (obj instanceof C1701e) {
            listenableFuture.cancel(((C1701e) obj).f11664a);
        }
        return false;
    }

    public final boolean p() {
        Object obj = this.f11687S;
        return (obj instanceof C1701e) && ((C1701e) obj).f11664a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r6.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto Lcf
        L50:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L5b
            r6.b(r0)
            goto Lcf
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.f11687S
            boolean r4 = r3 instanceof r3.RunnableC1704h
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L93
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            r3.h r3 = (r3.RunnableC1704h) r3
            com.google.common.util.concurrent.ListenableFuture r3 = r3.f11673T
            if (r3 != r6) goto L81
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.StackOverflowError -> L7d java.lang.Exception -> L7f
            goto L8f
        L7d:
            r3 = move-exception
            goto L85
        L7f:
            r3 = move-exception
            goto L85
        L81:
            r0.append(r3)     // Catch: java.lang.StackOverflowError -> L7d java.lang.Exception -> L7f
            goto L8f
        L85:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L8f:
            r0.append(r2)
            goto Lbf
        L93:
            java.lang.String r3 = r6.k()     // Catch: java.lang.StackOverflowError -> L9f java.lang.Exception -> La1
            boolean r4 = X2.D4.a(r3)     // Catch: java.lang.StackOverflowError -> L9f java.lang.Exception -> La1
            if (r4 == 0) goto Lb2
            r3 = 0
            goto Lb2
        L9f:
            r3 = move-exception
            goto La2
        La1:
            r3 = move-exception
        La2:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
        Lb2:
            if (r3 == 0) goto Lbf
            java.lang.String r4 = ", info=["
            r0.append(r4)
            r0.append(r3)
            r0.append(r2)
        Lbf:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto Lcf
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.b(r0)
        Lcf:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.r.toString():java.lang.String");
    }

    public void c() {
    }

    public void j() {
    }

    public Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f11687S;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC1704h))) {
                return g(obj2);
            }
            C1713q c1713q = this.f11689U;
            C1713q c1713q2 = C1713q.f11680c;
            if (c1713q != c1713q2) {
                C1713q c1713q3 = new C1713q();
                do {
                    AbstractC0474m0 abstractC0474m0 = f11685X;
                    abstractC0474m0.f(c1713q3, c1713q);
                    if (abstractC0474m0.c(this, c1713q, c1713q3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f11687S;
                            } else {
                                l(c1713q3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC1704h))));
                        return g(obj);
                    }
                    c1713q = this.f11689U;
                } while (c1713q != c1713q2);
            }
            Object obj3 = this.f11687S;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        throw new InterruptedException();
    }
}
