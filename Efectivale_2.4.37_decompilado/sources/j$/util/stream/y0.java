package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class y0 extends z0 {
    @Override // j$.util.stream.a
    public final boolean O0() {
        return false;
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final IntStream sequential() {
        this.f12530h.f12540r = false;
        return this;
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final IntStream parallel() {
        this.f12530h.f12540r = true;
        return this;
    }

    @Override // j$.util.stream.g
    public final g unordered() {
        return !z6.ORDERED.k(this.f12535m) ? this : new r(this, z6.f12917r, 2);
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final /* bridge */ /* synthetic */ j$.util.i1 spliterator() {
        return spliterator();
    }
}
