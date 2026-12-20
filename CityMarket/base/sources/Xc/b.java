package Xc;

import Fc.q;
import Ic.o;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: compiled from: SerializedSubject.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T> extends c<T> implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<T> f9832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Tc.a<Object> f9834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f9835d;

    public b(c<T> cVar) {
        this.f9832a = cVar;
    }

    public final void a() {
        Tc.a<Object> aVar;
        int i10;
        Object[] objArr;
        while (true) {
            synchronized (this) {
                try {
                    aVar = this.f9834c;
                    if (aVar == null) {
                        this.f9833b = false;
                        return;
                    }
                    this.f9834c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Object[] objArr2 = aVar.f8192b;
            while (objArr2 != null) {
                int i11 = 0;
                while (true) {
                    i10 = aVar.f8191a;
                    if (i11 >= i10 || (objArr = objArr2[i11]) == null) {
                        break;
                    } else if (NotificationLite.acceptFull(objArr, this.f9832a)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                objArr2 = objArr2[i10];
            }
        }
    }

    @Override // Fc.q
    public final void onComplete() {
        if (this.f9835d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f9835d) {
                    return;
                }
                this.f9835d = true;
                if (!this.f9833b) {
                    this.f9833b = true;
                    this.f9832a.onComplete();
                    return;
                }
                Tc.a<Object> aVar = this.f9834c;
                if (aVar == null) {
                    aVar = new Tc.a<>(4);
                    this.f9834c = aVar;
                }
                aVar.a(NotificationLite.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        if (this.f9835d) {
            Vc.a.b(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f9835d) {
                    this.f9835d = true;
                    if (this.f9833b) {
                        Tc.a<Object> aVar = this.f9834c;
                        if (aVar == null) {
                            aVar = new Tc.a<>(4);
                            this.f9834c = aVar;
                        }
                        aVar.f8192b[0] = NotificationLite.error(th);
                        return;
                    }
                    this.f9833b = true;
                    z10 = false;
                }
                if (z10) {
                    Vc.a.b(th);
                } else {
                    this.f9832a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        if (this.f9835d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f9835d) {
                    return;
                }
                if (!this.f9833b) {
                    this.f9833b = true;
                    this.f9832a.onNext(t10);
                    a();
                } else {
                    Tc.a<Object> aVar = this.f9834c;
                    if (aVar == null) {
                        aVar = new Tc.a<>(4);
                        this.f9834c = aVar;
                    }
                    aVar.a(NotificationLite.next(t10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        boolean z10 = true;
        if (!this.f9835d) {
            synchronized (this) {
                try {
                    if (!this.f9835d) {
                        if (this.f9833b) {
                            Tc.a<Object> aVar = this.f9834c;
                            if (aVar == null) {
                                aVar = new Tc.a<>(4);
                                this.f9834c = aVar;
                            }
                            aVar.a(NotificationLite.disposable(bVar));
                            return;
                        }
                        this.f9833b = true;
                        z10 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z10) {
            bVar.dispose();
        } else {
            this.f9832a.onSubscribe(bVar);
            a();
        }
    }

    @Override // Fc.k
    public final void subscribeActual(q<? super T> qVar) {
        this.f9832a.subscribe(qVar);
    }

    @Override // Ic.o
    public final boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.f9832a);
    }
}
