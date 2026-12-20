package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.ListenableFuture;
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

/* loaded from: classes.dex */
public abstract class a implements ListenableFuture {

    /* renamed from: d, reason: collision with root package name */
    static final boolean f5144d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    private static final Logger f5145e = Logger.getLogger(a.class.getName());

    /* renamed from: f, reason: collision with root package name */
    static final b f5146f;

    /* renamed from: g, reason: collision with root package name */
    private static final Object f5147g;

    /* renamed from: a, reason: collision with root package name */
    volatile Object f5148a;

    /* renamed from: b, reason: collision with root package name */
    volatile e f5149b;

    /* renamed from: c, reason: collision with root package name */
    volatile i f5150c;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    private static final class c {

        /* renamed from: c, reason: collision with root package name */
        static final c f5151c;

        /* renamed from: d, reason: collision with root package name */
        static final c f5152d;

        /* renamed from: a, reason: collision with root package name */
        final boolean f5153a;

        /* renamed from: b, reason: collision with root package name */
        final Throwable f5154b;

        static {
            if (a.f5144d) {
                f5152d = null;
                f5151c = null;
            } else {
                f5152d = new c(false, null);
                f5151c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f5153a = z10;
            this.f5154b = th;
        }
    }

    private static final class d {

        /* renamed from: b, reason: collision with root package name */
        static final d f5155b = new d(new C0089a("Failure occurred while trying to finish a future."));

        /* renamed from: a, reason: collision with root package name */
        final Throwable f5156a;

        /* renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        class C0089a extends Throwable {
            C0089a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f5156a = (Throwable) a.d(th);
        }
    }

    private static final class e {

        /* renamed from: d, reason: collision with root package name */
        static final e f5157d = new e(null, null);

        /* renamed from: a, reason: collision with root package name */
        final Runnable f5158a;

        /* renamed from: b, reason: collision with root package name */
        final Executor f5159b;

        /* renamed from: c, reason: collision with root package name */
        e f5160c;

        e(Runnable runnable, Executor executor) {
            this.f5158a = runnable;
            this.f5159b = executor;
        }
    }

    private static final class f extends b {

        /* renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5161a;

        /* renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5162b;

        /* renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5163c;

        /* renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5164d;

        /* renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5165e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f5161a = atomicReferenceFieldUpdater;
            this.f5162b = atomicReferenceFieldUpdater2;
            this.f5163c = atomicReferenceFieldUpdater3;
            this.f5164d = atomicReferenceFieldUpdater4;
            this.f5165e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.work.impl.utils.futures.b.a(this.f5164d, aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.work.impl.utils.futures.b.a(this.f5165e, aVar, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a aVar, i iVar, i iVar2) {
            return androidx.work.impl.utils.futures.b.a(this.f5163c, aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            this.f5162b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            this.f5161a.lazySet(iVar, thread);
        }
    }

    private static final class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f5166a;

        /* renamed from: b, reason: collision with root package name */
        final ListenableFuture f5167b;

        g(a aVar, ListenableFuture listenableFuture) {
            this.f5166a = aVar;
            this.f5167b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5166a.f5148a != this) {
                return;
            }
            if (a.f5146f.b(this.f5166a, this, a.i(this.f5167b))) {
                a.f(this.f5166a);
            }
        }
    }

    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5149b != eVar) {
                        return false;
                    }
                    aVar.f5149b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5148a != obj) {
                        return false;
                    }
                    aVar.f5148a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5150c != iVar) {
                        return false;
                    }
                    aVar.f5150c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f5170b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f5169a = thread;
        }
    }

    private static final class i {

        /* renamed from: c, reason: collision with root package name */
        static final i f5168c = new i(false);

        /* renamed from: a, reason: collision with root package name */
        volatile Thread f5169a;

        /* renamed from: b, reason: collision with root package name */
        volatile i f5170b;

        i() {
            a.f5146f.e(this, Thread.currentThread());
        }

        i(boolean z10) {
        }

        void a(i iVar) {
            a.f5146f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f5169a;
            if (thread != null) {
                this.f5169a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f5146f = hVar;
        if (th != null) {
            f5145e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5147g = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder sb2) {
        String str = "]";
        try {
            Object j10 = j(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(r(j10));
            sb2.append("]");
        } catch (CancellationException unused) {
            str = "CANCELLED";
            sb2.append(str);
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            str = " thrown from get()]";
            sb2.append(str);
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append(str);
        }
    }

    private static CancellationException c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object d(Object obj) {
        obj.getClass();
        return obj;
    }

    private e e(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f5149b;
        } while (!f5146f.a(this, eVar2, e.f5157d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f5160c;
            eVar4.f5160c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void f(a aVar) {
        e eVar = null;
        while (true) {
            aVar.m();
            aVar.b();
            e e10 = aVar.e(eVar);
            while (e10 != null) {
                eVar = e10.f5160c;
                Runnable runnable = e10.f5158a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f5166a;
                    if (aVar.f5148a == gVar) {
                        if (f5146f.b(aVar, gVar, i(gVar.f5167b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    g(runnable, e10.f5159b);
                }
                e10 = eVar;
            }
            return;
        }
    }

    private static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f5145e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object h(Object obj) {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f5154b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f5156a);
        }
        if (obj == f5147g) {
            return null;
        }
        return obj;
    }

    static Object i(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof a) {
            Object obj = ((a) listenableFuture).f5148a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            return cVar.f5153a ? cVar.f5154b != null ? new c(false, cVar.f5154b) : c.f5152d : obj;
        }
        boolean isCancelled = listenableFuture.isCancelled();
        if ((!f5144d) && isCancelled) {
            return c.f5152d;
        }
        try {
            Object j10 = j(listenableFuture);
            return j10 == null ? f5147g : j10;
        } catch (CancellationException e10) {
            if (isCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    private static Object j(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void m() {
        i iVar;
        do {
            iVar = this.f5150c;
        } while (!f5146f.c(this, iVar, i.f5168c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f5170b;
        }
    }

    private void n(i iVar) {
        iVar.f5169a = null;
        while (true) {
            i iVar2 = this.f5150c;
            if (iVar2 == i.f5168c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f5170b;
                if (iVar2.f5169a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f5170b = iVar4;
                    if (iVar3.f5169a == null) {
                        break;
                    }
                } else if (!f5146f.c(this, iVar2, iVar4)) {
                    break;
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String r(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        d(runnable);
        d(executor);
        e eVar = this.f5149b;
        if (eVar != e.f5157d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f5160c = eVar;
                if (f5146f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f5149b;
                }
            } while (eVar != e.f5157d);
        }
        g(runnable, executor);
    }

    protected void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        Object obj = this.f5148a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        c cVar = f5144d ? new c(z10, new CancellationException("Future.cancel() was called.")) : z10 ? c.f5151c : c.f5152d;
        boolean z11 = false;
        a aVar = this;
        while (true) {
            if (f5146f.b(aVar, obj, cVar)) {
                if (z10) {
                    aVar.k();
                }
                f(aVar);
                if (!(obj instanceof g)) {
                    return true;
                }
                ListenableFuture listenableFuture = ((g) obj).f5167b;
                if (!(listenableFuture instanceof a)) {
                    listenableFuture.cancel(z10);
                    return true;
                }
                aVar = (a) listenableFuture;
                obj = aVar.f5148a;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = aVar.f5148a;
                if (!(obj instanceof g)) {
                    return z11;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f5148a;
        if ((obj2 != null) && (!(obj2 instanceof g))) {
            return h(obj2);
        }
        i iVar = this.f5150c;
        if (iVar != i.f5168c) {
            i iVar2 = new i();
            do {
                iVar2.a(iVar);
                if (f5146f.c(this, iVar, iVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            n(iVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f5148a;
                    } while (!((obj != null) & (!(obj instanceof g))));
                    return h(obj);
                }
                iVar = this.f5150c;
            } while (iVar != i.f5168c);
        }
        return h(this.f5148a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5148a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof g)) & (this.f5148a != null);
    }

    protected void k() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String l() {
        Object obj = this.f5148a;
        if (obj instanceof g) {
            return "setFuture=[" + r(((g) obj).f5167b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean o(Object obj) {
        if (obj == null) {
            obj = f5147g;
        }
        if (!f5146f.b(this, null, obj)) {
            return false;
        }
        f(this);
        return true;
    }

    protected boolean p(Throwable th) {
        if (!f5146f.b(this, null, new d((Throwable) d(th)))) {
            return false;
        }
        f(this);
        return true;
    }

    protected boolean q(ListenableFuture listenableFuture) {
        d dVar;
        d(listenableFuture);
        Object obj = this.f5148a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f5146f.b(this, null, i(listenableFuture))) {
                    return false;
                }
                f(this);
                return true;
            }
            g gVar = new g(this, listenableFuture);
            if (f5146f.b(this, null, gVar)) {
                try {
                    listenableFuture.addListener(gVar, androidx.work.impl.utils.futures.c.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f5155b;
                    }
                    f5146f.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f5148a;
        }
        if (obj instanceof c) {
            listenableFuture.cancel(((c) obj).f5153a);
        }
        return false;
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (!isCancelled()) {
            if (!isDone()) {
                try {
                    str = l();
                } catch (RuntimeException e10) {
                    str = "Exception thrown from implementation: " + e10.getClass();
                }
                if (str != null && !str.isEmpty()) {
                    sb2.append("PENDING, info=[");
                    sb2.append(str);
                    sb2.append("]");
                    sb2.append("]");
                    return sb2.toString();
                }
                str2 = isDone() ? "CANCELLED" : "PENDING";
            }
            a(sb2);
            sb2.append("]");
            return sb2.toString();
        }
        sb2.append(str2);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f5148a;
        if ((obj != null) && (!(obj instanceof g))) {
            return h(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f5150c;
            if (iVar != i.f5168c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f5146f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                n(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f5148a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        n(iVar2);
                    } else {
                        iVar = this.f5150c;
                    }
                } while (iVar != i.f5168c);
            }
            return h(this.f5148a);
        }
        while (nanos > 0) {
            Object obj3 = this.f5148a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String aVar = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long convert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(convert);
            boolean z10 = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str3 = str2 + convert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + aVar);
    }
}
