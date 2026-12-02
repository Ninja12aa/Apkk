package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class x extends y {
    @Override // j$.util.stream.a
    public final boolean O0() {
        return false;
    }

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

    @Override // j$.util.stream.g
    public final g unordered() {
        return !z6.ORDERED.k(this.f12535m) ? this : new q(this, z6.f12917r, 1);
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final /* bridge */ /* synthetic */ j$.util.i1 spliterator() {
        return spliterator();
    }
}
