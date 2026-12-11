package h5;

import c5.AbstractC0767v;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class k {

    /* renamed from: S, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9935S = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_next$volatile");

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9936T = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_prev$volatile");

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9937U = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean d(k kVar, int i5) {
        while (true) {
            k e6 = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9936T;
            if (e6 == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    e6 = (k) obj;
                    if (!e6.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(e6);
                }
            }
            if (e6 instanceof i) {
                return (((i) e6).f9934V & i5) == 0 && e6.d(kVar, i5);
            }
            atomicReferenceFieldUpdater.set(kVar, e6);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f9935S;
            atomicReferenceFieldUpdater2.set(kVar, this);
            while (!atomicReferenceFieldUpdater2.compareAndSet(e6, this, kVar)) {
                if (atomicReferenceFieldUpdater2.get(e6) != this) {
                    break;
                }
            }
            kVar.f(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        r6 = ((h5.p) r6).f9948a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r5.get(r4) == r3) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final h5.k e() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = h5.k.f9936T
            java.lang.Object r1 = r0.get(r9)
            h5.k r1 = (h5.k) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = h5.k.f9935S
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            return r3
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.h()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            boolean r7 = r6 instanceof h5.p
            if (r7 == 0) goto L4b
            if (r4 == 0) goto L44
            h5.p r6 = (h5.p) r6
            h5.k r6 = r6.f9948a
        L35:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L3d
            r3 = r4
            goto La
        L3d:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L35
            goto L0
        L44:
            java.lang.Object r3 = r0.get(r3)
            h5.k r3 = (h5.k) r3
            goto Lb
        L4b:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.l.d(r6, r4)
            r4 = r6
            h5.k r4 = (h5.k) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: h5.k.e():h5.k");
    }

    public final void f(k kVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9936T;
            k kVar2 = (k) atomicReferenceFieldUpdater.get(kVar);
            if (f9935S.get(this) != kVar) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(kVar, kVar2, this)) {
                if (atomicReferenceFieldUpdater.get(kVar) != kVar2) {
                    break;
                }
            }
            if (h()) {
                kVar.e();
                return;
            }
            return;
        }
    }

    public final k g() {
        k kVar;
        Object obj = f9935S.get(this);
        p pVar = obj instanceof p ? (p) obj : null;
        if (pVar != null && (kVar = pVar.f9948a) != null) {
            return kVar;
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (k) obj;
    }

    public boolean h() {
        return f9935S.get(this) instanceof p;
    }

    public String toString() {
        return new j(this, AbstractC0767v.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + AbstractC0767v.g(this);
    }
}
