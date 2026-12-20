package io.reactivex.observers;

import Fc.h;
import Fc.q;
import Fc.t;
import Tc.k;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements q<T>, h<T>, t<T>, Fc.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q<? super T> f30471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference<Gc.b> f30472f;

    public enum EmptyObserver implements q<Object> {
        INSTANCE;

        @Override // Fc.q
        public void onComplete() {
        }

        @Override // Fc.q
        public void onError(Throwable th) {
        }

        @Override // Fc.q
        public void onNext(Object obj) {
        }

        @Override // Fc.q
        public void onSubscribe(Gc.b bVar) {
        }
    }

    public TestObserver() {
        this(EmptyObserver.INSTANCE);
    }

    public TestObserver(q<? super T> qVar) {
        this.f30472f = new AtomicReference<>();
        this.f30471e = qVar;
    }

    @Override // Gc.b
    public final void dispose() {
        DisposableHelper.dispose(this.f30472f);
    }

    @Override // Fc.q
    public final void onComplete() {
        CountDownLatch countDownLatch = this.f30467a;
        if (!this.f30470d) {
            this.f30470d = true;
            if (this.f30472f.get() == null) {
                this.f30469c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            Thread.currentThread();
            this.f30471e.onComplete();
        } finally {
            countDownLatch.countDown();
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        CountDownLatch countDownLatch = this.f30467a;
        boolean z10 = this.f30470d;
        k kVar = this.f30469c;
        if (!z10) {
            this.f30470d = true;
            if (this.f30472f.get() == null) {
                kVar.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            Thread.currentThread();
            if (th == null) {
                kVar.add(new NullPointerException("onError received a null Throwable"));
            } else {
                kVar.add(th);
            }
            this.f30471e.onError(th);
        } finally {
            countDownLatch.countDown();
        }
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        boolean z10 = this.f30470d;
        k kVar = this.f30469c;
        if (!z10) {
            this.f30470d = true;
            if (this.f30472f.get() == null) {
                kVar.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        Thread.currentThread();
        this.f30468b.add(t10);
        if (t10 == null) {
            kVar.add(new NullPointerException("onNext received a null value"));
        }
        this.f30471e.onNext(t10);
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        Thread.currentThread();
        k kVar = this.f30469c;
        if (bVar == null) {
            kVar.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        AtomicReference<Gc.b> atomicReference = this.f30472f;
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.dispose();
                if (atomicReference.get() != DisposableHelper.DISPOSED) {
                    kVar.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + bVar));
                    return;
                }
                return;
            }
        }
        this.f30471e.onSubscribe(bVar);
    }

    @Override // Fc.h
    public final void onSuccess(T t10) {
        onNext(t10);
        onComplete();
    }
}
