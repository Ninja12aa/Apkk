package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class z4 extends c5 {
    @Override // j$.util.stream.c5, j$.util.stream.x6
    public final void forEach(Consumer consumer) {
        if (!this.f12530h.f12540r) {
            R0().forEachRemaining(consumer);
        } else {
            super.forEach(consumer);
        }
    }

    @Override // j$.util.stream.c5, j$.util.stream.x6
    public final void forEachOrdered(Consumer consumer) {
        if (!this.f12530h.f12540r) {
            R0().forEachRemaining(consumer);
        } else {
            super.forEachOrdered(consumer);
        }
    }

    @Override // j$.util.stream.g
    public final g unordered() {
        return !z6.ORDERED.k(this.f12535m) ? this : new a(this, z6.f12917r);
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
