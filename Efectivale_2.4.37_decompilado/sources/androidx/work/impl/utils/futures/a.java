package androidx.work.impl.utils.futures;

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
    static final boolean f5244g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: h, reason: collision with root package name */
    private static final Logger f5245h = Logger.getLogger(a.class.getName());

    /* renamed from: i, reason: collision with root package name */
    static final b f5246i;

    /* renamed from: j, reason: collision with root package name */
    private static final Object f5247j;

    /* renamed from: b, reason: collision with root package name */
    volatile Object f5248b;

    /* renamed from: e, reason: collision with root package name */
    volatile e f5249e;

    /* renamed from: f, reason: collision with root package name */
    volatile i f5250f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: c, reason: collision with root package name */
        static final c f5251c;

        /* renamed from: d, reason: collision with root package name */
        static final c f5252d;

        /* renamed from: a, reason: collision with root package name */
        final boolean f5253a;

        /* renamed from: b, reason: collision with root package name */
        final Throwable f5254b;

        static {
            if (a.f5244g) {
                f5252d = null;
                f5251c = null;
            } else {
                f5252d = new c(false, null);
                f5251c = new c(true, null);
            }
        }

        c(boolean z6, Throwable th) {
            this.f5253a = z6;
            this.f5254b = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: b, reason: collision with root package name */
        static final d f5255b = new d(new C0070a("Failure occurred while trying to finish a future."));

        /* renamed from: a, reason: collision with root package name */
        final Throwable f5256a;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0070a extends Throwable {
            C0070a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f5256a = (Throwable) a.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: d, reason: collision with root package name */
        static final e f5257d = new e(null, null);

        /* renamed from: a, reason: collision with root package name */
        final Runnable f5258a;

        /* renamed from: b, reason: collision with root package name */
        final Executor f5259b;

        /* renamed from: c, reason: collision with root package name */
        e f5260c;

        e(Runnable runnable, Executor executor) {
            this.f5258a = runnable;
            this.f5259b = executor;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class f extends b {

        /* renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5261a;

        /* renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5262b;

        /* renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5263c;

        /* renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5264d;

        /* renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5265e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f5261a = atomicReferenceFieldUpdater;
            this.f5262b = atomicReferenceFieldUpdater2;
            this.f5263c = atomicReferenceFieldUpdater3;
            this.f5264d = atomicReferenceFieldUpdater4;
            this.f5265e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f5264d, aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f5265e, aVar, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f5263c, aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            this.f5262b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            this.f5261a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class g implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final a f5266b;

        /* renamed from: e, reason: collision with root package name */
        final ListenableFuture f5267e;

        g(a aVar, ListenableFuture listenableFuture) {
            this.f5266b = aVar;
            this.f5267e = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5266b.f5248b == this) {
                if (a.f5246i.b(this.f5266b, this, a.j(this.f5267e))) {
                    a.g(this.f5266b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5249e == eVar) {
                        aVar.f5249e = eVar2;
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5248b == obj) {
                        aVar.f5248b = obj2;
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5250f == iVar) {
                        aVar.f5250f = iVar2;
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f5270b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f5269a = thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: c, reason: collision with root package name */
        static final i f5268c = new i(false);

        /* renamed from: a, reason: collision with root package name */
        volatile Thread f5269a;

        /* renamed from: b, reason: collision with root package name */
        volatile i f5270b;

        i(boolean z6) {
        }

        void a(i iVar) {
            a.f5246i.d(this, iVar);
        }

        void b() {
            Thread thread = this.f5269a;
            if (thread != null) {
                this.f5269a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f5246i.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "f"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "e"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "b"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f5246i = hVar;
        if (th != null) {
            f5245h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5247j = new Object();
    }

    private void b(StringBuilder sb) {
        try {
            Object k6 = k(this);
            sb.append("SUCCESS, result=[");
            sb.append(s(k6));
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
            eVar2 = this.f5249e;
        } while (!f5246i.a(this, eVar2, e.f5257d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f5260c;
            eVar4.f5260c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void g(a aVar) {
        e eVar = null;
        while (true) {
            aVar.n();
            aVar.c();
            e f6 = aVar.f(eVar);
            while (f6 != null) {
                eVar = f6.f5260c;
                Runnable runnable = f6.f5258a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f5266b;
                    if (aVar.f5248b == gVar) {
                        if (f5246i.b(aVar, gVar, j(gVar.f5267e))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    h(runnable, f6.f5259b);
                }
                f6 = eVar;
            }
            return;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e6) {
            f5245h.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e6);
        }
    }

    private Object i(Object obj) {
        if (!(obj instanceof c)) {
            if (!(obj instanceof d)) {
                if (obj == f5247j) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((d) obj).f5256a);
        }
        throw d("Task was cancelled.", ((c) obj).f5254b);
    }

    static Object j(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof a) {
            Object obj = ((a) listenableFuture).f5248b;
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f5253a) {
                    if (cVar.f5254b != null) {
                        return new c(false, cVar.f5254b);
                    }
                    return c.f5252d;
                }
                return obj;
            }
            return obj;
        }
        boolean isCancelled = listenableFuture.isCancelled();
        if ((!f5244g) & isCancelled) {
            return c.f5252d;
        }
        try {
            Object k6 = k(listenableFuture);
            if (k6 == null) {
                return f5247j;
            }
            return k6;
        } catch (CancellationException e6) {
            if (!isCancelled) {
                return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e6));
            }
            return new c(false, e6);
        } catch (ExecutionException e7) {
            return new d(e7.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    private static Object k(Future future) {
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

    private void n() {
        i iVar;
        do {
            iVar = this.f5250f;
        } while (!f5246i.c(this, iVar, i.f5268c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f5270b;
        }
    }

    private void o(i iVar) {
        iVar.f5269a = null;
        while (true) {
            i iVar2 = this.f5250f;
            if (iVar2 != i.f5268c) {
                i iVar3 = null;
                while (iVar2 != null) {
                    i iVar4 = iVar2.f5270b;
                    if (iVar2.f5269a != null) {
                        iVar3 = iVar2;
                    } else if (iVar3 != null) {
                        iVar3.f5270b = iVar4;
                        if (iVar3.f5269a == null) {
                            break;
                        }
                    } else if (!f5246i.c(this, iVar2, iVar4)) {
                        break;
                    }
                    iVar2 = iVar4;
                }
                return;
            }
            return;
        }
    }

    private String s(Object obj) {
        if (obj == this) {
            return "this future";
        }
        return String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void a(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        e eVar = this.f5249e;
        if (eVar != e.f5257d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f5260c = eVar;
                if (f5246i.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f5249e;
                }
            } while (eVar != e.f5257d);
        }
        h(runnable, executor);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean cancel(boolean z6) {
        boolean z7;
        c cVar;
        boolean z8;
        Object obj = this.f5248b;
        if (obj == null) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!(z7 | (obj instanceof g))) {
            return false;
        }
        if (f5244g) {
            cVar = new c(z6, new CancellationException("Future.cancel() was called."));
        } else if (z6) {
            cVar = c.f5251c;
        } else {
            cVar = c.f5252d;
        }
        a aVar = this;
        boolean z9 = false;
        while (true) {
            if (f5246i.b(aVar, obj, cVar)) {
                if (z6) {
                    aVar.l();
                }
                g(aVar);
                if (!(obj instanceof g)) {
                    break;
                }
                ListenableFuture listenableFuture = ((g) obj).f5267e;
                if (listenableFuture instanceof a) {
                    aVar = (a) listenableFuture;
                    obj = aVar.f5248b;
                    if (obj == null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (!z8 && !(obj instanceof g)) {
                        break;
                    }
                    z9 = true;
                } else {
                    listenableFuture.cancel(z6);
                    break;
                }
            } else {
                obj = aVar.f5248b;
                if (!(obj instanceof g)) {
                    return z9;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j6);
        if (!Thread.interrupted()) {
            Object obj = this.f5248b;
            if ((obj != null) & (!(obj instanceof g))) {
                return i(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                i iVar = this.f5250f;
                if (iVar != i.f5268c) {
                    i iVar2 = new i();
                    do {
                        iVar2.a(iVar);
                        if (f5246i.c(this, iVar, iVar2)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f5248b;
                                    if ((obj2 != null) & (!(obj2 instanceof g))) {
                                        return i(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    o(iVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            o(iVar2);
                        } else {
                            iVar = this.f5250f;
                        }
                    } while (iVar != i.f5268c);
                }
                return i(this.f5248b);
            }
            while (nanos > 0) {
                Object obj3 = this.f5248b;
                if ((obj3 != null) & (!(obj3 instanceof g))) {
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
        return this.f5248b instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z6;
        if (this.f5248b != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        return (!(r0 instanceof g)) & z6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String m() {
        Object obj = this.f5248b;
        if (obj instanceof g) {
            return "setFuture=[" + s(((g) obj).f5267e) + "]";
        }
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean p(Object obj) {
        if (obj == null) {
            obj = f5247j;
        }
        if (f5246i.b(this, null, obj)) {
            g(this);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean q(Throwable th) {
        if (f5246i.b(this, null, new d((Throwable) e(th)))) {
            g(this);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean r(ListenableFuture listenableFuture) {
        d dVar;
        e(listenableFuture);
        Object obj = this.f5248b;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f5246i.b(this, null, j(listenableFuture))) {
                    return false;
                }
                g(this);
                return true;
            }
            g gVar = new g(this, listenableFuture);
            if (f5246i.b(this, null, gVar)) {
                try {
                    listenableFuture.a(gVar, androidx.work.impl.utils.futures.b.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f5255b;
                    }
                    f5246i.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f5248b;
        }
        if (obj instanceof c) {
            listenableFuture.cancel(((c) obj).f5253a);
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
                str = m();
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

    protected void l() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5248b;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return i(obj2);
            }
            i iVar = this.f5250f;
            if (iVar != i.f5268c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f5246i.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5248b;
                            } else {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return i(obj);
                    }
                    iVar = this.f5250f;
                } while (iVar != i.f5268c);
            }
            return i(this.f5248b);
        }
        throw new InterruptedException();
    }
}
