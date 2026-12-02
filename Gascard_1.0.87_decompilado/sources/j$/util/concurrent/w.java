package j$.util.concurrent;

import j$.util.B;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class w implements B {

    /* renamed from: a, reason: collision with root package name */
    public long f10875a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10876b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10877c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10878d;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    public w(long j, long j6, long j7, long j8) {
        this.f10875a = j;
        this.f10876b = j6;
        this.f10877c = j7;
        this.f10878d = j8;
    }

    @Override // j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final w trySplit() {
        long j = this.f10875a;
        long j6 = (this.f10876b + j) >>> 1;
        if (j6 <= j) {
            return null;
        }
        this.f10875a = j6;
        return new w(j, j6, this.f10877c, this.f10878d);
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f10876b - this.f10875a;
    }

    @Override // j$.util.E
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j = this.f10875a;
        if (j >= this.f10876b) {
            return false;
        }
        longConsumer.accept(ThreadLocalRandom.current().c(this.f10877c, this.f10878d));
        this.f10875a = j + 1;
        return true;
    }

    @Override // j$.util.B, j$.util.E
    public final void forEachRemaining(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j = this.f10875a;
        long j6 = this.f10876b;
        if (j < j6) {
            this.f10875a = j6;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                longConsumer.accept(current.c(this.f10877c, this.f10878d));
                j++;
            } while (j < j6);
        }
    }
}
