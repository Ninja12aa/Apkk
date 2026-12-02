package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import com.onesignal.NotificationBundleProcessor;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a implements ListenableFuture {

    /* renamed from: g, reason: collision with root package name */
    static final boolean f1866g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: h, reason: collision with root package name */
    private static final Logger f1867h = Logger.getLogger(a.class.getName());

    /* renamed from: i, reason: collision with root package name */
    static final b f1868i;

    /* renamed from: j, reason: collision with root package name */
    private static final Object f1869j;

    /* renamed from: b, reason: collision with root package name */
    volatile Object f1870b;

    /* renamed from: e, reason: collision with root package name */
    volatile e f1871e;

    /* renamed from: f, reason: collision with root package name */
    volatile h f1872f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, h hVar, h hVar2);

        abstract void d(h hVar, h hVar2);

        abstract void e(h hVar, Thread thread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: c, reason: collision with root package name */
        static final c f1873c;

        /* renamed from: d, reason: collision with root package name */
        static final c f1874d;

        /* renamed from: a, reason: collision with root package name */
        final boolean f1875a;

        /* renamed from: b, reason: collision with root package name */
        final Throwable f1876b;

        static {
            if (a.f1866g) {
                f1874d = null;
                f1873c = null;
            } else {
                f1874d = new c(false, null);
                f1873c = new c(true, null);
            }
        }

        c(boolean z6, Throwable th) {
            this.f1875a = z6;
            this.f1876b = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        final Throwable f1877a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: d, reason: collision with root package name */
        static final e f1878d = new e(null, null);

        /* renamed from: a, reason: collision with root package name */
        final Runnable f1879a;

        /* renamed from: b, reason: collision with root package name */
        final Executor f1880b;

        /* renamed from: c, reason: collision with root package name */
        e f1881c;

        e(Runnable runnable, Executor executor) {
            this.f1879a = runnable;
            this.f1880b = executor;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class f extends b {

        /* renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f1882a;

        /* renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f1883b;

        /* renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f1884c;

        /* renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f1885d;

        /* renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f1886e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f1882a = atomicReferenceFieldUpdater;
            this.f1883b = atomicReferenceFieldUpdater2;
            this.f1884c = atomicReferenceFieldUpdater3;
            this.f1885d = atomicReferenceFieldUpdater4;
            this.f1886e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f1885d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f1886e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            return androidx.concurrent.futures.b.a(this.f1884c, aVar, hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            this.f1883b.lazySet(hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            this.f1882a.lazySet(hVar, thread);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class g extends b {
        g() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f1871e == eVar) {
                        aVar.f1871e = eVar2;
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f1870b == obj) {
                        aVar.f1870b = obj2;
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f1872f == hVar) {
                        aVar.f1872f = hVar2;
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            hVar.f1889b = hVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            hVar.f1888a = thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: c, reason: collision with root package name */
        static final h f1887c = new h(false);

        /* renamed from: a, reason: collision with root package name */
        volatile Thread f1888a;

        /* renamed from: b, reason: collision with root package name */
        volatile h f1889b;

        h(boolean z6) {
        }

        void a(h hVar) {
            a.f1868i.d(this, hVar);
        }

        void b() {
            Thread thread = this.f1888a;
            if (thread != null) {
                this.f1888a = null;
                LockSupport.unpark(thread);
            }
        }

        h() {
            a.f1868i.e(this, Thread.currentThread());
        }
    }

    static {
        b gVar;
        try {
            gVar = new f(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "f"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "e"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "b"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f1868i = gVar;
        if (th != null) {
            f1867h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f1869j = new Object();
    }

    private void b(StringBuilder sb) {
        try {
            Object j6 = j(this);
            sb.append("SUCCESS, result=[");
            sb.append(p(j6));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e6) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e6.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e7) {
            sb.append("FAILURE, cause=[");
            sb.append(e7.getCause());
            sb.append("]");
        }
    }

    private static CancellationException d(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object e(Object obj) {
        obj.getClass();
        return obj;
    }

    private e f(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f1871e;
        } while (!f1868i.a(this, eVar2, e.f1878d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f1881c;
            eVar4.f1881c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void g(a aVar) {
        aVar.m();
        aVar.c();
        e f6 = aVar.f(null);
        while (f6 != null) {
            e eVar = f6.f1881c;
            h(f6.f1879a, f6.f1880b);
            f6 = eVar;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e6) {
            f1867h.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e6);
        }
    }

    private Object i(Object obj) {
        if (!(obj instanceof c)) {
            if (!(obj instanceof d)) {
                if (obj == f1869j) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((d) obj).f1877a);
        }
        throw d("Task was cancelled.", ((c) obj).f1876b);
    }

    static Object j(Future future) {
        Object obj;
        boolean z6 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z6 = true;
            } catch (Throwable th) {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void m() {
        h hVar;
        do {
            hVar = this.f1872f;
        } while (!f1868i.c(this, hVar, h.f1887c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f1889b;
        }
    }

    private void n(h hVar) {
        hVar.f1888a = null;
        while (true) {
            h hVar2 = this.f1872f;
            if (hVar2 != h.f1887c) {
                h hVar3 = null;
                while (hVar2 != null) {
                    h hVar4 = hVar2.f1889b;
                    if (hVar2.f1888a != null) {
                        hVar3 = hVar2;
                    } else if (hVar3 != null) {
                        hVar3.f1889b = hVar4;
                        if (hVar3.f1888a == null) {
                            break;
                        }
                    } else if (!f1868i.c(this, hVar2, hVar4)) {
                        break;
                    }
                    hVar2 = hVar4;
                }
                return;
            }
            return;
        }
    }

    private String p(Object obj) {
        if (obj == this) {
            return "this future";
        }
        return String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void a(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        e eVar = this.f1871e;
        if (eVar != e.f1878d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f1881c = eVar;
                if (f1868i.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f1871e;
                }
            } while (eVar != e.f1878d);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        boolean z7;
        c cVar;
        Object obj = this.f1870b;
        if (obj == null) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            if (f1866g) {
                cVar = new c(z6, new CancellationException("Future.cancel() was called."));
            } else if (z6) {
                cVar = c.f1873c;
            } else {
                cVar = c.f1874d;
            }
            if (f1868i.b(this, obj, cVar)) {
                if (z6) {
                    k();
                }
                g(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j6);
        if (!Thread.interrupted()) {
            Object obj = this.f1870b;
            if (obj != null) {
                return i(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                h hVar = this.f1872f;
                if (hVar != h.f1887c) {
                    h hVar2 = new h();
                    do {
                        hVar2.a(hVar);
                        if (f1868i.c(this, hVar, hVar2)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f1870b;
                                    if (obj2 != null) {
                                        return i(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    n(hVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            n(hVar2);
                        } else {
                            hVar = this.f1872f;
                        }
                    } while (hVar != h.f1887c);
                }
                return i(this.f1870b);
            }
            while (nanos > 0) {
                Object obj3 = this.f1870b;
                if (obj3 != null) {
                    return i(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String aVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j6 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String str2 = str + " (plus ";
                long j7 = -nanos;
                long convert = timeUnit.convert(j7, TimeUnit.NANOSECONDS);
                long nanos2 = j7 - timeUnit.toNanos(convert);
                boolean z6 = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str3 = str2 + convert + " " + lowerCase;
                    if (z6) {
                        str3 = str3 + ",";
                    }
                    str2 = str3 + " ";
                }
                if (z6) {
                    str2 = str2 + nanos2 + " nanoseconds ";
                }
                str = str2 + "delay)";
            }
            if (isDone()) {
                throw new TimeoutException(str + " but future completed as timeout expired");
            }
            throw new TimeoutException(str + " for " + aVar);
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1870b instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.f1870b != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String l() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean o(Object obj) {
        if (obj == null) {
            obj = f1869j;
        }
        if (f1868i.b(this, null, obj)) {
            g(this);
            return true;
        }
        return false;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                str = l();
            } catch (RuntimeException e6) {
                str = "Exception thrown from implementation: " + e6.getClass();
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

    protected void c() {
    }

    protected void k() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f1870b;
            if (obj2 != null) {
                return i(obj2);
            }
            h hVar = this.f1872f;
            if (hVar != h.f1887c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f1868i.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f1870b;
                            } else {
                                n(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return i(obj);
                    }
                    hVar = this.f1872f;
                } while (hVar != h.f1887c);
            }
            return i(this.f1870b);
        }
        throw new InterruptedException();
    }
}
