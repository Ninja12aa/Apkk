package r3;

import Y2.AbstractC0483n0;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: r3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1717v extends AbstractC0483n0 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11693a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f11694b;

    public C1717v(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f11693a = atomicReferenceFieldUpdater;
        this.f11694b = atomicIntegerFieldUpdater;
    }

    @Override // Y2.AbstractC0483n0
    public final void a(B b2, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f11693a;
            if (atomicReferenceFieldUpdater.compareAndSet(b2, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(b2) == null);
    }

    @Override // Y2.AbstractC0483n0
    public final int b(B b2) {
        return this.f11694b.decrementAndGet(b2);
    }
}
