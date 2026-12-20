package com.google.common.util.concurrent;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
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
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2403b<V> extends U6.a implements ListenableFuture<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f21022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f21023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC0242b f21024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f21025g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f21026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile e f21027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile l f21028c;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static abstract class AbstractC0242b {
        private AbstractC0242b() {
        }

        public abstract boolean a(AbstractC2403b<?> abstractC2403b, e eVar, e eVar2);

        public abstract boolean b(AbstractC2403b<?> abstractC2403b, Object obj, Object obj2);

        public abstract boolean c(AbstractC2403b<?> abstractC2403b, l lVar, l lVar2);

        public abstract e d(AbstractC2403b<?> abstractC2403b, e eVar);

        public abstract l e(AbstractC2403b<?> abstractC2403b, l lVar);

        public abstract void f(l lVar, l lVar2);

        public abstract void g(l lVar, Thread thread);
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$c */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f21029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f21030d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f21031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f21032b;

        static {
            if (AbstractC2403b.f21022d) {
                f21030d = null;
                f21029c = null;
            } else {
                f21030d = new c(false, null);
                f21029c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th) {
            this.f21031a = z10;
            this.f21032b = th;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$d */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f21033b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f21034a;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.b$d$a */
        /* JADX INFO: compiled from: AbstractFuture.java */
        public class a extends Throwable {
            public a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public d(Throwable th) {
            th.getClass();
            this.f21034a = th;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$e */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f21035d = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f21036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f21037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e f21038c;

        public e() {
            this.f21036a = null;
            this.f21037b = null;
        }

        public e(Runnable runnable, Executor executor) {
            this.f21036a = runnable;
            this.f21037b = executor;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$f */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class f extends AbstractC0242b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<l, Thread> f21039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<l, l> f21040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<AbstractC2403b, l> f21041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<AbstractC2403b, e> f21042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<AbstractC2403b, Object> f21043e;

        public f(AtomicReferenceFieldUpdater<l, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<l, l> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC2403b, l> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC2403b, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC2403b, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f21039a = atomicReferenceFieldUpdater;
            this.f21040b = atomicReferenceFieldUpdater2;
            this.f21041c = atomicReferenceFieldUpdater3;
            this.f21042d = atomicReferenceFieldUpdater4;
            this.f21043e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean a(AbstractC2403b<?> abstractC2403b, e eVar, e eVar2) {
            AtomicReferenceFieldUpdater<AbstractC2403b, e> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f21042d;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC2403b, eVar, eVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC2403b) == eVar);
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean b(AbstractC2403b<?> abstractC2403b, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<AbstractC2403b, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f21043e;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC2403b, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC2403b) == obj);
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean c(AbstractC2403b<?> abstractC2403b, l lVar, l lVar2) {
            AtomicReferenceFieldUpdater<AbstractC2403b, l> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f21041c;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC2403b, lVar, lVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC2403b) == lVar);
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final e d(AbstractC2403b<?> abstractC2403b, e eVar) {
            return this.f21042d.getAndSet(abstractC2403b, eVar);
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final l e(AbstractC2403b<?> abstractC2403b, l lVar) {
            return this.f21041c.getAndSet(abstractC2403b, lVar);
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final void f(l lVar, l lVar2) {
            this.f21040b.lazySet(lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final void g(l lVar, Thread thread) {
            this.f21039a.lazySet(lVar, thread);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$g */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2403b<V> f21044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ListenableFuture<? extends V> f21045b;

        public g(AbstractC2403b<V> abstractC2403b, ListenableFuture<? extends V> listenableFuture) {
            this.f21044a = abstractC2403b;
            this.f21045b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f21044a.f21026a != this) {
                return;
            }
            if (AbstractC2403b.f21024f.b(this.f21044a, this, AbstractC2403b.i(this.f21045b))) {
                AbstractC2403b.f(this.f21044a);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$h */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class h extends AbstractC0242b {
        private h() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean a(AbstractC2403b<?> abstractC2403b, e eVar, e eVar2) {
            synchronized (abstractC2403b) {
                try {
                    if (abstractC2403b.f21027b != eVar) {
                        return false;
                    }
                    abstractC2403b.f21027b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean b(AbstractC2403b<?> abstractC2403b, Object obj, Object obj2) {
            synchronized (abstractC2403b) {
                try {
                    if (abstractC2403b.f21026a != obj) {
                        return false;
                    }
                    abstractC2403b.f21026a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean c(AbstractC2403b<?> abstractC2403b, l lVar, l lVar2) {
            synchronized (abstractC2403b) {
                try {
                    if (abstractC2403b.f21028c != lVar) {
                        return false;
                    }
                    abstractC2403b.f21028c = lVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final e d(AbstractC2403b<?> abstractC2403b, e eVar) {
            e eVar2;
            synchronized (abstractC2403b) {
                eVar2 = abstractC2403b.f21027b;
                if (eVar2 != eVar) {
                    abstractC2403b.f21027b = eVar;
                }
            }
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final l e(AbstractC2403b<?> abstractC2403b, l lVar) {
            l lVar2;
            synchronized (abstractC2403b) {
                lVar2 = abstractC2403b.f21028c;
                if (lVar2 != lVar) {
                    abstractC2403b.f21028c = lVar;
                }
            }
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final void f(l lVar, l lVar2) {
            lVar.f21054b = lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final void g(l lVar, Thread thread) {
            lVar.f21053a = thread;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$i */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public interface i<V> extends ListenableFuture<V> {
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$j */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static abstract class j<V> extends AbstractC2403b<V> implements i<V> {
        @Override // com.google.common.util.concurrent.AbstractC2403b, java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f21026a instanceof c;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$k */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class k extends AbstractC0242b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Unsafe f21046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final long f21047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f21048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f21049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f21050e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final long f21051f;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.b$k$a */
        /* JADX INFO: compiled from: AbstractFuture.java */
        public class a implements PrivilegedExceptionAction<Unsafe> {
            public static Unsafe a() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }

            @Override // java.security.PrivilegedExceptionAction
            public final /* bridge */ /* synthetic */ Unsafe run() {
                return a();
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f21048c = unsafe.objectFieldOffset(AbstractC2403b.class.getDeclaredField("c"));
                f21047b = unsafe.objectFieldOffset(AbstractC2403b.class.getDeclaredField("b"));
                f21049d = unsafe.objectFieldOffset(AbstractC2403b.class.getDeclaredField("a"));
                f21050e = unsafe.objectFieldOffset(l.class.getDeclaredField("a"));
                f21051f = unsafe.objectFieldOffset(l.class.getDeclaredField("b"));
                f21046a = unsafe;
            } catch (Exception e11) {
                com.google.common.base.B.a(e11);
                throw new RuntimeException(e11);
            }
        }

        private k() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean a(AbstractC2403b<?> abstractC2403b, e eVar, e eVar2) {
            return C2405d.a(f21046a, abstractC2403b, f21047b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean b(AbstractC2403b<?> abstractC2403b, Object obj, Object obj2) {
            return C2406e.a(f21046a, abstractC2403b, f21049d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final boolean c(AbstractC2403b<?> abstractC2403b, l lVar, l lVar2) {
            return C2404c.a(f21046a, abstractC2403b, f21048c, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final e d(AbstractC2403b<?> abstractC2403b, e eVar) {
            e eVar2;
            do {
                eVar2 = abstractC2403b.f21027b;
                if (eVar == eVar2) {
                    return eVar2;
                }
            } while (!a(abstractC2403b, eVar2, eVar));
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final l e(AbstractC2403b<?> abstractC2403b, l lVar) {
            l lVar2;
            do {
                lVar2 = abstractC2403b.f21028c;
                if (lVar == lVar2) {
                    return lVar2;
                }
            } while (!c(abstractC2403b, lVar2, lVar));
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final void f(l lVar, l lVar2) {
            f21046a.putObject(lVar, f21051f, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b.AbstractC0242b
        public final void g(l lVar, Thread thread) {
            f21046a.putObject(lVar, f21050e, thread);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$l */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static final class l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final l f21052c = new l(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Thread f21053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile l f21054b;

        public l() {
            AbstractC2403b.f21024f.g(this, Thread.currentThread());
        }

        public l(boolean z10) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.common.util.concurrent.b$a] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v5 */
    static {
        boolean z10;
        AbstractC0242b hVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f21022d = z10;
        f21023e = Logger.getLogger(AbstractC2403b.class.getName());
        ?? r10 = 0;
        r10 = 0;
        try {
            hVar = new k();
            th = null;
        } catch (Throwable th) {
            th = th;
            try {
                hVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2403b.class, l.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2403b.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2403b.class, Object.class, "a"));
            } catch (Throwable th2) {
                hVar = new h();
                r10 = th2;
            }
        }
        f21024f = hVar;
        if (r10 != 0) {
            ?? r11 = f21023e;
            Level level = Level.SEVERE;
            r11.log(level, "UnsafeAtomicHelper is broken!", th);
            r11.log(level, "SafeAtomicHelper is broken!", r10);
        }
        f21025g = new Object();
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
    public static void f(AbstractC2403b<?> abstractC2403b) {
        e eVar = null;
        while (true) {
            abstractC2403b.getClass();
            for (l lVarE = f21024f.e(abstractC2403b, l.f21052c); lVarE != null; lVarE = lVarE.f21054b) {
                Thread thread = lVarE.f21053a;
                if (thread != null) {
                    lVarE.f21053a = null;
                    LockSupport.unpark(thread);
                }
            }
            abstractC2403b.d();
            e eVar2 = eVar;
            e eVarD = f21024f.d(abstractC2403b, e.f21035d);
            e eVar3 = eVar2;
            while (eVarD != null) {
                e eVar4 = eVarD.f21038c;
                eVarD.f21038c = eVar3;
                eVar3 = eVarD;
                eVarD = eVar4;
            }
            while (eVar3 != null) {
                eVar = eVar3.f21038c;
                Runnable runnable = eVar3.f21036a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    abstractC2403b = gVar.f21044a;
                    if (abstractC2403b.f21026a == gVar) {
                        if (f21024f.b(abstractC2403b, gVar, i(gVar.f21045b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVar3.f21037b;
                    Objects.requireNonNull(executor);
                    g(runnable, executor);
                }
                eVar3 = eVar;
            }
            return;
        }
    }

    public static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 57);
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            f21023e.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    public static Object h(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            Throwable th = ((c) obj).f21032b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f21034a);
        }
        if (obj == f21025g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object i(ListenableFuture<?> listenableFuture) {
        Throwable thA;
        if (listenableFuture instanceof i) {
            Object cVar = ((AbstractC2403b) listenableFuture).f21026a;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f21031a) {
                    cVar = cVar2.f21032b != null ? new c(false, cVar2.f21032b) : c.f21030d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((listenableFuture instanceof U6.a) && (thA = ((U6.a) listenableFuture).a()) != null) {
            return new d(thA);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!f21022d) && zIsCancelled) {
            c cVar3 = c.f21030d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objJ = j(listenableFuture);
            if (!zIsCancelled) {
                return objJ == null ? f21025g : objJ;
            }
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 84);
            sb2.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb2.append(strValueOf);
            return new c(false, new IllegalArgumentException(sb2.toString()));
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            String strValueOf2 = String.valueOf(listenableFuture);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 77);
            sb3.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb3.append(strValueOf2);
            return new d(new IllegalArgumentException(sb3.toString(), e10));
        } catch (ExecutionException e11) {
            if (!zIsCancelled) {
                return new d(e11.getCause());
            }
            String strValueOf3 = String.valueOf(listenableFuture);
            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 84);
            sb4.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb4.append(strValueOf3);
            return new c(false, new IllegalArgumentException(sb4.toString(), e11));
        } catch (Throwable th) {
            return new d(th);
        }
    }

    public static Object j(ListenableFuture listenableFuture) {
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

    @Override // U6.a
    public final Throwable a() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.f21026a;
        if (obj instanceof d) {
            return ((d) obj).f21034a;
        }
        return null;
    }

    public final void b(StringBuilder sb2) {
        try {
            Object objJ = j(this);
            sb2.append("SUCCESS, result=[");
            e(sb2, objJ);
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
    public void c(Runnable runnable, Executor executor) {
        e eVar;
        com.google.common.base.o.i(executor, "Executor was null.");
        if (!isDone() && (eVar = this.f21027b) != e.f21035d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f21038c = eVar;
                if (f21024f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f21027b;
                }
            } while (eVar != e.f21035d);
        }
        g(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f21026a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f21022d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f21029c : c.f21030d;
            Objects.requireNonNull(cVar);
        }
        AbstractC2403b<V> abstractC2403b = this;
        boolean z11 = false;
        while (true) {
            if (f21024f.b(abstractC2403b, obj, cVar)) {
                if (z10) {
                    abstractC2403b.k();
                }
                f(abstractC2403b);
                if (!(obj instanceof g)) {
                    return true;
                }
                ListenableFuture<? extends V> listenableFuture = ((g) obj).f21045b;
                if (!(listenableFuture instanceof i)) {
                    listenableFuture.cancel(z10);
                    return true;
                }
                abstractC2403b = (AbstractC2403b) listenableFuture;
                obj = abstractC2403b.f21026a;
                if (!(obj == null) && !(obj instanceof g)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = abstractC2403b.f21026a;
                if (!(obj instanceof g)) {
                    return z11;
                }
            }
        }
    }

    public void d() {
    }

    public final void e(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public V get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f21026a;
        if ((obj2 != null) && (!(obj2 instanceof g))) {
            return (V) h(obj2);
        }
        l lVar = this.f21028c;
        if (lVar != l.f21052c) {
            l lVar2 = new l();
            do {
                AbstractC0242b abstractC0242b = f21024f;
                abstractC0242b.f(lVar2, lVar);
                if (abstractC0242b.c(this, lVar, lVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m(lVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f21026a;
                    } while (!((obj != null) & (!(obj instanceof g))));
                    return (V) h(obj);
                }
                lVar = this.f21028c;
            } while (lVar != l.f21052c);
        }
        Object obj3 = this.f21026a;
        Objects.requireNonNull(obj3);
        return (V) h(obj3);
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f21026a;
        if ((obj != null) && (!(obj instanceof g))) {
            return (V) h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.f21028c;
            if (lVar != l.f21052c) {
                l lVar2 = new l();
                while (true) {
                    AbstractC0242b abstractC0242b = f21024f;
                    abstractC0242b.f(lVar2, lVar);
                    if (abstractC0242b.c(this, lVar, lVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f21026a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return (V) h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m(lVar2);
                        break;
                    }
                    lVar = this.f21028c;
                    if (lVar == l.f21052c) {
                    }
                }
            }
            Object obj3 = this.f21026a;
            Objects.requireNonNull(obj3);
            return (V) h(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f21026a;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return (V) h(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb2 = new StringBuilder(p183l7.i.e(28, lowerCase2));
        sb2.append("Waited ");
        sb2.append(j10);
        sb2.append(" ");
        sb2.append(lowerCase2);
        String string3 = sb2.toString();
        if (nanos + 1000 < 0) {
            String strConcat = String.valueOf(string3).concat(" (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strValueOf = String.valueOf(strConcat);
                StringBuilder sb3 = new StringBuilder(p183l7.i.e(strValueOf.length() + 21, lowerCase));
                sb3.append(strValueOf);
                sb3.append(jConvert);
                sb3.append(" ");
                sb3.append(lowerCase);
                String string4 = sb3.toString();
                if (z10) {
                    string4 = String.valueOf(string4).concat(",");
                }
                strConcat = String.valueOf(string4).concat(" ");
            }
            if (z10) {
                String strValueOf2 = String.valueOf(strConcat);
                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 33);
                sb4.append(strValueOf2);
                sb4.append(nanos2);
                sb4.append(" nanoseconds ");
                strConcat = sb4.toString();
            }
            string3 = String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(String.valueOf(string3).concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(androidx.camera.camera2.pipe.internal.j.k(p183l7.i.e(p183l7.i.e(5, string3), string), string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f21026a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f21026a;
        return (!(obj instanceof g)) & (obj != null);
    }

    public void k() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String l() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    public final void m(l lVar) {
        lVar.f21053a = null;
        while (true) {
            l lVar2 = this.f21028c;
            if (lVar2 == l.f21052c) {
                return;
            }
            l lVar3 = null;
            while (lVar2 != null) {
                l lVar4 = lVar2.f21054b;
                if (lVar2.f21053a != null) {
                    lVar3 = lVar2;
                } else if (lVar3 != null) {
                    lVar3.f21054b = lVar4;
                    if (lVar3.f21053a == null) {
                    }
                } else if (!f21024f.c(this, lVar2, lVar4)) {
                }
                lVar2 = lVar4;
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
    public boolean n(V v10) {
        if (v10 == null) {
            v10 = (V) f21025g;
        }
        if (!f21024f.b(this, null, v10)) {
            return false;
        }
        f(this);
        return true;
    }

    public boolean o(Throwable th) {
        th.getClass();
        if (!f21024f.b(this, null, new d(th))) {
            return false;
        }
        f(this);
        return true;
    }

    public boolean p(ListenableFuture<? extends V> listenableFuture) {
        d dVar;
        listenableFuture.getClass();
        Object obj = this.f21026a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f21024f.b(this, null, i(listenableFuture))) {
                    return false;
                }
                f(this);
                return true;
            }
            g gVar = new g(this, listenableFuture);
            if (f21024f.b(this, null, gVar)) {
                try {
                    listenableFuture.c(gVar, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f21033b;
                    }
                    f21024f.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f21026a;
        }
        if (obj instanceof c) {
            listenableFuture.cancel(((c) obj).f21031a);
        }
        return false;
    }

    public final boolean q() {
        Object obj = this.f21026a;
        return (obj instanceof c) && ((c) obj).f21031a;
    }

    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f21026a;
            if (obj instanceof g) {
                sb2.append(", setFuture=[");
                ListenableFuture<? extends V> listenableFuture = ((g) obj).f21045b;
                try {
                    if (listenableFuture == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(listenableFuture);
                    }
                } catch (RuntimeException e10) {
                    e = e10;
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e.getClass());
                } catch (StackOverflowError e11) {
                    e = e11;
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    string = l();
                    if (com.google.common.base.n.a(string)) {
                        string = null;
                    }
                } catch (RuntimeException | StackOverflowError e12) {
                    String strValueOf = String.valueOf(e12.getClass());
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 38);
                    sb3.append("Exception thrown from implementation: ");
                    sb3.append(strValueOf);
                    string = sb3.toString();
                }
                if (string != null) {
                    sb2.append(", info=[");
                    sb2.append(string);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                b(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
