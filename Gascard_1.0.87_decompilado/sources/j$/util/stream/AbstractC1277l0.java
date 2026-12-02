package j$.util.stream;

/* renamed from: j$.util.stream.l0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1277l0 extends AbstractC1282m0 {
    @Override // j$.util.stream.AbstractC1231c
    public final boolean W() {
        return false;
    }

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
}
