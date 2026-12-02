package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.stream.m1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1283m1 extends C1260h3 implements Q0, L0 {
    @Override // j$.util.stream.L0, j$.util.stream.O0
    public final Q0 build() {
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
        super.i((double[]) obj, i6);
    }

    @Override // j$.util.stream.AbstractC1290n3, j$.util.stream.V0
    public final void j(Object obj) {
        super.j((DoubleConsumer) obj);
    }

    @Override // j$.util.stream.C1260h3, j$.util.stream.AbstractC1290n3, java.lang.Iterable, j$.util.stream.V0, j$.util.stream.W0
    public final j$.util.E spliterator() {
        return super.spliterator();
    }

    @Override // j$.util.stream.C1260h3, j$.util.stream.AbstractC1290n3, java.lang.Iterable, j$.util.stream.V0, j$.util.stream.W0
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
        return (double[]) super.e();
    }
}
