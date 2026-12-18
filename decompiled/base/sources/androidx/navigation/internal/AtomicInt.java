package androidx.navigation.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: AtomicInt.android.kt */
/* loaded from: classes.dex */
public final class AtomicInt {
    private final AtomicInteger atomicInt;

    public AtomicInt(int i) {
        this.atomicInt = new AtomicInteger(i);
    }

    public final int incrementAndGet$navigation_runtime_release() {
        return this.atomicInt.incrementAndGet();
    }

    public final int decrementAndGet$navigation_runtime_release() {
        return this.atomicInt.decrementAndGet();
    }

    public final int get$navigation_runtime_release() {
        return this.atomicInt.get();
    }
}
