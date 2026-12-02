package j$.util.stream;

import java.util.function.IntConsumer;

/* renamed from: j$.util.stream.j0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1267j0 extends AbstractC1282m0 {
    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final IntStream sequential() {
        this.f11119h.f11128r = false;
        return this;
    }

    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final IntStream parallel() {
        this.f11119h.f11128r = true;
        return this;
    }

    @Override // j$.util.stream.AbstractC1282m0, j$.util.stream.IntStream
    public final void forEach(IntConsumer intConsumer) {
        if (!this.f11119h.f11128r) {
            AbstractC1282m0.b0(Z()).forEachRemaining(intConsumer);
        } else {
            super.forEach(intConsumer);
        }
    }

    @Override // j$.util.stream.AbstractC1282m0, j$.util.stream.IntStream
    public final void forEachOrdered(IntConsumer intConsumer) {
        if (!this.f11119h.f11128r) {
            AbstractC1282m0.b0(Z()).forEachRemaining(intConsumer);
        } else {
            super.forEachOrdered(intConsumer);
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
