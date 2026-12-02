package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class r7 extends s7 implements j$.util.c1 {
    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.c(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.j(this, consumer);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.i1, j$.util.stream.u7] */
    @Override // j$.util.stream.u7
    public final j$.util.i1 a(j$.util.i1 i1Var, long j6, long j7, long j8, long j9) {
        return new u7((j$.util.c1) i1Var, j6, j7, j8, j9);
    }

    @Override // j$.util.stream.s7
    public final Object b() {
        return new b2(1);
    }
}
