package j$.util.concurrent;

import j$.util.y;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class v implements y {

    /* renamed from: a, reason: collision with root package name */
    public long f10871a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10872b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10873c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10874d;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    public v(long j, long j6, int i6, int i7) {
        this.f10871a = j;
        this.f10872b = j6;
        this.f10873c = i6;
        this.f10874d = i7;
    }

    @Override // j$.util.y, j$.util.E, j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final v trySplit() {
        long j = this.f10871a;
        long j6 = (this.f10872b + j) >>> 1;
        if (j6 <= j) {
            return null;
        }
        this.f10871a = j6;
        return new v(j, j6, this.f10873c, this.f10874d);
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f10872b - this.f10871a;
    }

    @Override // j$.util.E
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j = this.f10871a;
        if (j >= this.f10872b) {
            return false;
        }
        intConsumer.accept(ThreadLocalRandom.current().b(this.f10873c, this.f10874d));
        this.f10871a = j + 1;
        return true;
    }

    @Override // j$.util.y, j$.util.E
    public final void forEachRemaining(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j = this.f10871a;
        long j6 = this.f10872b;
        if (j < j6) {
            this.f10871a = j6;
            ThreadLocalRandom current = ThreadLocalRandom.current();
            do {
                intConsumer.accept(current.b(this.f10873c, this.f10874d));
                j++;
            } while (j < j6);
        }
    }
}
