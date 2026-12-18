package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class g1 extends h1 {
    @Override // j$.util.stream.a
    public final boolean O0() {
        return false;
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final k1 sequential() {
        this.f12527h.f12537r = false;
        return this;
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final k1 parallel() {
        this.f12527h.f12537r = true;
        return this;
    }

    @Override // j$.util.stream.g
    public final g unordered() {
        return !z6.ORDERED.k(this.f12532m) ? this : new s(this, z6.f12914r, 4);
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final /* bridge */ /* synthetic */ j$.util.i1 spliterator() {
        return spliterator();
    }
}
