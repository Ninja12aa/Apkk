package androidx.lifecycle;

/* compiled from: Lifecycle.jvm.kt */
/* loaded from: classes.dex */
public final class AtomicReference<V> {
    private final java.util.concurrent.atomic.AtomicReference base;

    public AtomicReference(V v) {
        this.base = new java.util.concurrent.atomic.AtomicReference(v);
    }

    public final V get() {
        return (V) this.base.get();
    }

    public final boolean compareAndSet(V v, V v2) {
        return AtomicReference$$ExternalSyntheticBackportWithForwarding0.m(this.base, v, v2);
    }
}
