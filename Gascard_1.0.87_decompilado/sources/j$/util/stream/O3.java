package j$.util.stream;

import java.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public abstract class O3 extends Q3 implements j$.util.E {
    public abstract Object b();

    public O3(j$.util.E e5, long j, long j6) {
        super(e5, j, j6, 0L, Math.min(e5.estimateSize(), j6));
    }

    @Override // j$.util.E
    public final boolean tryAdvance(Object obj) {
        long j;
        Objects.requireNonNull(obj);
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
            ((j$.util.E) this.f11028c).tryAdvance(b());
            this.f11029d++;
        }
        if (j >= this.f11030e) {
            return false;
        }
        this.f11029d = j + 1;
        return ((j$.util.E) this.f11028c).tryAdvance(obj);
    }

    @Override // j$.util.E
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        long j = this.f11030e;
        long j6 = this.f11026a;
        if (j6 >= j) {
            return;
        }
        long j7 = this.f11029d;
        if (j7 >= j) {
            return;
        }
        if (j7 >= j6 && ((j$.util.E) this.f11028c).estimateSize() + j7 <= this.f11027b) {
            ((j$.util.E) this.f11028c).forEachRemaining(obj);
            this.f11029d = this.f11030e;
            return;
        }
        while (j6 > this.f11029d) {
            ((j$.util.E) this.f11028c).tryAdvance(b());
            this.f11029d++;
        }
        while (this.f11029d < this.f11030e) {
            ((j$.util.E) this.f11028c).tryAdvance(obj);
            this.f11029d++;
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
