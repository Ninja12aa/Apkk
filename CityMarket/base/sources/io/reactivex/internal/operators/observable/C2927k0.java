package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableGroupJoin.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2927k0<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC2896a<TLeft, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<? extends TRight> f30089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.n<? super TLeft, ? extends Fc.o<TLeftEnd>> f30090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.n<? super TRight, ? extends Fc.o<TRightEnd>> f30091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ic.c<? super TLeft, ? super Fc.k<TRight>, ? extends R> f30092e;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k0$a */
    /* JADX INFO: compiled from: ObservableGroupJoin.java */
    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Gc.b, b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f30093a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Ic.n<? super TLeft, ? extends Fc.o<TLeftEnd>> f30099g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Ic.n<? super TRight, ? extends Fc.o<TRightEnd>> f30100h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Ic.c<? super TLeft, ? super Fc.k<TRight>, ? extends R> f30101i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30103k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f30104l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public volatile boolean f30105m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Gc.a f30095c = new Gc.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Qc.c<Object> f30094b = new Qc.c<>(Fc.k.bufferSize());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LinkedHashMap f30096d = new LinkedHashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LinkedHashMap f30097e = new LinkedHashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicReference<Throwable> f30098f = new AtomicReference<>();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AtomicInteger f30102j = new AtomicInteger(2);

        public a(Fc.q<? super R> qVar, Ic.n<? super TLeft, ? extends Fc.o<TLeftEnd>> nVar, Ic.n<? super TRight, ? extends Fc.o<TRightEnd>> nVar2, Ic.c<? super TLeft, ? super Fc.k<TRight>, ? extends R> cVar) {
            this.f30093a = qVar;
            this.f30099g = nVar;
            this.f30100h = nVar2;
            this.f30101i = cVar;
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void a(boolean z10, c cVar) {
            synchronized (this) {
                this.f30094b.a(z10 ? 3 : 4, cVar);
            }
            f();
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void b(Throwable th) {
            if (Tc.f.a(this.f30098f, th)) {
                f();
            } else {
                Vc.a.b(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void c(d dVar) {
            this.f30095c.c(dVar);
            this.f30102j.decrementAndGet();
            f();
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void d(Object obj, boolean z10) {
            synchronized (this) {
                this.f30094b.a(z10 ? 1 : 2, obj);
            }
            f();
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f30105m) {
                return;
            }
            this.f30105m = true;
            this.f30095c.dispose();
            if (getAndIncrement() == 0) {
                this.f30094b.clear();
            }
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void e(Throwable th) {
            if (!Tc.f.a(this.f30098f, th)) {
                Vc.a.b(th);
            } else {
                this.f30102j.decrementAndGet();
                f();
            }
        }

        public final void f() {
            if (getAndIncrement() != 0) {
                return;
            }
            Qc.c<?> cVar = this.f30094b;
            Fc.q<? super R> qVar = this.f30093a;
            int iAddAndGet = 1;
            while (!this.f30105m) {
                if (this.f30098f.get() != null) {
                    cVar.clear();
                    this.f30095c.dispose();
                    g(qVar);
                    return;
                }
                boolean z10 = this.f30102j.get() == 0;
                Integer num = (Integer) cVar.poll();
                boolean z11 = num == null;
                if (z10 && z11) {
                    Iterator it = this.f30096d.values().iterator();
                    while (it.hasNext()) {
                        ((Xc.d) it.next()).onComplete();
                    }
                    this.f30096d.clear();
                    this.f30097e.clear();
                    this.f30095c.dispose();
                    qVar.onComplete();
                    return;
                }
                if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = cVar.poll();
                    if (num == 1) {
                        Xc.d dVar = new Xc.d(Fc.k.bufferSize(), true);
                        int i10 = this.f30103k;
                        this.f30103k = i10 + 1;
                        this.f30096d.put(Integer.valueOf(i10), dVar);
                        try {
                            Fc.o oVarApply = this.f30099g.apply(objPoll);
                            io.reactivex.internal.functions.a.b(oVarApply, "The leftEnd returned a null ObservableSource");
                            Fc.o oVar = oVarApply;
                            c cVar2 = new c(this, true, i10);
                            this.f30095c.a(cVar2);
                            oVar.subscribe(cVar2);
                            if (this.f30098f.get() != null) {
                                cVar.clear();
                                this.f30095c.dispose();
                                g(qVar);
                                return;
                            }
                            try {
                                R rApply = this.f30101i.apply(objPoll, dVar);
                                io.reactivex.internal.functions.a.b(rApply, "The resultSelector returned a null value");
                                qVar.onNext(rApply);
                                Iterator it2 = this.f30097e.values().iterator();
                                while (it2.hasNext()) {
                                    dVar.onNext(it2.next());
                                }
                            } catch (Throwable th) {
                                h(th, qVar, cVar);
                                return;
                            }
                        } catch (Throwable th2) {
                            h(th2, qVar, cVar);
                            return;
                        }
                    } else if (num == 2) {
                        int i11 = this.f30104l;
                        this.f30104l = i11 + 1;
                        this.f30097e.put(Integer.valueOf(i11), objPoll);
                        try {
                            Fc.o oVarApply2 = this.f30100h.apply(objPoll);
                            io.reactivex.internal.functions.a.b(oVarApply2, "The rightEnd returned a null ObservableSource");
                            Fc.o oVar2 = oVarApply2;
                            c cVar3 = new c(this, false, i11);
                            this.f30095c.a(cVar3);
                            oVar2.subscribe(cVar3);
                            if (this.f30098f.get() != null) {
                                cVar.clear();
                                this.f30095c.dispose();
                                g(qVar);
                                return;
                            } else {
                                Iterator it3 = this.f30096d.values().iterator();
                                while (it3.hasNext()) {
                                    ((Xc.d) it3.next()).onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            h(th3, qVar, cVar);
                            return;
                        }
                    } else if (num == 3) {
                        c cVar4 = (c) objPoll;
                        Xc.d dVar2 = (Xc.d) this.f30096d.remove(Integer.valueOf(cVar4.f30108c));
                        this.f30095c.b(cVar4);
                        if (dVar2 != null) {
                            dVar2.onComplete();
                        }
                    } else if (num == 4) {
                        c cVar5 = (c) objPoll;
                        this.f30097e.remove(Integer.valueOf(cVar5.f30108c));
                        this.f30095c.b(cVar5);
                    }
                }
            }
            cVar.clear();
        }

        public final void g(Fc.q<?> qVar) {
            Throwable thB = Tc.f.b(this.f30098f);
            LinkedHashMap linkedHashMap = this.f30096d;
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ((Xc.d) it.next()).onError(thB);
            }
            linkedHashMap.clear();
            this.f30097e.clear();
            qVar.onError(thB);
        }

        public final void h(Throwable th, Fc.q<?> qVar, Qc.c<?> cVar) {
            Hc.b.a(th);
            Tc.f.a(this.f30098f, th);
            cVar.clear();
            this.f30095c.dispose();
            g(qVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k0$b */
    /* JADX INFO: compiled from: ObservableGroupJoin.java */
    public interface b {
        void a(boolean z10, c cVar);

        void b(Throwable th);

        void c(d dVar);

        void d(Object obj, boolean z10);

        void e(Throwable th);
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k0$c */
    /* JADX INFO: compiled from: ObservableGroupJoin.java */
    public static final class c extends AtomicReference<Gc.b> implements Fc.q<Object>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f30106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f30107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30108c;

        public c(b bVar, boolean z10, int i10) {
            this.f30106a = bVar;
            this.f30107b = z10;
            this.f30108c = i10;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30106a.a(this.f30107b, this);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30106a.b(th);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            if (DisposableHelper.dispose(this)) {
                this.f30106a.a(this.f30107b, this);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k0$d */
    /* JADX INFO: compiled from: ObservableGroupJoin.java */
    public static final class d extends AtomicReference<Gc.b> implements Fc.q<Object>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f30109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f30110b;

        public d(b bVar, boolean z10) {
            this.f30109a = bVar;
            this.f30110b = z10;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30109a.c(this);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30109a.e(th);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            this.f30109a.d(obj, this.f30110b);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public C2927k0(Fc.o<TLeft> oVar, Fc.o<? extends TRight> oVar2, Ic.n<? super TLeft, ? extends Fc.o<TLeftEnd>> nVar, Ic.n<? super TRight, ? extends Fc.o<TRightEnd>> nVar2, Ic.c<? super TLeft, ? super Fc.k<TRight>, ? extends R> cVar) {
        super(oVar);
        this.f30089b = oVar2;
        this.f30090c = nVar;
        this.f30091d = nVar2;
        this.f30092e = cVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        a aVar = new a(qVar, this.f30090c, this.f30091d, this.f30092e);
        qVar.onSubscribe(aVar);
        d dVar = new d(aVar, true);
        Gc.a aVar2 = aVar.f30095c;
        aVar2.a(dVar);
        d dVar2 = new d(aVar, false);
        aVar2.a(dVar2);
        this.f29856a.subscribe(dVar);
        this.f30089b.subscribe(dVar2);
    }
}
