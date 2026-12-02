package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class L3 extends O3 implements InterfaceC1352v {
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.Q3, j$.util.Spliterator] */
    @Override // j$.util.stream.Q3
    public final Spliterator a(Spliterator spliterator, long j, long j6, long j7, long j8) {
        return new Q3((InterfaceC1352v) spliterator, j, j6, j7, j8);
    }

    @Override // j$.util.stream.O3
    public final Object b() {
        return new P0(1);
    }
}
