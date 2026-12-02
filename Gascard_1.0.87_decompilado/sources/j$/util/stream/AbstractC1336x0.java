package j$.util.stream;

/* renamed from: j$.util.stream.x0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1336x0 extends AbstractC1341y0 {
    @Override // j$.util.stream.AbstractC1231c
    public final boolean W() {
        return false;
    }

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
}
