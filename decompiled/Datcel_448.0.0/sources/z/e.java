package z;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class e extends u2.i {

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f17885b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f17886c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f17887d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f17888e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f17889f;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f17885b = atomicReferenceFieldUpdater;
        this.f17886c = atomicReferenceFieldUpdater2;
        this.f17887d = atomicReferenceFieldUpdater3;
        this.f17888e = atomicReferenceFieldUpdater4;
        this.f17889f = atomicReferenceFieldUpdater5;
    }

    @Override // u2.i
    public final void A(g gVar, g gVar2) {
        this.f17886c.lazySet(gVar, gVar2);
    }

    @Override // u2.i
    public final void B(g gVar, Thread thread) {
        this.f17885b.lazySet(gVar, thread);
    }

    @Override // u2.i
    public final boolean f(h hVar, d dVar, d dVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f17888e;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == dVar);
        return false;
    }

    @Override // u2.i
    public final boolean g(h hVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f17889f;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == obj);
        return false;
    }

    @Override // u2.i
    public final boolean h(h hVar, g gVar, g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f17887d;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
        return false;
    }
}
