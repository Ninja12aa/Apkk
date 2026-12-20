package p111h0;

import androidx.camera.camera2.pipe.internal.j;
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

/* JADX INFO: compiled from: AbstractResolvableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<V> implements ListenableFuture<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f28598d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f28599e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f28600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f28601g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f28602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile e f28603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile i f28604c;

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    public static abstract class b {
        private b() {
        }

        public abstract boolean a(a<?> aVar, e eVar, e eVar2);

        public abstract boolean b(a<?> aVar, Object obj, Object obj2);

        public abstract boolean c(a<?> aVar, i iVar, i iVar2);

        public abstract void d(i iVar, i iVar2);

        public abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f28605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f28606d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f28607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f28608b;

        static {
            if (a.f28598d) {
                f28606d = null;
                f28605c = null;
            } else {
                f28606d = new c(false, null);
                f28605c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th) {
            this.f28607a = z10;
            this.f28608b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f28609a;

        /* JADX INFO: renamed from: h0.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractResolvableFuture.java */
        public class C0332a extends Throwable {
            public C0332a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        static {
            new d(new C0332a("Failure occurred while trying to finish a future."));
        }

        public d(Throwable th) {
            boolean z10 = a.f28598d;
            th.getClass();
            this.f28609a = th;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    public static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f28610d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f28611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f28612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e f28613c;

        public e(Runnable runnable, Executor executor) {
            this.f28611a = runnable;
            this.f28612b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    public static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<i, Thread> f28614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<i, i> f28615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, i> f28616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, e> f28617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, Object> f28618e;

        public f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f28614a = atomicReferenceFieldUpdater;
            this.f28615b = atomicReferenceFieldUpdater2;
            this.f28616c = atomicReferenceFieldUpdater3;
            this.f28617d = atomicReferenceFieldUpdater4;
            this.f28618e = atomicReferenceFieldUpdater5;
        }

        @Override // h0.a.b
        public final boolean a(a<?> aVar, e eVar, e eVar2) {
            AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28617d;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, eVar, eVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == eVar);
            return false;
        }

        @Override // h0.a.b
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28618e;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == obj);
            return false;
        }

        @Override // h0.a.b
        public final boolean c(a<?> aVar, i iVar, i iVar2) {
            AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28616c;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, iVar, iVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == iVar);
            return false;
        }

        @Override // h0.a.b
        public final void d(i iVar, i iVar2) {
            this.f28615b.lazySet(iVar, iVar2);
        }

        @Override // h0.a.b
        public final void e(i iVar, Thread thread) {
            this.f28614a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<V> f28619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ListenableFuture<? extends V> f28620b;

        public g(a<V> aVar, ListenableFuture<? extends V> listenableFuture) {
            this.f28619a = aVar;
            this.f28620b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f28619a.f28602a != this) {
                return;
            }
            if (a.f28600f.b(this.f28619a, this, a.l(this.f28620b))) {
                a.f(this.f28619a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // h0.a.b
        public final boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f28603b != eVar) {
                        return false;
                    }
                    aVar.f28603b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // h0.a.b
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f28602a != obj) {
                        return false;
                    }
                    aVar.f28602a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // h0.a.b
        public final boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f28604c != iVar) {
                        return false;
                    }
                    aVar.f28604c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // h0.a.b
        public final void d(i iVar, i iVar2) {
            iVar.f28623b = iVar2;
        }

        @Override // h0.a.b
        public final void e(i iVar, Thread thread) {
            iVar.f28622a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    public static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f28621c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Thread f28622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile i f28623b;

        public i() {
            a.f28600f.e(this, Thread.currentThread());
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
        f28600f = hVar;
        if (th != null) {
            f28599e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f28601g = new Object();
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
    public static void f(a<?> aVar) {
        e eVar;
        e eVar2;
        e eVar3 = null;
        while (true) {
            i iVar = aVar.f28604c;
            if (f28600f.c(aVar, iVar, i.f28621c)) {
                while (iVar != null) {
                    Thread thread = iVar.f28622a;
                    if (thread != null) {
                        iVar.f28622a = null;
                        LockSupport.unpark(thread);
                    }
                    iVar = iVar.f28623b;
                }
                aVar.d();
                do {
                    eVar = aVar.f28603b;
                } while (!f28600f.a(aVar, eVar, e.f28610d));
                while (true) {
                    eVar2 = eVar3;
                    eVar3 = eVar;
                    if (eVar3 == null) {
                        break;
                    }
                    eVar = eVar3.f28613c;
                    eVar3.f28613c = eVar2;
                }
                while (eVar2 != null) {
                    eVar3 = eVar2.f28613c;
                    Runnable runnable = eVar2.f28611a;
                    if (runnable instanceof g) {
                        g gVar = (g) runnable;
                        aVar = gVar.f28619a;
                        if (aVar.f28602a == gVar) {
                            if (f28600f.b(aVar, gVar, l(gVar.f28620b))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        j(runnable, eVar2.f28612b);
                    }
                    eVar2 = eVar3;
                }
                return;
            }
        }
    }

    public static void j(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f28599e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object k(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            Throwable th = ((c) obj).f28608b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f28609a);
        }
        if (obj == f28601g) {
            return null;
        }
        return obj;
    }

    public static Object l(ListenableFuture<?> listenableFuture) {
        if (listenableFuture instanceof a) {
            Object obj = ((a) listenableFuture).f28602a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f28607a) {
                return cVar.f28608b != null ? new c(false, cVar.f28608b) : c.f28606d;
            }
            return obj;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!f28598d) && zIsCancelled) {
            return c.f28606d;
        }
        try {
            Object objM = m(listenableFuture);
            return objM == null ? f28601g : objM;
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

    public static <V> V m(Future<V> future) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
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
            Object objM = m(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objM == this ? "this future" : String.valueOf(objM));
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
        e eVar = this.f28603b;
        if (eVar != e.f28610d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f28613c = eVar;
                if (f28600f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f28603b;
                }
            } while (eVar != e.f28610d);
        }
        j(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f28602a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f28598d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f28605c : c.f28606d;
        }
        a<V> aVar = this;
        boolean z11 = false;
        while (true) {
            if (f28600f.b(aVar, obj, cVar)) {
                f(aVar);
                if (!(obj instanceof g)) {
                    return true;
                }
                ListenableFuture<? extends V> listenableFuture = ((g) obj).f28620b;
                if (!(listenableFuture instanceof a)) {
                    listenableFuture.cancel(z10);
                    return true;
                }
                aVar = (a) listenableFuture;
                obj = aVar.f28602a;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = aVar.f28602a;
                if (!(obj instanceof g)) {
                    return z11;
                }
            }
        }
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f28602a;
        if ((obj2 != null) && (!(obj2 instanceof g))) {
            return (V) k(obj2);
        }
        i iVar = this.f28604c;
        if (iVar != i.f28621c) {
            i iVar2 = new i();
            do {
                b bVar = f28600f;
                bVar.d(iVar2, iVar);
                if (bVar.c(this, iVar, iVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            o(iVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f28602a;
                    } while (!((obj != null) & (!(obj instanceof g))));
                    return (V) k(obj);
                }
                iVar = this.f28604c;
            } while (iVar != i.f28621c);
        }
        return (V) k(this.f28602a);
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f28602a;
        if ((obj != null) && (!(obj instanceof g))) {
            return (V) k(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f28604c;
            if (iVar != i.f28621c) {
                i iVar2 = new i();
                while (true) {
                    b bVar = f28600f;
                    bVar.d(iVar2, iVar);
                    if (bVar.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f28602a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return (V) k(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        o(iVar2);
                        break;
                    }
                    iVar = this.f28604c;
                    if (iVar == i.f28621c) {
                    }
                }
            }
            return (V) k(this.f28602a);
        }
        while (nanos > 0) {
            Object obj3 = this.f28602a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return (V) k(obj3);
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

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f28602a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f28602a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String n() {
        Object obj = this.f28602a;
        if (obj instanceof g) {
            StringBuilder sb2 = new StringBuilder("setFuture=[");
            ListenableFuture<? extends V> listenableFuture = ((g) obj).f28620b;
            return p246p8.a.h(listenableFuture == this ? "this future" : String.valueOf(listenableFuture), "]", sb2);
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void o(i iVar) {
        iVar.f28622a = null;
        while (true) {
            i iVar2 = this.f28604c;
            if (iVar2 == i.f28621c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f28623b;
                if (iVar2.f28622a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f28623b = iVar4;
                    if (iVar3.f28622a == null) {
                    }
                } else if (!f28600f.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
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
    public boolean q(V v10) {
        if (v10 == null) {
            v10 = (V) f28601g;
        }
        if (!f28600f.b(this, null, v10)) {
            return false;
        }
        f(this);
        return true;
    }

    public boolean r(Throwable th) {
        th.getClass();
        if (!f28600f.b(this, null, new d(th))) {
            return false;
        }
        f(this);
        return true;
    }

    public final String toString() {
        String strN;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f28602a instanceof c) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strN = n();
            } catch (RuntimeException e10) {
                strN = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strN != null && !strN.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strN);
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
