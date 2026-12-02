package j$.util.concurrent;

import j$.util.c1;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class y implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public long f12443a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12444b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12445c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12446d;

    @Override // j$.util.i1
    public final int characteristics() {
        return 17728;
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.c(this, consumer);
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
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.j(this, consumer);
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public y(long j6, long j7, long j8, long j9) {
        this.f12443a = j6;
        this.f12444b = j7;
        this.f12445c = j8;
        this.f12446d = j9;
    }

    @Override // j$.util.i1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final y trySplit() {
        long j6 = this.f12443a;
        long j7 = (this.f12444b + j6) >>> 1;
        if (j7 <= j6) {
            return null;
        }
        this.f12443a = j7;
        return new y(j6, j7, this.f12445c, this.f12446d);
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12444b - this.f12443a;
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j6 = this.f12443a;
        if (j6 >= this.f12444b) {
            return false;
        }
        longConsumer.accept(ThreadLocalRandom.current().c(this.f12445c, this.f12446d));
        this.f12443a = j6 + 1;
        return true;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j6 = this.f12443a;
        long j7 = this.f12444b;
        if (j6 < j7) {
            this.f12443a = j7;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                longConsumer.accept(current.c(this.f12445c, this.f12446d));
                j6++;
            } while (j6 < j7);
        }
    }
}
