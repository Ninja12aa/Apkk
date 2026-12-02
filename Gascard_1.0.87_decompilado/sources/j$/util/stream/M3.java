package j$.util.stream;

import j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class M3 extends O3 implements j$.util.y {
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.Q3, j$.util.Spliterator] */
    @Override // j$.util.stream.Q3
    public final Spliterator a(Spliterator spliterator, long j, long j6, long j7, long j8) {
        return new Q3((j$.util.y) spliterator, j, j6, j7, j8);
    }

    @Override // j$.util.stream.O3
    public final Object b() {
        return new R0(1);
    }
}
