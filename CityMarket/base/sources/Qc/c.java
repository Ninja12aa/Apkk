package Qc;

import Kc.e;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T> implements e<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f6347i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f6348j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f6349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicReferenceArray<Object> f6353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AtomicReferenceArray<Object> f6355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicLong f6356h;

    public c(int i10) {
        AtomicLong atomicLong = new AtomicLong();
        this.f6349a = atomicLong;
        this.f6356h = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i10) - 1));
        int i11 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iNumberOfLeadingZeros + 1);
        this.f6353e = atomicReferenceArray;
        this.f6352d = i11;
        this.f6350b = Math.min(iNumberOfLeadingZeros / 4, f6347i);
        this.f6355g = atomicReferenceArray;
        this.f6354f = i11;
        this.f6351c = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    public final boolean a(T t10, T t11) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f6353e;
        AtomicLong atomicLong = this.f6349a;
        long j10 = atomicLong.get();
        long j11 = 2 + j10;
        int i10 = this.f6352d;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            int i11 = ((int) j10) & i10;
            atomicReferenceArray.lazySet(i11 + 1, t11);
            atomicReferenceArray.lazySet(i11, t10);
            atomicLong.lazySet(j11);
        } else {
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.f6353e = atomicReferenceArray2;
            int i12 = ((int) j10) & i10;
            atomicReferenceArray2.lazySet(i12 + 1, t11);
            atomicReferenceArray2.lazySet(i12, t10);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i12, f6348j);
            atomicLong.lazySet(j11);
        }
        return true;
    }

    public final T b() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f6355g;
        int i10 = (int) this.f6356h.get();
        int i11 = this.f6354f;
        int i12 = i10 & i11;
        T t10 = (T) atomicReferenceArray.get(i12);
        if (t10 != f6348j) {
            return t10;
        }
        int i13 = i11 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i13);
        atomicReferenceArray.lazySet(i13, null);
        this.f6355g = atomicReferenceArray2;
        return (T) atomicReferenceArray2.get(i12);
    }

    @Override // Kc.f
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // Kc.f
    public final boolean isEmpty() {
        return this.f6349a.get() == this.f6356h.get();
    }

    @Override // Kc.f
    public final boolean offer(T t10) {
        if (t10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f6353e;
        AtomicLong atomicLong = this.f6349a;
        long j10 = atomicLong.get();
        int i10 = this.f6352d;
        int i11 = ((int) j10) & i10;
        if (j10 < this.f6351c) {
            atomicReferenceArray.lazySet(i11, t10);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j11 = ((long) this.f6350b) + j10;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            this.f6351c = j11 - 1;
            atomicReferenceArray.lazySet(i11, t10);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j12 = j10 + 1;
        if (atomicReferenceArray.get(((int) j12) & i10) == null) {
            atomicReferenceArray.lazySet(i11, t10);
            atomicLong.lazySet(j12);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f6353e = atomicReferenceArray2;
        this.f6351c = (j10 + ((long) i10)) - 1;
        atomicReferenceArray2.lazySet(i11, t10);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i11, f6348j);
        atomicLong.lazySet(j12);
        return true;
    }

    @Override // Kc.f
    public final T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f6355g;
        AtomicLong atomicLong = this.f6356h;
        long j10 = atomicLong.get();
        int i10 = this.f6354f;
        int i11 = ((int) j10) & i10;
        T t10 = (T) atomicReferenceArray.get(i11);
        boolean z10 = t10 == f6348j;
        if (t10 != null && !z10) {
            atomicReferenceArray.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
            return t10;
        }
        if (!z10) {
            return null;
        }
        int i12 = i10 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i12);
        atomicReferenceArray.lazySet(i12, null);
        this.f6355g = atomicReferenceArray2;
        T t11 = (T) atomicReferenceArray2.get(i11);
        if (t11 != null) {
            atomicReferenceArray2.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
        }
        return t11;
    }
}
