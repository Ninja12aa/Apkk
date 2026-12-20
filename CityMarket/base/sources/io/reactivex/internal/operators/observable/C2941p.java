package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableBufferTimed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2941p<T, U extends Collection<? super T>> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f30217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fc.r f30218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Callable<U> f30219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f30220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30221h;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p$a */
    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    public static final class a<T, U extends Collection<? super T>> extends Lc.q<T, U, U> implements Runnable, Gc.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Callable<U> f30222g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f30223h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final TimeUnit f30224i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f30225j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f30226k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final Fc.r.c f30227l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public U f30228m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Gc.b f30229n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Gc.b f30230o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f30231p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f30232q;

        public a(Fc.q<? super U> qVar, Callable<U> callable, long j10, TimeUnit timeUnit, int i10, boolean z10, Fc.r.c cVar) {
            super(qVar, new Qc.a());
            this.f30222g = callable;
            this.f30223h = j10;
            this.f30224i = timeUnit;
            this.f30225j = i10;
            this.f30226k = z10;
            this.f30227l = cVar;
        }

        @Override // Lc.q
        public final void a(Fc.q qVar, Object obj) {
            qVar.onNext((Collection) obj);
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f4627d) {
                return;
            }
            this.f4627d = true;
            this.f30230o.dispose();
            this.f30227l.dispose();
            synchronized (this) {
                this.f30228m = null;
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            U u10;
            this.f30227l.dispose();
            synchronized (this) {
                u10 = this.f30228m;
                this.f30228m = null;
            }
            this.f4626c.offer(u10);
            this.f4628e = true;
            if (b()) {
                Tc.j.b(this.f4626c, this.f4625b, this, this);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            synchronized (this) {
                this.f30228m = null;
            }
            this.f4625b.onError(th);
            this.f30227l.dispose();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            synchronized (this) {
                try {
                    U u10 = this.f30228m;
                    if (u10 == null) {
                        return;
                    }
                    u10.add(t10);
                    if (u10.size() < this.f30225j) {
                        return;
                    }
                    this.f30228m = null;
                    this.f30231p++;
                    if (this.f30226k) {
                        this.f30229n.dispose();
                    }
                    e(u10, this);
                    try {
                        U uCall = this.f30222g.call();
                        io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                        U u11 = uCall;
                        synchronized (this) {
                            this.f30228m = u11;
                            this.f30232q++;
                        }
                        if (this.f30226k) {
                            Fc.r.c cVar = this.f30227l;
                            long j10 = this.f30223h;
                            this.f30229n = cVar.c(this, j10, j10, this.f30224i);
                        }
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        this.f4625b.onError(th);
                        dispose();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Fc.q<? super V> qVar = this.f4625b;
            if (DisposableHelper.validate(this.f30230o, bVar)) {
                this.f30230o = bVar;
                try {
                    U uCall = this.f30222g.call();
                    io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                    this.f30228m = uCall;
                    qVar.onSubscribe(this);
                    TimeUnit timeUnit = this.f30224i;
                    Fc.r.c cVar = this.f30227l;
                    long j10 = this.f30223h;
                    this.f30229n = cVar.c(this, j10, j10, timeUnit);
                } catch (Throwable th) {
                    Hc.b.a(th);
                    bVar.dispose();
                    EmptyDisposable.error(th, qVar);
                    this.f30227l.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                U uCall = this.f30222g.call();
                io.reactivex.internal.functions.a.b(uCall, "The bufferSupplier returned a null buffer");
                U u10 = uCall;
                synchronized (this) {
                    U u11 = this.f30228m;
                    if (u11 != null && this.f30231p == this.f30232q) {
                        this.f30228m = u10;
                        e(u11, this);
                    }
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                dispose();
                this.f4625b.onError(th);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p$b */
    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    public static final class b<T, U extends Collection<? super T>> extends Lc.q<T, U, U> implements Runnable, Gc.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Callable<U> f30233g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f30234h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final TimeUnit f30235i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Fc.r f30236j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Gc.b f30237k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public U f30238l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final AtomicReference<Gc.b> f30239m;

        public b(Fc.q<? super U> qVar, Callable<U> callable, long j10, TimeUnit timeUnit, Fc.r rVar) {
            super(qVar, new Qc.a());
            this.f30239m = new AtomicReference<>();
            this.f30233g = callable;
            this.f30234h = j10;
            this.f30235i = timeUnit;
            this.f30236j = rVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Lc.q
        public final void a(Fc.q qVar, Object obj) {
            this.f4625b.onNext((Collection) obj);
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f30239m);
            this.f30237k.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            U u10;
            synchronized (this) {
                u10 = this.f30238l;
                this.f30238l = null;
            }
            if (u10 != null) {
                this.f4626c.offer(u10);
                this.f4628e = true;
                if (b()) {
                    Tc.j.b(this.f4626c, this.f4625b, null, this);
                }
            }
            DisposableHelper.dispose(this.f30239m);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            synchronized (this) {
                this.f30238l = null;
            }
            this.f4625b.onError(th);
            DisposableHelper.dispose(this.f30239m);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            synchronized (this) {
                try {
                    U u10 = this.f30238l;
                    if (u10 == null) {
                        return;
                    }
                    u10.add(t10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30237k, bVar)) {
                this.f30237k = bVar;
                try {
                    U uCall = this.f30233g.call();
                    io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                    this.f30238l = uCall;
                    this.f4625b.onSubscribe(this);
                    if (this.f4627d) {
                        return;
                    }
                    Fc.r rVar = this.f30236j;
                    long j10 = this.f30234h;
                    Gc.b bVarE = rVar.e(this, j10, j10, this.f30235i);
                    AtomicReference<Gc.b> atomicReference = this.f30239m;
                    while (!atomicReference.compareAndSet(null, bVarE)) {
                        if (atomicReference.get() != null) {
                            bVarE.dispose();
                            return;
                        }
                    }
                } catch (Throwable th) {
                    Hc.b.a(th);
                    dispose();
                    EmptyDisposable.error(th, this.f4625b);
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            U u10;
            try {
                U uCall = this.f30233g.call();
                io.reactivex.internal.functions.a.b(uCall, "The bufferSupplier returned a null buffer");
                U u11 = uCall;
                synchronized (this) {
                    try {
                        u10 = this.f30238l;
                        if (u10 != null) {
                            this.f30238l = u11;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (u10 == null) {
                    DisposableHelper.dispose(this.f30239m);
                } else {
                    d(u10, this);
                }
            } catch (Throwable th2) {
                Hc.b.a(th2);
                this.f4625b.onError(th2);
                dispose();
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p$c */
    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    public static final class c<T, U extends Collection<? super T>> extends Lc.q<T, U, U> implements Runnable, Gc.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Callable<U> f30240g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f30241h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f30242i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final TimeUnit f30243j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Fc.r.c f30244k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final LinkedList f30245l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Gc.b f30246m;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p$c$a */
        /* JADX INFO: compiled from: ObservableBufferTimed.java */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final U f30247a;

            public a(U u10) {
                this.f30247a = u10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (c.this) {
                    c.this.f30245l.remove(this.f30247a);
                }
                c cVar = c.this;
                cVar.e(this.f30247a, cVar.f30244k);
            }
        }

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p$c$b */
        /* JADX INFO: compiled from: ObservableBufferTimed.java */
        public final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final U f30249a;

            public b(U u10) {
                this.f30249a = u10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (c.this) {
                    c.this.f30245l.remove(this.f30249a);
                }
                c cVar = c.this;
                cVar.e(this.f30249a, cVar.f30244k);
            }
        }

        public c(Fc.q<? super U> qVar, Callable<U> callable, long j10, long j11, TimeUnit timeUnit, Fc.r.c cVar) {
            super(qVar, new Qc.a());
            this.f30240g = callable;
            this.f30241h = j10;
            this.f30242i = j11;
            this.f30243j = timeUnit;
            this.f30244k = cVar;
            this.f30245l = new LinkedList();
        }

        @Override // Lc.q
        public final void a(Fc.q qVar, Object obj) {
            qVar.onNext((Collection) obj);
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f4627d) {
                return;
            }
            this.f4627d = true;
            synchronized (this) {
                this.f30245l.clear();
            }
            this.f30246m.dispose();
            this.f30244k.dispose();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f30245l);
                this.f30245l.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f4626c.offer((U) ((Collection) it.next()));
            }
            this.f4628e = true;
            if (b()) {
                Tc.j.b(this.f4626c, this.f4625b, this.f30244k, this);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f4628e = true;
            synchronized (this) {
                this.f30245l.clear();
            }
            this.f4625b.onError(th);
            this.f30244k.dispose();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            synchronized (this) {
                try {
                    Iterator it = this.f30245l.iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(t10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Fc.r.c cVar = this.f30244k;
            Fc.q<? super V> qVar = this.f4625b;
            if (DisposableHelper.validate(this.f30246m, bVar)) {
                this.f30246m = bVar;
                try {
                    U uCall = this.f30240g.call();
                    io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                    U u10 = uCall;
                    this.f30245l.add(u10);
                    qVar.onSubscribe(this);
                    TimeUnit timeUnit = this.f30243j;
                    Fc.r.c cVar2 = this.f30244k;
                    long j10 = this.f30242i;
                    cVar2.c(this, j10, j10, timeUnit);
                    cVar.a(new b(u10), this.f30241h, this.f30243j);
                } catch (Throwable th) {
                    Hc.b.a(th);
                    bVar.dispose();
                    EmptyDisposable.error(th, qVar);
                    cVar.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f4627d) {
                return;
            }
            try {
                U uCall = this.f30240g.call();
                io.reactivex.internal.functions.a.b(uCall, "The bufferSupplier returned a null buffer");
                U u10 = uCall;
                synchronized (this) {
                    try {
                        if (this.f4627d) {
                            return;
                        }
                        this.f30245l.add(u10);
                        this.f30244k.a(new a(u10), this.f30241h, this.f30243j);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Hc.b.a(th2);
                this.f4625b.onError(th2);
                dispose();
            }
        }
    }

    public C2941p(Fc.o<T> oVar, long j10, long j11, TimeUnit timeUnit, Fc.r rVar, Callable<U> callable, int i10, boolean z10) {
        super(oVar);
        this.f30215b = j10;
        this.f30216c = j11;
        this.f30217d = timeUnit;
        this.f30218e = rVar;
        this.f30219f = callable;
        this.f30220g = i10;
        this.f30221h = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        long j10 = this.f30215b;
        long j11 = this.f30216c;
        Fc.o<T> oVar = this.f29856a;
        if (j10 == j11 && this.f30220g == Integer.MAX_VALUE) {
            oVar.subscribe(new b(new io.reactivex.observers.d(qVar), this.f30219f, this.f30215b, this.f30217d, this.f30218e));
            return;
        }
        Fc.r.c cVarA = this.f30218e.a();
        if (j10 != j11) {
            oVar.subscribe(new c(new io.reactivex.observers.d(qVar), this.f30219f, this.f30215b, this.f30216c, this.f30217d, cVarA));
            return;
        }
        oVar.subscribe(new a(new io.reactivex.observers.d(qVar), this.f30219f, this.f30215b, this.f30217d, this.f30220g, this.f30221h, cVarA));
    }
}
