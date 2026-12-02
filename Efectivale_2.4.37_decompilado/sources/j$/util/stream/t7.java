package j$.util.stream;

import j$.util.Objects;
import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class t7 extends u7 implements j$.util.i1 {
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

    public t7(j$.util.i1 i1Var, long j6, long j7) {
        super(i1Var, j6, j7, 0L, Math.min(i1Var.estimateSize(), j7));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.i1, j$.util.stream.u7] */
    @Override // j$.util.stream.u7
    public final j$.util.i1 a(j$.util.i1 i1Var, long j6, long j7, long j8, long j9) {
        return new u7(i1Var, j6, j7, j8, j9);
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        long j6;
        Objects.requireNonNull(consumer);
        long j7 = this.f12853e;
        long j8 = this.f12849a;
        if (j8 >= j7) {
            return false;
        }
        while (true) {
            j6 = this.f12852d;
            if (j8 <= j6) {
                break;
            }
            this.f12851c.tryAdvance(new f2(12));
            this.f12852d++;
        }
        if (j6 >= this.f12853e) {
            return false;
        }
        this.f12852d = j6 + 1;
        return this.f12851c.tryAdvance(consumer);
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        long j6 = this.f12853e;
        long j7 = this.f12849a;
        if (j7 >= j6) {
            return;
        }
        long j8 = this.f12852d;
        if (j8 >= j6) {
            return;
        }
        if (j8 >= j7 && this.f12851c.estimateSize() + j8 <= this.f12850b) {
            this.f12851c.forEachRemaining(consumer);
            this.f12852d = this.f12853e;
            return;
        }
        while (j7 > this.f12852d) {
            this.f12851c.tryAdvance(new f2(13));
            this.f12852d++;
        }
        while (this.f12852d < this.f12853e) {
            this.f12851c.tryAdvance(consumer);
            this.f12852d++;
        }
    }
}
