package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class F extends H {
    @Override // j$.util.stream.AbstractC1231c
    public final boolean W() {
        return true;
    }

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
}
