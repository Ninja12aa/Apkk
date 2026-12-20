package Lc;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.operators.observable.C2958v;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: InnerQueuedObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o<T> f4616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Kc.f<T> f4618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f4619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4620e;

    public n(o<T> oVar, int i10) {
        this.f4616a = oVar;
        this.f4617b = i10;
    }

    @Override // Gc.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // Fc.q
    public final void onComplete() {
        C2958v.a aVar = (C2958v.a) this.f4616a;
        aVar.getClass();
        this.f4619d = true;
        aVar.b();
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        C2958v.a aVar = (C2958v.a) this.f4616a;
        Tc.b bVar = aVar.f30386f;
        bVar.getClass();
        if (!Tc.f.a(bVar, th)) {
            Vc.a.b(th);
            return;
        }
        if (aVar.f30385e == ErrorMode.IMMEDIATE) {
            aVar.f30389i.dispose();
        }
        this.f4619d = true;
        aVar.b();
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        int i10 = this.f4620e;
        o<T> oVar = this.f4616a;
        if (i10 != 0) {
            ((C2958v.a) oVar).b();
            return;
        }
        C2958v.a aVar = (C2958v.a) oVar;
        aVar.getClass();
        this.f4618c.offer(t10);
        aVar.b();
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            if (bVar instanceof Kc.b) {
                Kc.b bVar2 = (Kc.b) bVar;
                int iRequestFusion = bVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.f4620e = iRequestFusion;
                    this.f4618c = bVar2;
                    this.f4619d = true;
                    C2958v.a aVar = (C2958v.a) this.f4616a;
                    aVar.getClass();
                    this.f4619d = true;
                    aVar.b();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.f4620e = iRequestFusion;
                    this.f4618c = bVar2;
                    return;
                }
            }
            int i10 = -this.f4617b;
            this.f4618c = i10 < 0 ? new Qc.c<>(-i10) : new Qc.b<>(i10);
        }
    }
}
