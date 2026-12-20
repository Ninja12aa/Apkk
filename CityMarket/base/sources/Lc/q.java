package Lc;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: QueueDrainObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q<T, U, V> extends s implements Fc.q<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.q<? super V> f4625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kc.e<U> f4626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f4627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f4628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Throwable f4629f;

    public q(Fc.q<? super V> qVar, Kc.e<U> eVar) {
        this.f4625b = qVar;
        this.f4626c = eVar;
    }

    public void a(Fc.q<? super V> qVar, U u10) {
    }

    public final boolean b() {
        return this.f4630a.getAndIncrement() == 0;
    }

    public final boolean c() {
        AtomicInteger atomicInteger = this.f4630a;
        return atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Object obj, Gc.b bVar) {
        AtomicInteger atomicInteger = this.f4630a;
        int i10 = atomicInteger.get();
        Fc.q<? super V> qVar = this.f4625b;
        Kc.e<U> eVar = this.f4626c;
        if (i10 == 0 && atomicInteger.compareAndSet(0, 1)) {
            a(qVar, obj);
            if (atomicInteger.addAndGet(-1) == 0) {
                return;
            }
        } else {
            eVar.offer(obj);
            if (!b()) {
                return;
            }
        }
        Tc.j.b(eVar, qVar, bVar, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, Gc.b bVar) {
        AtomicInteger atomicInteger = this.f4630a;
        int i10 = atomicInteger.get();
        Fc.q<? super V> qVar = this.f4625b;
        Kc.e<U> eVar = this.f4626c;
        if (i10 != 0 || !atomicInteger.compareAndSet(0, 1)) {
            eVar.offer(obj);
            if (!b()) {
                return;
            }
        } else if (eVar.isEmpty()) {
            a(qVar, obj);
            if (atomicInteger.addAndGet(-1) == 0) {
                return;
            }
        } else {
            eVar.offer(obj);
        }
        Tc.j.b(eVar, qVar, bVar, this);
    }
}
