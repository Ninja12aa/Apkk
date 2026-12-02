package j$.util.stream;

/* loaded from: classes2.dex */
public final class u4 extends v4 {
    @Override // j$.util.stream.q4, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f12861b);
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        this.f12861b += ((v4) p4Var).f12861b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f12861b++;
    }
}
