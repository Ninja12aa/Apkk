package j$.util.stream;

import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class P3 extends Q3 implements Spliterator {
    public P3(Spliterator spliterator, long j, long j6) {
        super(spliterator, j, j6, 0L, Math.min(spliterator.estimateSize(), j6));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.Q3, j$.util.Spliterator] */
    @Override // j$.util.stream.Q3
    public final Spliterator a(Spliterator spliterator, long j, long j6, long j7, long j8) {
        return new Q3(spliterator, j, j6, j7, j8);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        long j;
        Objects.requireNonNull(consumer);
        long j6 = this.f11030e;
        long j7 = this.f11026a;
        if (j7 >= j6) {
            return false;
        }
        while (true) {
            j = this.f11029d;
            if (j7 <= j) {
                break;
            }
            this.f11028c.tryAdvance(new K0(1));
            this.f11029d++;
        }
        if (j >= this.f11030e) {
            return false;
        }
        this.f11029d = j + 1;
        return this.f11028c.tryAdvance(consumer);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        long j = this.f11030e;
        long j6 = this.f11026a;
        if (j6 >= j) {
            return;
        }
        long j7 = this.f11029d;
        if (j7 >= j) {
            return;
        }
        if (j7 >= j6 && this.f11028c.estimateSize() + j7 <= this.f11027b) {
            this.f11028c.forEachRemaining(consumer);
            this.f11029d = this.f11030e;
            return;
        }
        while (j6 > this.f11029d) {
            this.f11028c.tryAdvance(new K0(2));
            this.f11029d++;
        }
        while (this.f11029d < this.f11030e) {
            this.f11028c.tryAdvance(consumer);
            this.f11029d++;
        }
    }
}
