package U5;

import P5.AbstractC0603x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4514a = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_next$volatile");

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4515b = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_prev$volatile");

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4516c = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean e(k kVar, int i6) {
        while (true) {
            k f2 = f();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4515b;
            if (f2 == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    f2 = (k) obj;
                    if (!f2.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(f2);
                }
            }
            if (f2 instanceof i) {
                if ((((i) f2).f4513d & i6) == 0 && f2.e(kVar, i6)) {
                    return true;
                }
                return false;
            }
            atomicReferenceFieldUpdater.set(kVar, f2);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4514a;
            atomicReferenceFieldUpdater2.set(kVar, this);
            while (!atomicReferenceFieldUpdater2.compareAndSet(f2, this, kVar)) {
                if (atomicReferenceFieldUpdater2.get(f2) != this) {
                    break;
                }
            }
            kVar.g(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        r6 = ((U5.p) r6).f4527a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r5.get(r4) == r3) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k f() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4515b;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            k kVar2 = kVar;
            while (true) {
                k kVar3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4514a;
                    Object obj = atomicReferenceFieldUpdater2.get(kVar2);
                    if (obj == this) {
                        if (kVar == kVar2) {
                            return kVar2;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, kVar, kVar2)) {
                            if (atomicReferenceFieldUpdater.get(this) != kVar) {
                                break;
                            }
                        }
                        return kVar2;
                    }
                    if (i()) {
                        return null;
                    }
                    if (obj instanceof p) {
                        if (kVar3 != null) {
                            break;
                        }
                        kVar2 = (k) atomicReferenceFieldUpdater.get(kVar2);
                    } else {
                        G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj);
                        kVar3 = kVar2;
                        kVar2 = (k) obj;
                    }
                }
                kVar2 = kVar3;
            }
        }
    }

    public final void g(k kVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4515b;
            k kVar2 = (k) atomicReferenceFieldUpdater.get(kVar);
            if (f4514a.get(this) != kVar) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(kVar, kVar2, this)) {
                if (atomicReferenceFieldUpdater.get(kVar) != kVar2) {
                    break;
                }
            }
            if (i()) {
                kVar.f();
                return;
            }
            return;
        }
    }

    public final k h() {
        p pVar;
        k kVar;
        Object obj = f4514a.get(this);
        if (obj instanceof p) {
            pVar = (p) obj;
        } else {
            pVar = null;
        }
        if (pVar != null && (kVar = pVar.f4527a) != null) {
            return kVar;
        }
        G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj);
        return (k) obj;
    }

    public boolean i() {
        return f4514a.get(this) instanceof p;
    }

    public String toString() {
        return new G5.n(this, AbstractC0603x.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + AbstractC0603x.d(this);
    }
}
