package R5;

import P5.o0;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends U5.s {

    /* renamed from: e, reason: collision with root package name */
    public final c f4034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f4035f;

    public k(long j, k kVar, c cVar, int i6) {
        super(j, kVar, i6);
        this.f4034e = cVar;
        this.f4035f = new AtomicReferenceArray(e.f4012b * 2);
    }

    @Override // U5.s
    public final int f() {
        return e.f4012b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0059, code lost:
    
        m(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005c, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005e, code lost:
    
        G5.i.c(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // U5.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i6, v5.j jVar) {
        boolean z3;
        U3.f fVar;
        int i7 = e.f4012b;
        if (i6 >= i7) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i6 -= i7;
        }
        this.f4035f.get(i6 * 2);
        while (true) {
            Object k6 = k(i6);
            boolean z4 = k6 instanceof o0;
            c cVar = this.f4034e;
            if (!z4 && !(k6 instanceof u)) {
                if (k6 == e.j || k6 == e.f4020k) {
                    break;
                }
                if (k6 != e.f4017g && k6 != e.f4016f) {
                    if (k6 != e.f4019i && k6 != e.f4014d && k6 != e.f4021l) {
                        throw new IllegalStateException(("unexpected state: " + k6).toString());
                    }
                    return;
                }
            } else {
                if (z3) {
                    fVar = e.j;
                } else {
                    fVar = e.f4020k;
                }
                if (j(k6, i6, fVar)) {
                    m(i6, null);
                    l(i6, !z3);
                    if (z3) {
                        G5.i.c(cVar);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final boolean j(Object obj, int i6, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i7 = (i6 * 2) + 1;
        do {
            atomicReferenceArray = this.f4035f;
            if (atomicReferenceArray.compareAndSet(i7, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i7) == obj);
        return false;
    }

    public final Object k(int i6) {
        return this.f4035f.get((i6 * 2) + 1);
    }

    public final void l(int i6, boolean z3) {
        if (z3) {
            c cVar = this.f4034e;
            G5.i.c(cVar);
            cVar.C((this.f4530c * e.f4012b) + i6);
        }
        h();
    }

    public final void m(int i6, Object obj) {
        this.f4035f.set(i6 * 2, obj);
    }

    public final void n(int i6, Object obj) {
        this.f4035f.set((i6 * 2) + 1, obj);
    }
}
