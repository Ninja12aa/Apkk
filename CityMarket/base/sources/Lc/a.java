package Lc;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: BasicFuseableObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T, R> implements Fc.q<T>, Kc.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.q<? super R> f4586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Gc.b f4587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Kc.b<T> f4588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4590e;

    public a(Fc.q<? super R> qVar) {
        this.f4586a = qVar;
    }

    public final void a(Throwable th) {
        Hc.b.a(th);
        this.f4587b.dispose();
        onError(th);
    }

    @Override // Kc.f
    public void clear() {
        this.f4588c.clear();
    }

    @Override // Gc.b
    public final void dispose() {
        this.f4587b.dispose();
    }

    @Override // Kc.f
    public final boolean isEmpty() {
        return this.f4588c.isEmpty();
    }

    @Override // Kc.f
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // Fc.q
    public void onComplete() {
        if (this.f4589d) {
            return;
        }
        this.f4589d = true;
        this.f4586a.onComplete();
    }

    @Override // Fc.q
    public void onError(Throwable th) {
        if (this.f4589d) {
            Vc.a.b(th);
        } else {
            this.f4589d = true;
            this.f4586a.onError(th);
        }
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        if (DisposableHelper.validate(this.f4587b, bVar)) {
            this.f4587b = bVar;
            if (bVar instanceof Kc.b) {
                this.f4588c = (Kc.b) bVar;
            }
            this.f4586a.onSubscribe(this);
        }
    }

    @Override // Kc.c
    public int requestFusion(int i10) {
        Kc.b<T> bVar = this.f4588c;
        if (bVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = bVar.requestFusion(i10);
        if (iRequestFusion == 0) {
            return iRequestFusion;
        }
        this.f4590e = iRequestFusion;
        return iRequestFusion;
    }
}
