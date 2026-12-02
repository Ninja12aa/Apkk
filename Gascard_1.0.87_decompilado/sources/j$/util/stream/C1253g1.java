package j$.util.stream;

import j$.util.Spliterator;

/* renamed from: j$.util.stream.g1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1253g1 extends AbstractC1263i1 implements S0 {
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.E, j$.util.stream.B1] */
    @Override // j$.util.stream.W0
    public final j$.util.E spliterator() {
        return new B1(this);
    }

    @Override // j$.util.stream.W0
    public final Spliterator spliterator() {
        return new B1(this);
    }
}
