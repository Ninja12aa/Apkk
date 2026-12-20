package Lc;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BasicIntQueueDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<T> extends AtomicInteger implements Kc.b<T> {
    @Override // Kc.f
    public final boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
