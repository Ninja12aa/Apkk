package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class E extends H {
    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final K sequential() {
        this.f11119h.f11128r = false;
        return this;
    }

    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final K parallel() {
        this.f11119h.f11128r = true;
        return this;
    }

    @Override // j$.util.stream.H, j$.util.stream.K
    public final void forEach(DoubleConsumer doubleConsumer) {
        if (!this.f11119h.f11128r) {
            H.b0(Z()).forEachRemaining(doubleConsumer);
        } else {
            super.forEach(doubleConsumer);
        }
    }

    @Override // j$.util.stream.H, j$.util.stream.K
    public final void forEachOrdered(DoubleConsumer doubleConsumer) {
        if (!this.f11119h.f11128r) {
            H.b0(Z()).forEachRemaining(doubleConsumer);
        } else {
            super.forEachOrdered(doubleConsumer);
        }
    }

    @Override // j$.util.stream.AbstractC1231c
    public final boolean W() {
        throw new UnsupportedOperationException();
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        throw new UnsupportedOperationException();
    }
}
