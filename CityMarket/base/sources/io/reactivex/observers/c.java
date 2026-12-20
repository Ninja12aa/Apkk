package io.reactivex.observers;

import Fc.q;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: SafeObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T> implements q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q<? super T> f30475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Gc.b f30476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30477c;

    public c(q<? super T> qVar) {
        this.f30475a = qVar;
    }

    @Override // Gc.b
    public final void dispose() {
        this.f30476b.dispose();
    }

    @Override // Fc.q
    public final void onComplete() {
        if (this.f30477c) {
            return;
        }
        this.f30477c = true;
        Gc.b bVar = this.f30476b;
        q<? super T> qVar = this.f30475a;
        if (bVar != null) {
            try {
                qVar.onComplete();
                return;
            } catch (Throwable th) {
                Hc.b.a(th);
                Vc.a.b(th);
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            qVar.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                qVar.onError(nullPointerException);
            } catch (Throwable th2) {
                Hc.b.a(th2);
                Vc.a.b(new Hc.a(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            Hc.b.a(th3);
            Vc.a.b(new Hc.a(nullPointerException, th3));
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        if (this.f30477c) {
            Vc.a.b(th);
            return;
        }
        this.f30477c = true;
        Gc.b bVar = this.f30476b;
        q<? super T> qVar = this.f30475a;
        if (bVar != null) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                qVar.onError(th);
                return;
            } catch (Throwable th2) {
                Hc.b.a(th2);
                Vc.a.b(new Hc.a(th, th2));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            qVar.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                qVar.onError(new Hc.a(th, nullPointerException));
            } catch (Throwable th3) {
                Hc.b.a(th3);
                Vc.a.b(new Hc.a(th, nullPointerException, th3));
            }
        } catch (Throwable th4) {
            Hc.b.a(th4);
            Vc.a.b(new Hc.a(th, nullPointerException, th4));
        }
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        if (this.f30477c) {
            return;
        }
        Gc.b bVar = this.f30476b;
        q<? super T> qVar = this.f30475a;
        if (bVar == null) {
            this.f30477c = true;
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                qVar.onSubscribe(EmptyDisposable.INSTANCE);
                try {
                    qVar.onError(nullPointerException);
                    return;
                } catch (Throwable th) {
                    Hc.b.a(th);
                    Vc.a.b(new Hc.a(nullPointerException, th));
                    return;
                }
            } catch (Throwable th2) {
                Hc.b.a(th2);
                Vc.a.b(new Hc.a(nullPointerException, th2));
                return;
            }
        }
        if (t10 == null) {
            NullPointerException nullPointerException2 = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.f30476b.dispose();
                onError(nullPointerException2);
                return;
            } catch (Throwable th3) {
                Hc.b.a(th3);
                onError(new Hc.a(nullPointerException2, th3));
                return;
            }
        }
        try {
            qVar.onNext(t10);
        } catch (Throwable th4) {
            Hc.b.a(th4);
            try {
                this.f30476b.dispose();
                onError(th4);
            } catch (Throwable th5) {
                Hc.b.a(th5);
                onError(new Hc.a(th4, th5));
            }
        }
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        if (DisposableHelper.validate(this.f30476b, bVar)) {
            this.f30476b = bVar;
            try {
                this.f30475a.onSubscribe(this);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f30477c = true;
                try {
                    bVar.dispose();
                    Vc.a.b(th);
                } catch (Throwable th2) {
                    Hc.b.a(th2);
                    Vc.a.b(new Hc.a(th, th2));
                }
            }
        }
    }
}
