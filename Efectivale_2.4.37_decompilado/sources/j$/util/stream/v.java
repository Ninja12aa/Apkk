package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class v extends y {
    @Override // j$.util.stream.a, j$.util.stream.g
    public final b0 sequential() {
        this.f12530h.f12540r = false;
        return this;
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final b0 parallel() {
        this.f12530h.f12540r = true;
        return this;
    }

    @Override // j$.util.stream.y, j$.util.stream.b0
    public final void forEach(DoubleConsumer doubleConsumer) {
        if (!this.f12530h.f12540r) {
            y.T0(R0()).forEachRemaining(doubleConsumer);
        } else {
            super.forEach(doubleConsumer);
        }
    }

    @Override // j$.util.stream.y, j$.util.stream.b0
    public final void forEachOrdered(DoubleConsumer doubleConsumer) {
        if (!this.f12530h.f12540r) {
            y.T0(R0()).forEachRemaining(doubleConsumer);
        } else {
            super.forEachOrdered(doubleConsumer);
        }
    }

    @Override // j$.util.stream.g
    public final g unordered() {
        return !z6.ORDERED.k(this.f12535m) ? this : new q(this, z6.f12917r, 1);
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
