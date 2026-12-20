package Sc;

import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: DeferredScalarSubscription.java */
/* JADX INFO: loaded from: classes3.dex */
public class b<T> extends a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ue.b<? super T> f7901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f7902b;

    public b(Ue.b<? super T> bVar) {
        this.f7901a = bVar;
    }

    public void cancel() {
        set(4);
        this.f7902b = null;
    }

    @Override // Kc.f
    public final void clear() {
        lazySet(32);
        this.f7902b = null;
    }

    @Override // Kc.f
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(T t10) {
        int i10 = get();
        do {
            Ue.b<? super T> bVar = this.f7901a;
            if (i10 == 8) {
                this.f7902b = t10;
                lazySet(16);
                bVar.onNext(t10);
                if (get() != 4) {
                    bVar.onComplete();
                    return;
                }
                return;
            }
            if ((i10 & (-3)) != 0) {
                return;
            }
            if (i10 == 2) {
                lazySet(3);
                bVar.onNext(t10);
                if (get() != 4) {
                    bVar.onComplete();
                    return;
                }
                return;
            }
            this.f7902b = t10;
            if (compareAndSet(0, 1)) {
                return;
            } else {
                i10 = get();
            }
        } while (i10 != 4);
        this.f7902b = null;
    }

    @Override // Kc.f
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t10 = this.f7902b;
        this.f7902b = null;
        return t10;
    }

    @Override // Ue.c
    public final void request(long j10) {
        T t10;
        if (SubscriptionHelper.validate(j10)) {
            do {
                int i10 = get();
                if ((i10 & (-2)) != 0) {
                    return;
                }
                if (i10 == 1) {
                    if (!compareAndSet(1, 3) || (t10 = this.f7902b) == null) {
                        return;
                    }
                    this.f7902b = null;
                    Ue.b<? super T> bVar = this.f7901a;
                    bVar.onNext(t10);
                    if (get() != 4) {
                        bVar.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }
}
