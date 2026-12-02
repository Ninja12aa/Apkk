package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class t2 extends n6 implements y1, t1 {
    @Override // j$.util.stream.k5
    public final /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // j$.util.stream.w1
    public final e2 build() {
        return this;
    }

    @Override // j$.util.stream.t1, j$.util.stream.w1
    public final y1 build() {
        return this;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final void end() {
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ e2 j(long j6, long j7, IntFunction intFunction) {
        return u3.T(this, j6, j7);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ Object[] m(IntFunction intFunction) {
        return u3.M(this, intFunction);
    }

    @Override // j$.util.stream.h5
    public final /* synthetic */ void n(Double d6) {
        u3.E(this, d6);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ int o() {
        return 0;
    }

    @Override // j$.util.stream.e2
    public final /* bridge */ /* synthetic */ e2 a(int i6) {
        a(i6);
        throw null;
    }

    @Override // j$.util.stream.d2, j$.util.stream.e2
    public final d2 a(int i6) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ void k(Object[] objArr, int i6) {
        u3.N(this, (Double[]) objArr, i6);
    }

    @Override // j$.util.stream.t6, j$.util.stream.d2
    public final void f(int i6, Object obj) {
        super.f(i6, (double[]) obj);
    }

    @Override // j$.util.stream.t6, j$.util.stream.d2
    public final void g(Object obj) {
        super.g((DoubleConsumer) obj);
    }

    @Override // j$.util.stream.n6, j$.util.stream.t6, java.lang.Iterable, j$.util.stream.d2, j$.util.stream.e2
    public final j$.util.f1 spliterator() {
        return super.spliterator();
    }

    @Override // j$.util.stream.n6, j$.util.stream.t6, java.lang.Iterable, j$.util.stream.d2, j$.util.stream.e2
    public final j$.util.i1 spliterator() {
        return super.spliterator();
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        clear();
        s(j6);
    }

    @Override // j$.util.stream.t6, j$.util.stream.d2
    public final Object b() {
        return (double[]) super.b();
    }
}
