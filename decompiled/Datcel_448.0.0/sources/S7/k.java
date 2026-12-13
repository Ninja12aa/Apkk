package S7;

import Q7.I0;
import V7.v;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public final class k extends V7.t {

    /* renamed from: e, reason: collision with root package name */
    public final c f6342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f6343f;

    public k(long j9, k kVar, c cVar, int i9) {
        super(j9, kVar, i9);
        this.f6342e = cVar;
        this.f6343f = new AtomicReferenceArray(e.f6321b * 2);
    }

    @Override // V7.t
    public final int g() {
        return e.f6321b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0059, code lost:
    
        n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005c, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005e, code lost:
    
        kotlin.jvm.internal.k.c(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // V7.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i9, z7.k kVar) {
        int i10 = e.f6321b;
        boolean z8 = i9 >= i10;
        if (z8) {
            i9 -= i10;
        }
        this.f6343f.get(i9 * 2);
        while (true) {
            Object l = l(i9);
            boolean z9 = l instanceof I0;
            c cVar = this.f6342e;
            if (z9 || (l instanceof u)) {
                if (k(i9, l, z8 ? e.f6329j : e.f6330k)) {
                    n(i9, null);
                    m(i9, !z8);
                    if (z8) {
                        kotlin.jvm.internal.k.c(cVar);
                        return;
                    }
                    return;
                }
            } else {
                if (l == e.f6329j || l == e.f6330k) {
                    break;
                }
                if (l != e.f6326g && l != e.f6325f) {
                    if (l == e.f6328i || l == e.f6323d || l == e.l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + l).toString());
                }
            }
        }
    }

    public final boolean k(int i9, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f6343f;
        int i10 = (i9 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i10, obj, obj2)) {
            if (atomicReferenceArray.get(i10) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object l(int i9) {
        return this.f6343f.get((i9 * 2) + 1);
    }

    public final void m(int i9, boolean z8) {
        if (z8) {
            c cVar = this.f6342e;
            kotlin.jvm.internal.k.c(cVar);
            cVar.B((this.f7152c * e.f6321b) + i9);
        }
        i();
    }

    public final void n(int i9, Object obj) {
        this.f6343f.set(i9 * 2, obj);
    }

    public final void o(int i9, v vVar) {
        this.f6343f.set((i9 * 2) + 1, vVar);
    }
}
