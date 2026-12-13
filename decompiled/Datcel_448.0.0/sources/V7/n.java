package V7;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7141e = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f7142f = AtomicLongFieldUpdater.newUpdater(n.class, "_state$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final v f7143g = new v("REMOVE_FROZEN", 0);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f7144a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7145b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7146c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f7147d;

    public n(int i9, boolean z8) {
        this.f7144a = i9;
        this.f7145b = z8;
        int i10 = i9 - 1;
        this.f7146c = i10;
        this.f7147d = new AtomicReferenceArray(i9);
        if (i10 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i9 & i10) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f7142f;
            long j9 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j9) != 0) {
                return (2305843009213693952L & j9) != 0 ? 2 : 1;
            }
            int i9 = (int) (1073741823 & j9);
            int i10 = (int) ((1152921503533105152L & j9) >> 30);
            int i11 = this.f7146c;
            if (((i10 + 2) & i11) == (i9 & i11)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f7147d;
            if (!this.f7145b && atomicReferenceArray.get(i10 & i11) != null) {
                int i12 = this.f7144a;
                if (i12 < 1024 || ((i10 - i9) & 1073741823) > (i12 >> 1)) {
                    return 1;
                }
            } else if (atomicLongFieldUpdater.compareAndSet(this, j9, ((-1152921503533105153L) & j9) | (((i10 + 1) & 1073741823) << 30))) {
                atomicReferenceArray.set(i10 & i11, runnable);
                n nVar = this;
                while ((atomicLongFieldUpdater.get(nVar) & 1152921504606846976L) != 0) {
                    nVar = nVar.c();
                    AtomicReferenceArray atomicReferenceArray2 = nVar.f7147d;
                    int i13 = nVar.f7146c & i10;
                    Object obj = atomicReferenceArray2.get(i13);
                    if ((obj instanceof m) && ((m) obj).f7140a == i10) {
                        atomicReferenceArray2.set(i13, runnable);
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
        long j9;
        do {
            atomicLongFieldUpdater = f7142f;
            j9 = atomicLongFieldUpdater.get(this);
            if ((j9 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j9) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j9, 2305843009213693952L | j9));
        return true;
    }

    public final n c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        n nVar;
        while (true) {
            atomicLongFieldUpdater = f7142f;
            j9 = atomicLongFieldUpdater.get(this);
            if ((j9 & 1152921504606846976L) != 0) {
                nVar = this;
                break;
            }
            long j10 = 1152921504606846976L | j9;
            nVar = this;
            if (atomicLongFieldUpdater.compareAndSet(nVar, j9, j10)) {
                j9 = j10;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7141e;
            n nVar2 = (n) atomicReferenceFieldUpdater.get(this);
            if (nVar2 != null) {
                return nVar2;
            }
            n nVar3 = new n(nVar.f7144a * 2, nVar.f7145b);
            int i9 = (int) (1073741823 & j9);
            int i10 = (int) ((1152921503533105152L & j9) >> 30);
            while (true) {
                int i11 = nVar.f7146c;
                int i12 = i9 & i11;
                if (i12 == (i11 & i10)) {
                    break;
                }
                Object obj = nVar.f7147d.get(i12);
                if (obj == null) {
                    obj = new m(i9);
                }
                nVar3.f7147d.set(nVar3.f7146c & i9, obj);
                i9++;
            }
            atomicLongFieldUpdater.set(nVar3, (-1152921504606846977L) & j9);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, nVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        n nVar = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f7142f;
            long j9 = atomicLongFieldUpdater.get(nVar);
            if ((j9 & 1152921504606846976L) != 0) {
                return f7143g;
            }
            int i9 = (int) (j9 & 1073741823);
            int i10 = nVar.f7146c;
            int i11 = ((int) ((1152921503533105152L & j9) >> 30)) & i10;
            int i12 = i10 & i9;
            if (i11 == i12) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = nVar.f7147d;
            Object obj = atomicReferenceArray.get(i12);
            boolean z8 = nVar.f7145b;
            if (obj == null) {
                if (z8) {
                    break;
                }
            } else {
                if (obj instanceof m) {
                    break;
                }
                long j10 = (i9 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(nVar, j9, (j9 & (-1073741824)) | j10)) {
                    atomicReferenceArray.set(i12, null);
                    return obj;
                }
                nVar = this;
                if (z8) {
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f7142f;
                        long j11 = atomicLongFieldUpdater2.get(nVar);
                        int i13 = (int) (j11 & 1073741823);
                        if ((j11 & 1152921504606846976L) != 0) {
                            nVar = nVar.c();
                        } else {
                            n nVar2 = nVar;
                            nVar = nVar2;
                            if (atomicLongFieldUpdater2.compareAndSet(nVar2, j11, (j11 & (-1073741824)) | j10)) {
                                nVar.f7147d.set(nVar.f7146c & i13, null);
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
