package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class w0 extends z0 {
    @Override // j$.util.stream.a, j$.util.stream.g
    public final IntStream sequential() {
        this.f12530h.f12540r = false;
        return this;
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final IntStream parallel() {
        this.f12530h.f12540r = true;
        return this;
    }

    @Override // j$.util.stream.z0, j$.util.stream.IntStream
    public final void forEach(IntConsumer intConsumer) {
        if (!this.f12530h.f12540r) {
            z0.T0(R0()).forEachRemaining(intConsumer);
        } else {
            super.forEach(intConsumer);
        }
    }

    @Override // j$.util.stream.z0, j$.util.stream.IntStream
    public final void forEachOrdered(IntConsumer intConsumer) {
        if (!this.f12530h.f12540r) {
            z0.T0(R0()).forEachRemaining(intConsumer);
        } else {
            super.forEachOrdered(intConsumer);
        }
    }

    @Override // j$.util.stream.g
    public final g unordered() {
        return !z6.ORDERED.k(this.f12535m) ? this : new r(this, z6.f12917r, 2);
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
