package O2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W extends AbstractC0300o5 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2671a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2672b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2673c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2674d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f2675e;

    public W(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f2671a = atomicReferenceFieldUpdater;
        this.f2672b = atomicReferenceFieldUpdater2;
        this.f2673c = atomicReferenceFieldUpdater3;
        this.f2674d = atomicReferenceFieldUpdater4;
        this.f2675e = atomicReferenceFieldUpdater5;
    }

    @Override // O2.AbstractC0300o5
    public final V a(AbstractC0185d0 abstractC0185d0) {
        return (V) this.f2674d.getAndSet(abstractC0185d0, V.f2661d);
    }

    @Override // O2.AbstractC0300o5
    public final C0175c0 b(AbstractC0185d0 abstractC0185d0) {
        return (C0175c0) this.f2673c.getAndSet(abstractC0185d0, C0175c0.f2768c);
    }

    @Override // O2.AbstractC0300o5
    public final void c(C0175c0 c0175c0, C0175c0 c0175c02) {
        this.f2672b.lazySet(c0175c0, c0175c02);
    }

    @Override // O2.AbstractC0300o5
    public final void d(C0175c0 c0175c0, Thread thread) {
        this.f2671a.lazySet(c0175c0, thread);
    }

    @Override // O2.AbstractC0300o5
    public final boolean e(AbstractC0185d0 abstractC0185d0, V v6, V v7) {
        return AbstractC0310p5.a(this.f2674d, abstractC0185d0, v6, v7);
    }

    @Override // O2.AbstractC0300o5
    public final boolean f(AbstractC0185d0 abstractC0185d0, Object obj, Object obj2) {
        return AbstractC0310p5.a(this.f2675e, abstractC0185d0, obj, obj2);
    }

    @Override // O2.AbstractC0300o5
    public final boolean g(AbstractC0185d0 abstractC0185d0, C0175c0 c0175c0, C0175c0 c0175c02) {
        return AbstractC0310p5.a(this.f2673c, abstractC0185d0, c0175c0, c0175c02);
    }
}
