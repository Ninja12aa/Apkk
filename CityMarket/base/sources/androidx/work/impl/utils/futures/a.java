package androidx.work.impl.utils.futures;

import androidx.camera.camera2.pipe.internal.j;
import com.google.common.util.concurrent.ListenableFuture;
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

/* JADX INFO: compiled from: AbstractFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<V> implements ListenableFuture<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f16127d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f16128e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f16129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f16130g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f16131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile e f16132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile i f16133c;

    /* JADX INFO: compiled from: AbstractFuture.java */
    public static abstract class b {
        private b() {
        }

        public abstract boolean a(a<?> aVar, e eVar, e eVar2);

        public abstract boolean b(a<?> aVar, Object obj, Object obj2);

        public abstract boolean c(a<?> aVar, i iVar, i iVar2);

        public abstract void d(i iVar, i iVar2);

        public abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f16134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f16135d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f16136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f16137b;

        static {
            if (a.f16127d) {
                f16135d = null;
                f16134c = null;
            } else {
                f16135d = new c(false, null);
                f16134c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th) {
            this.f16136a = z10;
            this.f16137b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f16138b = new d(new C0205a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f16139a;

        /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractFuture.java */
        public class C0205a extends Throwable {
            public C0205a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public d(Throwable th) {
            boolean z10 = a.f16127d;
            th.getClass();
            this.f16139a = th;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f16140d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f16141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f16142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e f16143c;

        public e(Runnable runnable, Executor executor) {
            this.f16141a = runnable;
            this.f16142b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<i, Thread> f16144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<i, i> f16145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, i> f16146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, e> f16147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, Object> f16148e;

        public f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f16144a = atomicReferenceFieldUpdater;
            this.f16145b = atomicReferenceFieldUpdater2;
            this.f16146c = atomicReferenceFieldUpdater3;
            this.f16147d = atomicReferenceFieldUpdater4;
            this.f16148e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final boolean a(a<?> aVar, e eVar, e eVar2) {
            AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f16147d;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, eVar, eVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == eVar);
            return false;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f16148e;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == obj);
            return false;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final boolean c(a<?> aVar, i iVar, i iVar2) {
            AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f16146c;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, iVar, iVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == iVar);
            return false;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final void d(i iVar, i iVar2) {
            this.f16145b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final void e(i iVar, Thread thread) {
            this.f16144a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<V> f16149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ListenableFuture<? extends V> f16150b;

        public g(a<V> aVar, ListenableFuture<? extends V> listenableFuture) {
            this.f16149a = aVar;
            this.f16150b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f16149a.f16131a != this) {
                return;
            }
            if (a.f16129f.b(this.f16149a, this, a.f(this.f16150b))) {
                a.b(this.f16149a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f16132b != eVar) {
                        return false;
                    }
                    aVar.f16132b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f16131a != obj) {
                        return false;
                    }
                    aVar.f16131a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f16133c != iVar) {
                        return false;
                    }
                    aVar.f16133c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final void d(i iVar, i iVar2) {
            iVar.f16153b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        public final void e(i iVar, Thread thread) {
            iVar.f16152a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f16151c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Thread f16152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile i f16153b;

        public i() {
            a.f16129f.e(this, Thread.currentThread());
        }

        public i(boolean z10) {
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
        f16129f = hVar;
        if (th != null) {
            f16128e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f16130g = new Object();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void b(a<?> aVar) {
        e eVar;
        e eVar2;
        e eVar3 = null;
        while (true) {
            i iVar = aVar.f16133c;
            if (f16129f.c(aVar, iVar, i.f16151c)) {
                while (iVar != null) {
                    Thread thread = iVar.f16152a;
                    if (thread != null) {
                        iVar.f16152a = null;
                        LockSupport.unpark(thread);
                    }
                    iVar = iVar.f16153b;
                }
                do {
                    eVar = aVar.f16132b;
                } while (!f16129f.a(aVar, eVar, e.f16140d));
                while (true) {
                    eVar2 = eVar3;
                    eVar3 = eVar;
                    if (eVar3 == null) {
                        break;
                    }
                    eVar = eVar3.f16143c;
                    eVar3.f16143c = eVar2;
                }
                while (eVar2 != null) {
                    eVar3 = eVar2.f16143c;
                    Runnable runnable = eVar2.f16141a;
                    if (runnable instanceof g) {
                        g gVar = (g) runnable;
                        aVar = gVar.f16149a;
                        if (aVar.f16131a == gVar) {
                            if (f16129f.b(aVar, gVar, f(gVar.f16150b))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        d(runnable, eVar2.f16142b);
                    }
                    eVar2 = eVar3;
                }
                return;
            }
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f16128e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            Throwable th = ((c) obj).f16137b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f16139a);
        }
        if (obj == f16130g) {
            return null;
        }
        return obj;
    }

    public static Object f(ListenableFuture<?> listenableFuture) {
        if (listenableFuture instanceof a) {
            Object obj = ((a) listenableFuture).f16131a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f16136a) {
                return cVar.f16137b != null ? new c(false, cVar.f16137b) : c.f16135d;
            }
            return obj;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!f16127d) && zIsCancelled) {
            return c.f16135d;
        }
        try {
            Object objG = g(listenableFuture);
            return objG == null ? f16130g : objG;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    public static Object g(ListenableFuture listenableFuture) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = listenableFuture.get();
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
        return v10;
    }

    public final void a(StringBuilder sb2) {
        try {
            Object objG = g(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objG == this ? "this future" : String.valueOf(objG));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        e eVar = this.f16132b;
        if (eVar != e.f16140d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f16143c = eVar;
                if (f16129f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f16132b;
                }
            } while (eVar != e.f16140d);
        }
        d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f16131a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f16127d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f16134c : c.f16135d;
        }
        a<V> aVar = this;
        boolean z11 = false;
        while (true) {
            if (f16129f.b(aVar, obj, cVar)) {
                b(aVar);
                if (!(obj instanceof g)) {
                    return true;
                }
                ListenableFuture<? extends V> listenableFuture = ((g) obj).f16150b;
                if (!(listenableFuture instanceof a)) {
                    listenableFuture.cancel(z10);
                    return true;
                }
                aVar = (a) listenableFuture;
                obj = aVar.f16131a;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = aVar.f16131a;
                if (!(obj instanceof g)) {
                    return z11;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f16131a;
        if ((obj2 != null) && (!(obj2 instanceof g))) {
            return (V) e(obj2);
        }
        i iVar = this.f16133c;
        if (iVar != i.f16151c) {
            i iVar2 = new i();
            do {
                b bVar = f16129f;
                bVar.d(iVar2, iVar);
                if (bVar.c(this, iVar, iVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            i(iVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f16131a;
                    } while (!((obj != null) & (!(obj instanceof g))));
                    return (V) e(obj);
                }
                iVar = this.f16133c;
            } while (iVar != i.f16151c);
        }
        return (V) e(this.f16131a);
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f16131a;
        if ((obj != null) && (!(obj instanceof g))) {
            return (V) e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f16133c;
            if (iVar != i.f16151c) {
                i iVar2 = new i();
                while (true) {
                    b bVar = f16129f;
                    bVar.d(iVar2, iVar);
                    if (bVar.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                i(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f16131a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return (V) e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(iVar2);
                        break;
                    }
                    iVar = this.f16133c;
                    if (iVar == i.f16151c) {
                    }
                }
            }
            return (V) e(this.f16131a);
        }
        while (nanos > 0) {
            Object obj3 = this.f16131a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return (V) e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbM = android.support.v4.media.session.c.m(j10, "Waited ", " ");
        sbM.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbM.toString();
        if (nanos + 1000 < 0) {
            String strL = j.l(string3, " (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strL2 = strL + jConvert + " " + lowerCase;
                if (z10) {
                    strL2 = j.l(strL2, ",");
                }
                strL = j.l(strL2, " ");
            }
            if (z10) {
                strL = strL + nanos2 + " nanoseconds ";
            }
            string3 = j.l(strL, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(j.l(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(Dc.a.l(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String h() {
        Object obj = this.f16131a;
        if (obj instanceof g) {
            StringBuilder sb2 = new StringBuilder("setFuture=[");
            ListenableFuture<? extends V> listenableFuture = ((g) obj).f16150b;
            return p246p8.a.h(listenableFuture == this ? "this future" : String.valueOf(listenableFuture), "]", sb2);
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(i iVar) {
        iVar.f16152a = null;
        while (true) {
            i iVar2 = this.f16133c;
            if (iVar2 == i.f16151c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f16153b;
                if (iVar2.f16152a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f16153b = iVar4;
                    if (iVar3.f16152a == null) {
                    }
                } else if (!f16129f.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f16131a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f16131a;
        return (!(obj instanceof g)) & (obj != null);
    }

    public final String toString() {
        String strH;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f16131a instanceof c) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strH = h();
            } catch (RuntimeException e10) {
                strH = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strH != null && !strH.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strH);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
