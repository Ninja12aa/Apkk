package io.reactivex.observers;

import Fc.q;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: compiled from: SerializedObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> implements q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q<? super T> f30478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Gc.b f30480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Tc.a<Object> f30482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f30483f;

    public d(q<? super T> qVar) {
        this(qVar, false);
    }

    public d(q<? super T> qVar, boolean z10) {
        this.f30478a = qVar;
        this.f30479b = z10;
    }

    @Override // Gc.b
    public final void dispose() {
        this.f30480c.dispose();
    }

    @Override // Fc.q
    public final void onComplete() {
        if (this.f30483f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f30483f) {
                    return;
                }
                if (!this.f30481d) {
                    this.f30483f = true;
                    this.f30481d = true;
                    this.f30478a.onComplete();
                } else {
                    Tc.a<Object> aVar = this.f30482e;
                    if (aVar == null) {
                        aVar = new Tc.a<>(4);
                        this.f30482e = aVar;
                    }
                    aVar.a(NotificationLite.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        if (this.f30483f) {
            Vc.a.b(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f30483f) {
                    if (this.f30481d) {
                        this.f30483f = true;
                        Tc.a<Object> aVar = this.f30482e;
                        if (aVar == null) {
                            aVar = new Tc.a<>(4);
                            this.f30482e = aVar;
                        }
                        Object objError = NotificationLite.error(th);
                        if (this.f30479b) {
                            aVar.a(objError);
                        } else {
                            aVar.f8192b[0] = objError;
                        }
                        return;
                    }
                    this.f30483f = true;
                    this.f30481d = true;
                    z10 = false;
                }
                if (z10) {
                    Vc.a.b(th);
                } else {
                    this.f30478a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        int i10;
        Object[] objArr;
        if (this.f30483f) {
            return;
        }
        if (t10 == null) {
            this.f30480c.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f30483f) {
                    return;
                }
                if (this.f30481d) {
                    Tc.a<Object> aVar = this.f30482e;
                    if (aVar == null) {
                        aVar = new Tc.a<>(4);
                        this.f30482e = aVar;
                    }
                    aVar.a(NotificationLite.next(t10));
                    return;
                }
                this.f30481d = true;
                this.f30478a.onNext(t10);
                while (true) {
                    synchronized (this) {
                        try {
                            Tc.a<Object> aVar2 = this.f30482e;
                            if (aVar2 == null) {
                                this.f30481d = false;
                                return;
                            }
                            this.f30482e = null;
                            q<? super T> qVar = this.f30478a;
                            Object[] objArr2 = aVar2.f8192b;
                            while (objArr2 != null) {
                                int i11 = 0;
                                while (true) {
                                    i10 = aVar2.f8191a;
                                    if (i11 >= i10 || (objArr = objArr2[i11]) == null) {
                                        break;
                                    } else if (NotificationLite.acceptFull(objArr, qVar)) {
                                        return;
                                    } else {
                                        i11++;
                                    }
                                }
                                objArr2 = objArr2[i10];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        if (DisposableHelper.validate(this.f30480c, bVar)) {
            this.f30480c = bVar;
            this.f30478a.onSubscribe(this);
        }
    }
}
