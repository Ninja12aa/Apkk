package Sc;

import Kc.c;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BasicIntQueueSubscription.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T> extends AtomicInteger implements c, Ue.c {
    @Override // Kc.f
    public final boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
