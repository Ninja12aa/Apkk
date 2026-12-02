package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class b5 extends c5 {
    @Override // j$.util.stream.a
    public final boolean O0() {
        return false;
    }

    @Override // j$.util.stream.g
    public final g unordered() {
        return !z6.ORDERED.k(this.f12535m) ? this : new a(this, z6.f12917r);
    }
}
