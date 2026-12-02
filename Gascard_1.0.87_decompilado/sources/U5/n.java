package U5;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4519e = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4520f = AtomicLongFieldUpdater.newUpdater(n.class, "_state$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final U3.f f4521g = new U3.f("REMOVE_FROZEN", 2);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f4522a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4523b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4524c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f4525d;

    public n(int i6, boolean z3) {
        this.f4522a = i6;
        this.f4523b = z3;
        int i7 = i6 - 1;
        this.f4524c = i7;
        this.f4525d = new AtomicReferenceArray(i6);
        if (i7 <= 1073741823) {
            if ((i6 & i7) == 0) {
                return;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4520f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                if ((2305843009213693952L & j) != 0) {
                    return 2;
                }
                return 1;
            }
            int i6 = (int) (1073741823 & j);
            int i7 = (int) ((1152921503533105152L & j) >> 30);
            int i8 = this.f4524c;
            if (((i7 + 2) & i8) != (i6 & i8)) {
                boolean z3 = this.f4523b;
                AtomicReferenceArray atomicReferenceArray = this.f4525d;
                if (!z3 && atomicReferenceArray.get(i7 & i8) != null) {
                    int i9 = this.f4522a;
                    if (i9 < 1024 || ((i7 - i6) & 1073741823) > (i9 >> 1)) {
                        return 1;
                    }
                } else {
                    if (f4520f.compareAndSet(this, j, ((-1152921503533105153L) & j) | (((i7 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i7 & i8, obj);
                        n nVar = this;
                        while ((atomicLongFieldUpdater.get(nVar) & 1152921504606846976L) != 0) {
                            nVar = nVar.c();
                            AtomicReferenceArray atomicReferenceArray2 = nVar.f4525d;
                            int i10 = nVar.f4524c & i7;
                            Object obj2 = atomicReferenceArray2.get(i10);
                            if ((obj2 instanceof m) && ((m) obj2).f4518a == i7) {
                                atomicReferenceArray2.set(i10, obj);
                            } else {
                                nVar = null;
                            }
                            if (nVar == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = f4520f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, 2305843009213693952L | j));
        return true;
    }

    public final n c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        n nVar;
        while (true) {
            atomicLongFieldUpdater = f4520f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                nVar = this;
                break;
            }
            long j6 = 1152921504606846976L | j;
            nVar = this;
            if (atomicLongFieldUpdater.compareAndSet(nVar, j, j6)) {
                j = j6;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4519e;
            n nVar2 = (n) atomicReferenceFieldUpdater.get(this);
            if (nVar2 != null) {
                return nVar2;
            }
            n nVar3 = new n(nVar.f4522a * 2, nVar.f4523b);
            int i6 = (int) (1073741823 & j);
            int i7 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i8 = nVar.f4524c;
                int i9 = i6 & i8;
                if (i9 == (i8 & i7)) {
                    break;
                }
                Object obj = nVar.f4525d.get(i9);
                if (obj == null) {
                    obj = new m(i6);
                }
                nVar3.f4525d.set(nVar3.f4524c & i6, obj);
                i6++;
            }
            atomicLongFieldUpdater.set(nVar3, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, nVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        n nVar = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4520f;
            long j = atomicLongFieldUpdater.get(nVar);
            if ((j & 1152921504606846976L) != 0) {
                return f4521g;
            }
            int i6 = (int) (j & 1073741823);
            int i7 = nVar.f4524c;
            int i8 = i6 & i7;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i7) == i8) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = nVar.f4525d;
            Object obj = atomicReferenceArray.get(i8);
            boolean z3 = nVar.f4523b;
            if (obj == null) {
                if (z3) {
                    break;
                }
            } else {
                if (obj instanceof m) {
                    break;
                }
                long j6 = (i6 + 1) & 1073741823;
                if (f4520f.compareAndSet(nVar, j, (j & (-1073741824)) | j6)) {
                    atomicReferenceArray.set(i8, null);
                    return obj;
                }
                nVar = this;
                if (z3) {
                    while (true) {
                        long j7 = atomicLongFieldUpdater.get(nVar);
                        int i9 = (int) (j7 & 1073741823);
                        if ((j7 & 1152921504606846976L) != 0) {
                            nVar = nVar.c();
                        } else {
                            n nVar2 = nVar;
                            if (f4520f.compareAndSet(nVar2, j7, (j7 & (-1073741824)) | j6)) {
                                nVar2.f4525d.set(i9 & nVar2.f4524c, null);
                                nVar = null;
                            } else {
                                nVar = nVar2;
                            }
                        }
                        if (nVar == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
