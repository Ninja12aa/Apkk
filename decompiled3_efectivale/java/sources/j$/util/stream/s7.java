package j$.util.stream;

import j$.util.Objects;
import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public abstract class s7 extends u7 implements j$.util.f1 {
    public abstract Object b();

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

    public s7(j$.util.f1 f1Var, long j6, long j7) {
        super(f1Var, j6, j7, 0L, Math.min(f1Var.estimateSize(), j7));
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(Object obj) {
        long j6;
        Objects.requireNonNull(obj);
        long j7 = this.f12850e;
        long j8 = this.f12846a;
        if (j8 >= j7) {
            return false;
        }
        while (true) {
            j6 = this.f12849d;
            if (j8 <= j6) {
                break;
            }
            ((j$.util.f1) this.f12848c).tryAdvance(b());
            this.f12849d++;
        }
        if (j6 >= this.f12850e) {
            return false;
        }
        this.f12849d = j6 + 1;
        return ((j$.util.f1) this.f12848c).tryAdvance(obj);
    }

    @Override // j$.util.f1
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        long j6 = this.f12850e;
        long j7 = this.f12846a;
        if (j7 >= j6) {
            return;
        }
        long j8 = this.f12849d;
        if (j8 >= j6) {
            return;
        }
        if (j8 >= j7 && ((j$.util.f1) this.f12848c).estimateSize() + j8 <= this.f12847b) {
            ((j$.util.f1) this.f12848c).forEachRemaining(obj);
            this.f12849d = this.f12850e;
            return;
        }
        while (j7 > this.f12849d) {
            ((j$.util.f1) this.f12848c).tryAdvance(b());
            this.f12849d++;
        }
        while (this.f12849d < this.f12850e) {
            ((j$.util.f1) this.f12848c).tryAdvance(obj);
            this.f12849d++;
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
