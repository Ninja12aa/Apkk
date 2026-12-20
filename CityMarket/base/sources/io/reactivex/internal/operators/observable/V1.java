package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowTimed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class V1<T> extends AbstractC2896a<T, Fc.k<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f29684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fc.r f29685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f29686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29688h;

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    public static final class a<T> extends Lc.q<T, Object, Fc.k<T>> implements Gc.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f29689g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final TimeUnit f29690h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Fc.r f29691i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f29692j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f29693k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final long f29694l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Fc.r.c f29695m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f29696n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f29697o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Gc.b f29698p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Xc.d<T> f29699q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public volatile boolean f29700r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29701s;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.V1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        public static final class RunnableC0359a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f29702a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final a<?> f29703b;

            public RunnableC0359a(long j10, a<?> aVar) {
                this.f29702a = j10;
                this.f29703b = aVar;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // java.lang.Runnable
            public final void run() {
                a<?> aVar = this.f29703b;
                if (aVar.f4627d) {
                    aVar.f29700r = true;
                    aVar.f();
                } else {
                    aVar.f4626c.offer((U) this);
                }
                if (aVar.b()) {
                    aVar.g();
                }
            }
        }

        public a(Fc.q<? super Fc.k<T>> qVar, long j10, TimeUnit timeUnit, Fc.r rVar, int i10, long j11, boolean z10) {
            super(qVar, new Qc.a());
            this.f29701s = new AtomicReference<>();
            this.f29689g = j10;
            this.f29690h = timeUnit;
            this.f29691i = rVar;
            this.f29692j = i10;
            this.f29694l = j11;
            this.f29693k = z10;
            if (z10) {
                this.f29695m = rVar.a();
            } else {
                this.f29695m = null;
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f4627d = true;
        }

        public final void f() {
            DisposableHelper.dispose(this.f29701s);
            Fc.r.c cVar = this.f29695m;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [Xc.d<T>] */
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
        public final void g() {
            Qc.a aVar = (Qc.a) this.f4626c;
            Fc.q<? super V> qVar = this.f4625b;
            Xc.d<T> dVar = this.f29699q;
            int iAddAndGet = 1;
            while (!this.f29700r) {
                boolean z10 = this.f4628e;
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                boolean z12 = objPoll instanceof RunnableC0359a;
                if (z10 && (z11 || z12)) {
                    this.f29699q = null;
                    aVar.clear();
                    f();
                    Throwable th = this.f4629f;
                    if (th != null) {
                        dVar.onError(th);
                        return;
                    } else {
                        dVar.onComplete();
                        return;
                    }
                }
                if (z11) {
                    iAddAndGet = this.f4630a.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (z12) {
                    RunnableC0359a runnableC0359a = (RunnableC0359a) objPoll;
                    if (this.f29693k || this.f29697o == runnableC0359a.f29702a) {
                        dVar.onComplete();
                        this.f29696n = 0L;
                        dVar = (Xc.d<T>) Xc.d.a(this.f29692j);
                        this.f29699q = dVar;
                        qVar.onNext(dVar);
                    }
                } else {
                    dVar.onNext(NotificationLite.getValue(objPoll));
                    long j10 = this.f29696n + 1;
                    if (j10 >= this.f29694l) {
                        this.f29697o++;
                        this.f29696n = 0L;
                        dVar.onComplete();
                        dVar = (Xc.d<T>) Xc.d.a(this.f29692j);
                        this.f29699q = dVar;
                        this.f4625b.onNext(dVar);
                        if (this.f29693k) {
                            Gc.b bVar = this.f29701s.get();
                            bVar.dispose();
                            Fc.r.c cVar = this.f29695m;
                            RunnableC0359a runnableC0359a2 = new RunnableC0359a(this.f29697o, this);
                            long j11 = this.f29689g;
                            Gc.b bVarC = cVar.c(runnableC0359a2, j11, j11, this.f29690h);
                            AtomicReference<Gc.b> atomicReference = this.f29701s;
                            while (!atomicReference.compareAndSet(bVar, bVarC)) {
                                if (atomicReference.get() != bVar) {
                                    bVarC.dispose();
                                    break;
                                }
                            }
                        }
                    } else {
                        this.f29696n = j10;
                    }
                }
            }
            this.f29698p.dispose();
            aVar.clear();
            f();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f4628e = true;
            if (b()) {
                g();
            }
            this.f4625b.onComplete();
            f();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f4629f = th;
            this.f4628e = true;
            if (b()) {
                g();
            }
            this.f4625b.onError(th);
            f();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29700r) {
                return;
            }
            if (c()) {
                Xc.d<T> dVar = this.f29699q;
                dVar.onNext(t10);
                long j10 = this.f29696n + 1;
                if (j10 >= this.f29694l) {
                    this.f29697o++;
                    this.f29696n = 0L;
                    dVar.onComplete();
                    Xc.d<T> dVarA = Xc.d.a(this.f29692j);
                    this.f29699q = dVarA;
                    this.f4625b.onNext(dVarA);
                    if (this.f29693k) {
                        this.f29701s.get().dispose();
                        Fc.r.c cVar = this.f29695m;
                        RunnableC0359a runnableC0359a = new RunnableC0359a(this.f29697o, this);
                        long j11 = this.f29689g;
                        DisposableHelper.replace(this.f29701s, cVar.c(runnableC0359a, j11, j11, this.f29690h));
                    }
                } else {
                    this.f29696n = j10;
                }
                if (this.f4630a.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this.f4626c.offer((U) NotificationLite.next(t10));
                if (!b()) {
                    return;
                }
            }
            g();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Gc.b bVarE;
            if (DisposableHelper.validate(this.f29698p, bVar)) {
                this.f29698p = bVar;
                Fc.q<? super V> qVar = this.f4625b;
                qVar.onSubscribe(this);
                if (this.f4627d) {
                    return;
                }
                Xc.d<T> dVarA = Xc.d.a(this.f29692j);
                this.f29699q = dVarA;
                qVar.onNext(dVarA);
                RunnableC0359a runnableC0359a = new RunnableC0359a(this.f29697o, this);
                if (this.f29693k) {
                    Fc.r.c cVar = this.f29695m;
                    long j10 = this.f29689g;
                    bVarE = cVar.c(runnableC0359a, j10, j10, this.f29690h);
                } else {
                    Fc.r rVar = this.f29691i;
                    long j11 = this.f29689g;
                    bVarE = rVar.e(runnableC0359a, j11, j11, this.f29690h);
                }
                DisposableHelper.replace(this.f29701s, bVarE);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    public static final class b<T> extends Lc.q<T, Object, Fc.k<T>> implements Gc.b, Runnable {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final Object f29704o = new Object();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f29705g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final TimeUnit f29706h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Fc.r f29707i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f29708j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Gc.b f29709k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Xc.d<T> f29710l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29711m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public volatile boolean f29712n;

        public b(Fc.q<? super Fc.k<T>> qVar, long j10, TimeUnit timeUnit, Fc.r rVar, int i10) {
            super(qVar, new Qc.a());
            this.f29711m = new AtomicReference<>();
            this.f29705g = j10;
            this.f29706h = timeUnit;
            this.f29707i = rVar;
            this.f29708j = i10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f4627d = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [Xc.d<T>] */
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
        public final void f() {
            Qc.a aVar = (Qc.a) this.f4626c;
            Fc.q<? super V> qVar = this.f4625b;
            Xc.d<T> dVar = this.f29710l;
            int iAddAndGet = 1;
            while (true) {
                boolean z10 = this.f29712n;
                boolean z11 = this.f4628e;
                Object objPoll = aVar.poll();
                Object obj = f29704o;
                if (z11 && (objPoll == null || objPoll == obj)) {
                    break;
                }
                if (objPoll == null) {
                    iAddAndGet = this.f4630a.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll == obj) {
                    dVar.onComplete();
                    if (z10) {
                        this.f29709k.dispose();
                    } else {
                        dVar = (Xc.d<T>) Xc.d.a(this.f29708j);
                        this.f29710l = dVar;
                        qVar.onNext(dVar);
                    }
                } else {
                    dVar.onNext(NotificationLite.getValue(objPoll));
                }
            }
            this.f29710l = null;
            aVar.clear();
            DisposableHelper.dispose(this.f29711m);
            Throwable th = this.f4629f;
            if (th != null) {
                dVar.onError(th);
            } else {
                dVar.onComplete();
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f4628e = true;
            if (b()) {
                f();
            }
            DisposableHelper.dispose(this.f29711m);
            this.f4625b.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f4629f = th;
            this.f4628e = true;
            if (b()) {
                f();
            }
            DisposableHelper.dispose(this.f29711m);
            this.f4625b.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29712n) {
                return;
            }
            if (c()) {
                this.f29710l.onNext(t10);
                if (this.f4630a.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this.f4626c.offer((U) NotificationLite.next(t10));
                if (!b()) {
                    return;
                }
            }
            f();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29709k, bVar)) {
                this.f29709k = bVar;
                this.f29710l = Xc.d.a(this.f29708j);
                Fc.q<? super V> qVar = this.f4625b;
                qVar.onSubscribe(this);
                qVar.onNext(this.f29710l);
                if (this.f4627d) {
                    return;
                }
                Fc.r rVar = this.f29707i;
                long j10 = this.f29705g;
                DisposableHelper.replace(this.f29711m, rVar.e(this, j10, j10, this.f29706h));
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.f4627d) {
                this.f29712n = true;
                DisposableHelper.dispose(this.f29711m);
            }
            this.f4626c.offer((U) f29704o);
            if (b()) {
                f();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    public static final class c<T> extends Lc.q<T, Object, Fc.k<T>> implements Gc.b, Runnable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f29713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f29714h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final TimeUnit f29715i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Fc.r.c f29716j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f29717k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final LinkedList f29718l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Gc.b f29719m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public volatile boolean f29720n;

        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Xc.d<T> f29721a;

            public a(Xc.d<T> dVar) {
                this.f29721a = dVar;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                cVar.getClass();
                cVar.f4626c.offer((U) new b(this.f29721a, false));
                if (cVar.b()) {
                    cVar.f();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        public static final class b<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Xc.d<T> f29723a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f29724b;

            public b(Xc.d<T> dVar, boolean z10) {
                this.f29723a = dVar;
                this.f29724b = z10;
            }
        }

        public c(Fc.q<? super Fc.k<T>> qVar, long j10, long j11, TimeUnit timeUnit, Fc.r.c cVar, int i10) {
            super(qVar, new Qc.a());
            this.f29713g = j10;
            this.f29714h = j11;
            this.f29715i = timeUnit;
            this.f29716j = cVar;
            this.f29717k = i10;
            this.f29718l = new LinkedList();
        }

        @Override // Gc.b
        public final void dispose() {
            this.f4627d = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void f() {
            Qc.a aVar = (Qc.a) this.f4626c;
            Fc.q<? super V> qVar = this.f4625b;
            LinkedList linkedList = this.f29718l;
            int iAddAndGet = 1;
            while (!this.f29720n) {
                boolean z10 = this.f4628e;
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                boolean z12 = objPoll instanceof b;
                if (z10 && (z11 || z12)) {
                    aVar.clear();
                    Throwable th = this.f4629f;
                    if (th != null) {
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            ((Xc.d) it.next()).onError(th);
                        }
                    } else {
                        Iterator it2 = linkedList.iterator();
                        while (it2.hasNext()) {
                            ((Xc.d) it2.next()).onComplete();
                        }
                    }
                    this.f29716j.dispose();
                    linkedList.clear();
                    return;
                }
                if (z11) {
                    iAddAndGet = this.f4630a.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (z12) {
                    b bVar = (b) objPoll;
                    if (!bVar.f29724b) {
                        linkedList.remove(bVar.f29723a);
                        bVar.f29723a.onComplete();
                        if (linkedList.isEmpty() && this.f4627d) {
                            this.f29720n = true;
                        }
                    } else if (!this.f4627d) {
                        Xc.d dVarA = Xc.d.a(this.f29717k);
                        linkedList.add(dVarA);
                        qVar.onNext(dVarA);
                        this.f29716j.a(new a(dVarA), this.f29713g, this.f29715i);
                    }
                } else {
                    Iterator it3 = linkedList.iterator();
                    while (it3.hasNext()) {
                        ((Xc.d) it3.next()).onNext(objPoll);
                    }
                }
            }
            this.f29719m.dispose();
            this.f29716j.dispose();
            aVar.clear();
            linkedList.clear();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f4628e = true;
            if (b()) {
                f();
            }
            this.f4625b.onComplete();
            this.f29716j.dispose();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f4629f = th;
            this.f4628e = true;
            if (b()) {
                f();
            }
            this.f4625b.onError(th);
            this.f29716j.dispose();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(T t10) {
            if (c()) {
                Iterator it = this.f29718l.iterator();
                while (it.hasNext()) {
                    ((Xc.d) it.next()).onNext(t10);
                }
                if (this.f4630a.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this.f4626c.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            f();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29719m, bVar)) {
                this.f29719m = bVar;
                this.f4625b.onSubscribe(this);
                if (this.f4627d) {
                    return;
                }
                Xc.d dVarA = Xc.d.a(this.f29717k);
                this.f29718l.add(dVarA);
                this.f4625b.onNext(dVarA);
                this.f29716j.a(new a(dVarA), this.f29713g, this.f29715i);
                Fc.r.c cVar = this.f29716j;
                long j10 = this.f29714h;
                cVar.c(this, j10, j10, this.f29715i);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            Object bVar = new b(Xc.d.a(this.f29717k), true);
            if (!this.f4627d) {
                this.f4626c.offer((U) bVar);
            }
            if (b()) {
                f();
            }
        }
    }

    public V1(Fc.o<T> oVar, long j10, long j11, TimeUnit timeUnit, Fc.r rVar, long j12, int i10, boolean z10) {
        super(oVar);
        this.f29682b = j10;
        this.f29683c = j11;
        this.f29684d = timeUnit;
        this.f29685e = rVar;
        this.f29686f = j12;
        this.f29687g = i10;
        this.f29688h = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Fc.k<T>> qVar) {
        io.reactivex.observers.d dVar = new io.reactivex.observers.d(qVar);
        long j10 = this.f29682b;
        long j11 = this.f29683c;
        Fc.o<T> oVar = this.f29856a;
        if (j10 != j11) {
            oVar.subscribe(new c(dVar, j10, j11, this.f29684d, this.f29685e.a(), this.f29687g));
        } else {
            long j12 = this.f29686f;
            if (j12 != Long.MAX_VALUE) {
                oVar.subscribe(new a(dVar, j10, this.f29684d, this.f29685e, this.f29687g, j12, this.f29688h));
            } else {
                oVar.subscribe(new b(dVar, j10, this.f29684d, this.f29685e, this.f29687g));
            }
        }
    }
}
