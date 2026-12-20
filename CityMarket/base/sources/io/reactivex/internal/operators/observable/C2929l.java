package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2929l<T, U extends Collection<? super T>> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Callable<U> f30122d;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.l$a */
    /* JADX INFO: compiled from: ObservableBuffer.java */
    public static final class a<T, U extends Collection<? super T>> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super U> f30123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Callable<U> f30125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public U f30126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30127e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f30128f;

        public a(Fc.q<? super U> qVar, int i10, Callable<U> callable) {
            this.f30123a = qVar;
            this.f30124b = i10;
            this.f30125c = callable;
        }

        public final boolean a() {
            try {
                U uCall = this.f30125c.call();
                io.reactivex.internal.functions.a.b(uCall, "Empty buffer supplied");
                this.f30126d = uCall;
                return true;
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f30126d = null;
                Gc.b bVar = this.f30128f;
                Fc.q<? super U> qVar = this.f30123a;
                if (bVar == null) {
                    EmptyDisposable.error(th, qVar);
                    return false;
                }
                bVar.dispose();
                qVar.onError(th);
                return false;
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30128f.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            U u10 = this.f30126d;
            if (u10 != null) {
                this.f30126d = null;
                boolean zIsEmpty = u10.isEmpty();
                Fc.q<? super U> qVar = this.f30123a;
                if (!zIsEmpty) {
                    qVar.onNext(u10);
                }
                qVar.onComplete();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30126d = null;
            this.f30123a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            U u10 = this.f30126d;
            if (u10 != null) {
                u10.add(t10);
                int i10 = this.f30127e + 1;
                this.f30127e = i10;
                if (i10 >= this.f30124b) {
                    this.f30123a.onNext(u10);
                    this.f30127e = 0;
                    a();
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30128f, bVar)) {
                this.f30128f = bVar;
                this.f30123a.onSubscribe(this);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.l$b */
    /* JADX INFO: compiled from: ObservableBuffer.java */
    public static final class b<T, U extends Collection<? super T>> extends AtomicBoolean implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super U> f30129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Callable<U> f30132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f30133e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayDeque<U> f30134f = new ArrayDeque<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f30135g;

        public b(Fc.q<? super U> qVar, int i10, int i11, Callable<U> callable) {
            this.f30129a = qVar;
            this.f30130b = i10;
            this.f30131c = i11;
            this.f30132d = callable;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30133e.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            while (true) {
                ArrayDeque<U> arrayDeque = this.f30134f;
                boolean zIsEmpty = arrayDeque.isEmpty();
                Fc.q<? super U> qVar = this.f30129a;
                if (zIsEmpty) {
                    qVar.onComplete();
                    return;
                }
                qVar.onNext(arrayDeque.poll());
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30134f.clear();
            this.f30129a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            long j10 = this.f30135g;
            this.f30135g = 1 + j10;
            long j11 = j10 % ((long) this.f30131c);
            ArrayDeque<U> arrayDeque = this.f30134f;
            Fc.q<? super U> qVar = this.f30129a;
            if (j11 == 0) {
                try {
                    U uCall = this.f30132d.call();
                    io.reactivex.internal.functions.a.b(uCall, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                    arrayDeque.offer(uCall);
                } catch (Throwable th) {
                    arrayDeque.clear();
                    this.f30133e.dispose();
                    qVar.onError(th);
                    return;
                }
            }
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) it.next();
                collection.add(t10);
                if (this.f30130b <= collection.size()) {
                    it.remove();
                    qVar.onNext(collection);
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30133e, bVar)) {
                this.f30133e = bVar;
                this.f30129a.onSubscribe(this);
            }
        }
    }

    public C2929l(Fc.o<T> oVar, int i10, int i11, Callable<U> callable) {
        super(oVar);
        this.f30120b = i10;
        this.f30121c = i11;
        this.f30122d = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        Fc.o<T> oVar = this.f29856a;
        Callable<U> callable = this.f30122d;
        int i10 = this.f30121c;
        int i11 = this.f30120b;
        if (i10 != i11) {
            oVar.subscribe(new b(qVar, i11, i10, callable));
            return;
        }
        a aVar = new a(qVar, i11, callable);
        if (aVar.a()) {
            oVar.subscribe(aVar);
        }
    }
}
