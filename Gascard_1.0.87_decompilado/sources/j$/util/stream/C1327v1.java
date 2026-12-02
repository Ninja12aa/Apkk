package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;

/* renamed from: j$.util.stream.v1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1327v1 extends C1270j3 implements S0, M0 {
    @Override // j$.util.stream.M0, j$.util.stream.O0
    public final S0 build() {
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
        super.i((int[]) obj, i6);
    }

    @Override // j$.util.stream.AbstractC1290n3, j$.util.stream.V0
    public final void j(Object obj) {
        super.j((IntConsumer) obj);
    }

    @Override // j$.util.stream.C1270j3, j$.util.stream.AbstractC1290n3, java.lang.Iterable, j$.util.stream.V0, j$.util.stream.W0
    public final j$.util.E spliterator() {
        return super.spliterator();
    }

    @Override // j$.util.stream.C1270j3, j$.util.stream.AbstractC1290n3, java.lang.Iterable, j$.util.stream.V0, j$.util.stream.W0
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
        return (int[]) super.e();
    }
}
