package j$.util.concurrent;

import j$.util.i1;
import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class f extends p implements i1 {

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f12397i;

    /* renamed from: j, reason: collision with root package name */
    public long f12398j;

    @Override // j$.util.i1
    public final int characteristics() {
        return 4353;
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.util.c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public f(l[] lVarArr, int i6, int i7, int i8, long j6, ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i6, i7, i8);
        this.f12397i = concurrentHashMap;
        this.f12398j = j6;
    }

    @Override // j$.util.i1
    public final i1 trySplit() {
        int i6 = this.f12419f;
        int i7 = this.f12420g;
        int i8 = (i6 + i7) >>> 1;
        if (i8 <= i6) {
            return null;
        }
        l[] lVarArr = this.f12414a;
        this.f12420g = i8;
        long j6 = this.f12398j >>> 1;
        this.f12398j = j6;
        return new f(lVarArr, this.f12421h, i8, i7, j6, this.f12397i);
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        while (true) {
            l a7 = a();
            if (a7 == null) {
                return;
            } else {
                consumer.n(new k(a7.f12407b, a7.f12408c, this.f12397i));
            }
        }
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        l a7 = a();
        if (a7 == null) {
            return false;
        }
        consumer.n(new k(a7.f12407b, a7.f12408c, this.f12397i));
        return true;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12398j;
    }
}
