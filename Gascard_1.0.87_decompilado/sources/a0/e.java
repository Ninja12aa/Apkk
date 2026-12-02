package a0;

import O2.Z5;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends Z5 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5369a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5370b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5371c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5372d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5373e;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f5369a = atomicReferenceFieldUpdater;
        this.f5370b = atomicReferenceFieldUpdater2;
        this.f5371c = atomicReferenceFieldUpdater3;
        this.f5372d = atomicReferenceFieldUpdater4;
        this.f5373e = atomicReferenceFieldUpdater5;
    }

    @Override // O2.Z5
    public final boolean a(h hVar, d dVar, d dVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5372d;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == dVar);
        return false;
    }

    @Override // O2.Z5
    public final boolean b(h hVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5373e;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == obj);
        return false;
    }

    @Override // O2.Z5
    public final boolean c(h hVar, g gVar, g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5371c;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
        return false;
    }

    @Override // O2.Z5
    public final void d(g gVar, g gVar2) {
        this.f5370b.lazySet(gVar, gVar2);
    }

    @Override // O2.Z5
    public final void e(g gVar, Thread thread) {
        this.f5369a.lazySet(gVar, thread);
    }
}
