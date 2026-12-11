package h5;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9940e = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f9941f = AtomicLongFieldUpdater.newUpdater(n.class, "_state$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final H0.o f9942g = new H0.o("REMOVE_FROZEN", 1);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f9943a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9944b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9945c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f9946d;

    public n(int i5, boolean z2) {
        this.f9943a = i5;
        this.f9944b = z2;
        int i6 = i5 - 1;
        this.f9945c = i6;
        this.f9946d = new AtomicReferenceArray(i5);
        if (i6 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i5 & i6) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f9941f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i5 = (int) (1073741823 & j);
            int i6 = (int) ((1152921503533105152L & j) >> 30);
            int i7 = this.f9945c;
            if (((i6 + 2) & i7) == (i5 & i7)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f9946d;
            if (!this.f9944b && atomicReferenceArray.get(i6 & i7) != null) {
                int i8 = this.f9943a;
                if (i8 < 1024 || ((i6 - i5) & 1073741823) > (i8 >> 1)) {
                    return 1;
                }
            } else if (atomicLongFieldUpdater.compareAndSet(this, j, ((-1152921503533105153L) & j) | (((i6 + 1) & 1073741823) << 30))) {
                atomicReferenceArray.set(i6 & i7, runnable);
                n nVar = this;
                while ((atomicLongFieldUpdater.get(nVar) & 1152921504606846976L) != 0) {
                    nVar = nVar.c();
                    AtomicReferenceArray atomicReferenceArray2 = nVar.f9946d;
                    int i9 = nVar.f9945c & i6;
                    Object obj = atomicReferenceArray2.get(i9);
                    if ((obj instanceof m) && ((m) obj).f9939a == i6) {
                        atomicReferenceArray2.set(i9, runnable);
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
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = f9941f;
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
            atomicLongFieldUpdater = f9941f;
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
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9940e;
            n nVar2 = (n) atomicReferenceFieldUpdater.get(this);
            if (nVar2 != null) {
                return nVar2;
            }
            n nVar3 = new n(nVar.f9943a * 2, nVar.f9944b);
            int i5 = (int) (1073741823 & j);
            int i6 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i7 = nVar.f9945c;
                int i8 = i5 & i7;
                if (i8 == (i7 & i6)) {
                    break;
                }
                Object obj = nVar.f9946d.get(i8);
                if (obj == null) {
                    obj = new m(i5);
                }
                nVar3.f9946d.set(nVar3.f9945c & i5, obj);
                i5++;
            }
            atomicLongFieldUpdater.set(nVar3, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, nVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        n nVar = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f9941f;
            long j = atomicLongFieldUpdater.get(nVar);
            if ((j & 1152921504606846976L) != 0) {
                return f9942g;
            }
            int i5 = (int) (j & 1073741823);
            int i6 = nVar.f9945c;
            int i7 = ((int) ((1152921503533105152L & j) >> 30)) & i6;
            int i8 = i6 & i5;
            if (i7 == i8) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = nVar.f9946d;
            Object obj = atomicReferenceArray.get(i8);
            boolean z2 = nVar.f9944b;
            if (obj == null) {
                if (z2) {
                    break;
                }
            } else {
                if (obj instanceof m) {
                    break;
                }
                long j6 = (i5 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(nVar, j, (j & (-1073741824)) | j6)) {
                    atomicReferenceArray.set(i8, null);
                    return obj;
                }
                nVar = this;
                if (z2) {
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f9941f;
                        long j7 = atomicLongFieldUpdater2.get(nVar);
                        int i9 = (int) (j7 & 1073741823);
                        if ((j7 & 1152921504606846976L) != 0) {
                            nVar = nVar.c();
                        } else {
                            n nVar2 = nVar;
                            nVar = nVar2;
                            if (atomicLongFieldUpdater2.compareAndSet(nVar2, j7, (j7 & (-1073741824)) | j6)) {
                                nVar.f9946d.set(nVar.f9945c & i9, null);
                                nVar = null;
                            } else {
                                continue;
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
