package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class E1 extends C1280l3 implements U0, N0 {
    @Override // j$.util.stream.N0, j$.util.stream.O0
    public final U0 build() {
        return this;
    }

    @Override // j$.util.stream.O0
    public final W0 build() {
        return this;
    }

    @Override // j$.util.stream.D2
    public final void end() {
    }

    @Override // j$.util.stream.AbstractC1290n3, j$.util.stream.V0
    public final void i(Object obj, int i6) {
        super.i((long[]) obj, i6);
    }

    @Override // j$.util.stream.AbstractC1290n3, j$.util.stream.V0
    public final void j(Object obj) {
        super.j((LongConsumer) obj);
    }

    @Override // j$.util.stream.C1280l3, j$.util.stream.AbstractC1290n3, java.lang.Iterable, j$.util.stream.V0, j$.util.stream.W0
    public final j$.util.E spliterator() {
        return super.spliterator();
    }

    @Override // j$.util.stream.C1280l3, j$.util.stream.AbstractC1290n3, java.lang.Iterable, j$.util.stream.V0, j$.util.stream.W0
    public final Spliterator spliterator() {
        return super.spliterator();
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        clear();
        s(j);
    }

    @Override // j$.util.stream.AbstractC1290n3, j$.util.stream.V0
    public final Object e() {
        return (long[]) super.e();
    }
}
