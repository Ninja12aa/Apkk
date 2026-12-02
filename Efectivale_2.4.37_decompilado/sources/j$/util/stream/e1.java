package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class e1 extends h1 {
    @Override // j$.util.stream.a, j$.util.stream.g
    public final k1 sequential() {
        this.f12530h.f12540r = false;
        return this;
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final k1 parallel() {
        this.f12530h.f12540r = true;
        return this;
    }

    @Override // j$.util.stream.h1, j$.util.stream.k1
    public final void forEach(LongConsumer longConsumer) {
        if (!this.f12530h.f12540r) {
            h1.T0(R0()).forEachRemaining(longConsumer);
        } else {
            super.forEach(longConsumer);
        }
    }

    @Override // j$.util.stream.h1, j$.util.stream.k1
    public final void forEachOrdered(LongConsumer longConsumer) {
        if (!this.f12530h.f12540r) {
            h1.T0(R0()).forEachRemaining(longConsumer);
        } else {
            super.forEachOrdered(longConsumer);
        }
    }

    @Override // j$.util.stream.g
    public final g unordered() {
        return !z6.ORDERED.k(this.f12535m) ? this : new s(this, z6.f12917r, 4);
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final /* bridge */ /* synthetic */ j$.util.i1 spliterator() {
        return spliterator();
    }

    @Override // j$.util.stream.a
    public final boolean O0() {
        throw new UnsupportedOperationException();
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        throw new UnsupportedOperationException();
    }
}
