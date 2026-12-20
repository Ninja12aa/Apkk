package Lc;

/* JADX INFO: compiled from: DeferredScalarDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public class j<T> extends b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.q<? super T> f4603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f4604b;

    public j(Fc.q<? super T> qVar) {
        this.f4603a = qVar;
    }

    public final void a(T t10) {
        int i10 = get();
        if ((i10 & 54) != 0) {
            return;
        }
        Fc.q<? super T> qVar = this.f4603a;
        if (i10 == 8) {
            this.f4604b = t10;
            lazySet(16);
            qVar.onNext(null);
        } else {
            lazySet(2);
            qVar.onNext(t10);
        }
        if (get() != 4) {
            qVar.onComplete();
        }
    }

    @Override // Kc.f
    public final void clear() {
        lazySet(32);
        this.f4604b = null;
    }

    @Override // Gc.b
    public void dispose() {
        set(4);
        this.f4604b = null;
    }

    @Override // Kc.f
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(T t10) {
        a(t10);
    }

    @Override // Kc.f
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        T t10 = this.f4604b;
        this.f4604b = null;
        lazySet(32);
        return t10;
    }

    @Override // Kc.c
    public final int requestFusion(int i10) {
        lazySet(8);
        return 2;
    }
}
