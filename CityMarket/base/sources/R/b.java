package R;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ChainingListenableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public class b<I, O> extends d<O> implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public R.a<? super I, ? extends O> f6412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedBlockingQueue f6413d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CountDownLatch f6414e = new CountDownLatch(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ListenableFuture<? extends I> f6415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile ListenableFuture<? extends O> f6416g;

    /* JADX INFO: compiled from: ChainingListenableFuture.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f6417a;

        public a(ListenableFuture listenableFuture) {
            this.f6417a = listenableFuture;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    b bVar = b.this;
                    Object objB = g.b(this.f6417a);
                    h0.b.a<V> aVar = bVar.f6420b;
                    if (aVar != 0) {
                        aVar.a((V) objB);
                    }
                } catch (CancellationException unused) {
                    b.this.cancel(false);
                } catch (ExecutionException e10) {
                    b bVar2 = b.this;
                    Throwable cause = e10.getCause();
                    h0.b.a<V> aVar2 = bVar2.f6420b;
                    if (aVar2 != 0) {
                        aVar2.c(cause);
                    }
                }
            } finally {
                b.this.f6416g = null;
            }
        }
    }

    public b(R.a<? super I, ? extends O> aVar, ListenableFuture<? extends I> listenableFuture) {
        aVar.getClass();
        this.f6412c = aVar;
        listenableFuture.getClass();
        this.f6415f = listenableFuture;
    }

    public static Object a(LinkedBlockingQueue linkedBlockingQueue) {
        Object objTake;
        boolean z10 = false;
        while (true) {
            try {
                objTake = linkedBlockingQueue.take();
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
        return objTake;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // R.d, java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean z11 = false;
        if (!this.f6419a.cancel(z10)) {
            return false;
        }
        while (true) {
            try {
                this.f6413d.put(Boolean.valueOf(z10));
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        ListenableFuture<? extends I> listenableFuture = this.f6415f;
        if (listenableFuture != null) {
            listenableFuture.cancel(z10);
        }
        ListenableFuture<? extends O> listenableFuture2 = this.f6416g;
        if (listenableFuture2 != null) {
            listenableFuture2.cancel(z10);
        }
        return true;
    }

    @Override // R.d, java.util.concurrent.Future
    public final O get() throws ExecutionException, InterruptedException {
        if (!this.f6419a.isDone()) {
            ListenableFuture<? extends I> listenableFuture = this.f6415f;
            if (listenableFuture != null) {
                listenableFuture.get();
            }
            this.f6414e.await();
            ListenableFuture<? extends O> listenableFuture2 = this.f6416g;
            if (listenableFuture2 != null) {
                listenableFuture2.get();
            }
        }
        return (O) this.f6419a.get();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // R.d, java.util.concurrent.Future
    public final O get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!this.f6419a.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            ListenableFuture<? extends I> listenableFuture = this.f6415f;
            if (listenableFuture != null) {
                long jNanoTime = System.nanoTime();
                listenableFuture.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (!this.f6414e.await(j10, timeUnit)) {
                throw new TimeoutException();
            }
            j10 -= Math.max(0L, System.nanoTime() - jNanoTime2);
            ListenableFuture<? extends O> listenableFuture2 = this.f6416g;
            if (listenableFuture2 != null) {
                listenableFuture2.get(j10, timeUnit);
            }
        }
        return (O) this.f6419a.get(j10, timeUnit);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [R.a<? super I, ? extends O>, com.google.common.util.concurrent.ListenableFuture<? extends I>] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r10 = (R.a<? super I, ? extends O>) null;
        try {
            try {
                try {
                    try {
                        try {
                            ListenableFuture<? extends O> listenableFutureApply = this.f6412c.apply(g.b(this.f6415f));
                            this.f6416g = listenableFutureApply;
                            if (!this.f6419a.isCancelled()) {
                                listenableFutureApply.c(new a(listenableFutureApply), androidx.camera.core.impl.utils.executor.a.a());
                            } else {
                                listenableFutureApply.cancel(((Boolean) a(this.f6413d)).booleanValue());
                                this.f6416g = null;
                            }
                        } catch (Exception e10) {
                            h0.b.a<V> aVar = this.f6420b;
                            if (aVar != 0) {
                                aVar.c(e10);
                            }
                        }
                    } catch (Error e11) {
                        h0.b.a<V> aVar2 = this.f6420b;
                        if (aVar2 != 0) {
                            aVar2.c(e11);
                        }
                    }
                } finally {
                    this.f6412c = null;
                    this.f6415f = null;
                    this.f6414e.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                h0.b.a<V> aVar3 = this.f6420b;
                if (aVar3 != 0) {
                    aVar3.c(cause);
                }
            }
        } catch (UndeclaredThrowableException e13) {
            Throwable cause2 = e13.getCause();
            h0.b.a<V> aVar4 = this.f6420b;
            if (aVar4 != 0) {
                aVar4.c(cause2);
            }
        }
    }
}
