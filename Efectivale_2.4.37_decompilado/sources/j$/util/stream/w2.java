package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class w2 extends y2 implements c2 {
    @Override // j$.util.stream.e2
    public final /* synthetic */ void forEach(Consumer consumer) {
        u3.S(this, consumer);
    }

    @Override // j$.util.stream.y2, j$.util.stream.e2
    public final /* synthetic */ e2 j(long j6, long j7, IntFunction intFunction) {
        return u3.V(this, j6, j7);
    }

    @Override // j$.util.stream.y2, j$.util.stream.e2
    public final /* bridge */ /* synthetic */ e2 a(int i6) {
        a(i6);
        throw null;
    }

    @Override // j$.util.stream.y2, j$.util.stream.e2
    public final d2 a(int i6) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ void k(Object[] objArr, int i6) {
        u3.P(this, (Long[]) objArr, i6);
    }

    @Override // j$.util.stream.d2
    public final /* bridge */ /* synthetic */ Object b() {
        return u3.f12839f;
    }

    @Override // j$.util.stream.e2
    public final /* bridge */ /* synthetic */ j$.util.f1 spliterator() {
        return j$.util.w1.f12953c;
    }

    @Override // j$.util.stream.e2
    public final /* bridge */ /* synthetic */ j$.util.i1 spliterator() {
        return j$.util.w1.f12953c;
    }
}
