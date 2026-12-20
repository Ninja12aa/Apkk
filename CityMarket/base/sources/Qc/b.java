package Qc;

import Kc.e;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<E> extends AtomicReferenceArray<E> implements e<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f6341f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f6343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f6345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6346e;

    public b(int i10) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i10 - 1)));
        this.f6342a = length() - 1;
        this.f6343b = new AtomicLong();
        this.f6345d = new AtomicLong();
        this.f6346e = Math.min(i10 / 4, f6341f.intValue());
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
        return this.f6343b.get() == this.f6345d.get();
    }

    @Override // Kc.f
    public final boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicLong atomicLong = this.f6343b;
        long j10 = atomicLong.get();
        int i10 = this.f6342a;
        int i11 = ((int) j10) & i10;
        if (j10 >= this.f6344c) {
            long j11 = ((long) this.f6346e) + j10;
            if (get(i10 & ((int) j11)) == null) {
                this.f6344c = j11;
            } else if (get(i11) != null) {
                return false;
            }
        }
        lazySet(i11, e10);
        atomicLong.lazySet(j10 + 1);
        return true;
    }

    @Override // Kc.f
    public final E poll() {
        AtomicLong atomicLong = this.f6345d;
        long j10 = atomicLong.get();
        int i10 = ((int) j10) & this.f6342a;
        E e10 = get(i10);
        if (e10 == null) {
            return null;
        }
        atomicLong.lazySet(j10 + 1);
        lazySet(i10, null);
        return e10;
    }
}
