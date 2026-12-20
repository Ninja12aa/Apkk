package Gc;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ReferenceDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c<T> extends AtomicReference<T> implements b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(T t10) {
        super(t10);
        io.reactivex.internal.functions.a.b(t10, "value is null");
    }

    public abstract void a(T t10);

    @Override // Gc.b
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }
}
