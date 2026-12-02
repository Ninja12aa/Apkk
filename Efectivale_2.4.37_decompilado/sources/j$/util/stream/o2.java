package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class o2 extends p2 implements c2 {
    @Override // j$.util.stream.e2
    public final /* synthetic */ void forEach(Consumer consumer) {
        u3.S(this, consumer);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ e2 j(long j6, long j7, IntFunction intFunction) {
        return u3.V(this, j6, j7);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ void k(Object[] objArr, int i6) {
        u3.P(this, (Long[]) objArr, i6);
    }

    @Override // j$.util.stream.d2
    public final Object newArray(int i6) {
        return new long[i6];
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.f1, j$.util.stream.i3] */
    @Override // j$.util.stream.e2
    public final j$.util.f1 spliterator() {
        return new i3(this);
    }

    @Override // j$.util.stream.e2
    public final j$.util.i1 spliterator() {
        return new i3(this);
    }
}
