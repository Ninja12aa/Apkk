package j$.util.concurrent;

import j$.util.InterfaceC1352v;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class u implements InterfaceC1352v {

    /* renamed from: a, reason: collision with root package name */
    public long f10867a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10868b;

    /* renamed from: c, reason: collision with root package name */
    public final double f10869c;

    /* renamed from: d, reason: collision with root package name */
    public final double f10870d;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    public u(long j, long j6, double d6, double d7) {
        this.f10867a = j;
        this.f10868b = j6;
        this.f10869c = d6;
        this.f10870d = d7;
    }

    @Override // j$.util.InterfaceC1352v, j$.util.E, j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final u trySplit() {
        long j = this.f10867a;
        long j6 = (this.f10868b + j) >>> 1;
        if (j6 <= j) {
            return null;
        }
        this.f10867a = j6;
        return new u(j, j6, this.f10869c, this.f10870d);
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f10868b - this.f10867a;
    }

    @Override // j$.util.E
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j = this.f10867a;
        if (j >= this.f10868b) {
            return false;
        }
        doubleConsumer.accept(ThreadLocalRandom.current().a(this.f10869c, this.f10870d));
        this.f10867a = j + 1;
        return true;
    }

    @Override // j$.util.InterfaceC1352v, j$.util.E
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j = this.f10867a;
        long j6 = this.f10868b;
        if (j < j6) {
            this.f10867a = j6;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                doubleConsumer.accept(current.a(this.f10869c, this.f10870d));
                j++;
            } while (j < j6);
        }
    }
}
