package j$.util.stream;

import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.v0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1326v0 extends AbstractC1341y0 {
    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final B0 sequential() {
        this.f11119h.f11128r = false;
        return this;
    }

    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final B0 parallel() {
        this.f11119h.f11128r = true;
        return this;
    }

    @Override // j$.util.stream.AbstractC1341y0, j$.util.stream.B0
    public final void forEach(LongConsumer longConsumer) {
        if (!this.f11119h.f11128r) {
            AbstractC1341y0.b0(Z()).forEachRemaining(longConsumer);
        } else {
            super.forEach(longConsumer);
        }
    }

    @Override // j$.util.stream.AbstractC1341y0, j$.util.stream.B0
    public final void forEachOrdered(LongConsumer longConsumer) {
        if (!this.f11119h.f11128r) {
            AbstractC1341y0.b0(Z()).forEachRemaining(longConsumer);
        } else {
            super.forEachOrdered(longConsumer);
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
