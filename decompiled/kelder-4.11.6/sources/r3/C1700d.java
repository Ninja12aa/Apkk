package r3;

import Y2.AbstractC0474m0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: r3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1700d extends AbstractC0474m0 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11657a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11658b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11659c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11660d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11661e;

    public C1700d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f11657a = atomicReferenceFieldUpdater;
        this.f11658b = atomicReferenceFieldUpdater2;
        this.f11659c = atomicReferenceFieldUpdater3;
        this.f11660d = atomicReferenceFieldUpdater4;
        this.f11661e = atomicReferenceFieldUpdater5;
    }

    @Override // Y2.AbstractC0474m0
    public final boolean a(r rVar, C1703g c1703g, C1703g c1703g2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f11660d;
            if (atomicReferenceFieldUpdater.compareAndSet(rVar, c1703g, c1703g2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(rVar) == c1703g);
        return false;
    }

    @Override // Y2.AbstractC0474m0
    public final boolean b(r rVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f11661e;
            if (atomicReferenceFieldUpdater.compareAndSet(rVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(rVar) == obj);
        return false;
    }

    @Override // Y2.AbstractC0474m0
    public final boolean c(r rVar, C1713q c1713q, C1713q c1713q2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f11659c;
            if (atomicReferenceFieldUpdater.compareAndSet(rVar, c1713q, c1713q2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(rVar) == c1713q);
        return false;
    }

    @Override // Y2.AbstractC0474m0
    public final C1703g d(r rVar) {
        return (C1703g) this.f11660d.getAndSet(rVar, C1703g.f11668d);
    }

    @Override // Y2.AbstractC0474m0
    public final C1713q e(r rVar) {
        return (C1713q) this.f11659c.getAndSet(rVar, C1713q.f11680c);
    }

    @Override // Y2.AbstractC0474m0
    public final void f(C1713q c1713q, C1713q c1713q2) {
        this.f11658b.lazySet(c1713q, c1713q2);
    }

    @Override // Y2.AbstractC0474m0
    public final void g(C1713q c1713q, Thread thread) {
        this.f11657a.lazySet(c1713q, thread);
    }
}
