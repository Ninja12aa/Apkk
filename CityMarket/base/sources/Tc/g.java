package Tc;

import Fc.q;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: HalfSerializer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    private g() {
        throw new IllegalStateException("No instances!");
    }

    public static void a(q<?> qVar, AtomicInteger atomicInteger, b bVar) {
        if (atomicInteger.getAndIncrement() == 0) {
            bVar.getClass();
            Throwable thB = f.b(bVar);
            if (thB != null) {
                qVar.onError(thB);
            } else {
                qVar.onComplete();
            }
        }
    }

    public static void b(q<?> qVar, Throwable th, AtomicInteger atomicInteger, b bVar) {
        bVar.getClass();
        if (!f.a(bVar, th)) {
            Vc.a.b(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            qVar.onError(f.b(bVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void c(q<? super T> qVar, T t10, AtomicInteger atomicInteger, b bVar) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            qVar.onNext(t10);
            if (atomicInteger.decrementAndGet() != 0) {
                bVar.getClass();
                Throwable thB = f.b(bVar);
                if (thB != null) {
                    qVar.onError(thB);
                } else {
                    qVar.onComplete();
                }
            }
        }
    }
}
