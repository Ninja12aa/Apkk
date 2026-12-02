package j$.util.stream;

import j$.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public abstract class h1 extends a implements k1 {
    @Override // j$.util.stream.k1
    public final j$.util.f0 findAny() {
        return (j$.util.f0) H0(g0.f12627d);
    }

    @Override // j$.util.stream.k1
    public final j$.util.f0 findFirst() {
        return (j$.util.f0) H0(g0.f12626c);
    }

    @Override // j$.util.stream.k1
    public final k1 sorted() {
        return new e6(this, z6.f12916q | z6.f12914o, 0);
    }

    public void forEach(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        H0(new n0(longConsumer, false));
    }

    public void forEachOrdered(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        H0(new n0(longConsumer, true));
    }

    public static j$.util.c1 T0(j$.util.i1 i1Var) {
        if (i1Var instanceof j$.util.c1) {
            return (j$.util.c1) i1Var;
        }
        if (h8.f12648a) {
            h8.a(a.class, "using LongStream.adapt(Spliterator<Long> s)");
            throw null;
        }
        throw new UnsupportedOperationException("LongStream.adapt(Spliterator<Long> s)");
    }

    @Override // j$.util.stream.a
    public final a7 L0() {
        return a7.LONG_VALUE;
    }

    @Override // j$.util.stream.a
    public final e2 J0(a aVar, j$.util.i1 i1Var, boolean z6, IntFunction intFunction) {
        return u3.e0(aVar, i1Var, z6);
    }

    @Override // j$.util.stream.a
    public final j$.util.i1 S0(a aVar, Supplier supplier, boolean z6) {
        return new b7(aVar, supplier, z6);
    }

    @Override // j$.util.stream.a
    public final boolean K0(j$.util.i1 i1Var, k5 k5Var) {
        LongConsumer o0Var;
        boolean e6;
        j$.util.c1 T0 = T0(i1Var);
        if (k5Var instanceof LongConsumer) {
            o0Var = (LongConsumer) k5Var;
        } else {
            if (h8.f12648a) {
                h8.a(a.class, "using LongStream.adapt(Sink<Long> s)");
                throw null;
            }
            Objects.requireNonNull(k5Var);
            o0Var = new j$.util.o0(k5Var, 1);
        }
        do {
            e6 = k5Var.e();
            if (e6) {
                break;
            }
        } while (T0.tryAdvance(o0Var));
        return e6;
    }

    @Override // j$.util.stream.u3
    public final w1 A0(long j6, IntFunction intFunction) {
        return u3.t0(j6);
    }

    @Override // j$.util.stream.g
    public final j$.util.r0 iterator() {
        j$.util.c1 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.l1(spliterator);
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final j$.util.c1 spliterator() {
        return T0(super.spliterator());
    }

    @Override // j$.util.stream.k1
    public final b0 asDoubleStream() {
        return new q(this, z6.f12913n, 5);
    }

    @Override // j$.util.stream.k1
    public final x6 boxed() {
        return new p(this, 0, new e0(23), 2);
    }

    @Override // j$.util.stream.k1
    public final k1 e() {
        Objects.requireNonNull(null);
        return new s(this, z6.f12915p | z6.f12913n, 3);
    }

    @Override // j$.util.stream.k1
    public final x6 mapToObj(LongFunction longFunction) {
        Objects.requireNonNull(longFunction);
        return new p(this, z6.f12915p | z6.f12913n, longFunction, 2);
    }

    @Override // j$.util.stream.k1
    public final IntStream B() {
        Objects.requireNonNull(null);
        return new r(this, z6.f12915p | z6.f12913n, 4);
    }

    @Override // j$.util.stream.k1
    public final b0 k() {
        Objects.requireNonNull(null);
        return new q(this, z6.f12915p | z6.f12913n, 6);
    }

    @Override // j$.util.stream.k1
    public final k1 d(j$.util.r rVar) {
        Objects.requireNonNull(rVar);
        return new d1(this, z6.f12915p | z6.f12913n | z6.f12919t, rVar, 0);
    }

    @Override // j$.util.stream.k1
    public final k1 b() {
        Objects.requireNonNull(null);
        return new s(this, z6.f12919t, 5);
    }

    @Override // j$.util.stream.k1
    public final k1 peek(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        return new d1(this, longConsumer);
    }

    @Override // j$.util.stream.k1
    public final k1 limit(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException(Long.toString(j6));
        }
        return u3.z0(this, 0L, j6);
    }

    @Override // j$.util.stream.k1
    public final k1 skip(long j6) {
        if (j6 >= 0) {
            return j6 == 0 ? this : u3.z0(this, j6, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j6));
    }

    @Override // j$.util.stream.k1
    public final k1 a() {
        int i6 = z8.f12928a;
        Objects.requireNonNull(null);
        return new e6(this, z8.f12928a, 1);
    }

    @Override // j$.util.stream.k1
    public final k1 c() {
        int i6 = z8.f12928a;
        Objects.requireNonNull(null);
        return new e6(this, z8.f12929b, 2);
    }

    @Override // j$.util.stream.k1
    public final k1 distinct() {
        return ((c5) boxed()).distinct().mapToLong(new e0(20));
    }

    @Override // j$.util.stream.k1
    public final long sum() {
        return reduce(0L, new e0(28));
    }

    @Override // j$.util.stream.k1
    public final j$.util.f0 min() {
        return reduce(new e0(19));
    }

    @Override // j$.util.stream.k1
    public final j$.util.f0 max() {
        return reduce(new e0(27));
    }

    @Override // j$.util.stream.k1
    public final j$.util.d0 average() {
        long j6 = ((long[]) collect(new e0(24), new e0(25), new e0(26)))[0];
        return j6 > 0 ? new j$.util.d0(r0[1] / j6) : j$.util.d0.f12447c;
    }

    @Override // j$.util.stream.k1
    public final long reduce(long j6, LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return ((Long) H0(new v3(a7.LONG_VALUE, longBinaryOperator, j6))).longValue();
    }

    @Override // j$.util.stream.k1
    public final j$.util.c0 summaryStatistics() {
        return (j$.util.c0) collect(new j$.time.format.a(11), new e0(18), new e0(21));
    }

    @Override // j$.util.stream.k1
    public final Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        n nVar = new n(biConsumer, 2);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objLongConsumer);
        Objects.requireNonNull(nVar);
        return H0(new z3(a7.LONG_VALUE, nVar, objLongConsumer, supplier, 0));
    }

    @Override // j$.util.stream.k1
    public final boolean r() {
        return ((Boolean) H0(u3.y0(r1.ANY))).booleanValue();
    }

    @Override // j$.util.stream.k1
    public final j$.util.f0 reduce(LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return (j$.util.f0) H0(new x3(a7.LONG_VALUE, longBinaryOperator, 0));
    }

    @Override // j$.util.stream.k1
    public final boolean x() {
        return ((Boolean) H0(u3.y0(r1.ALL))).booleanValue();
    }

    @Override // j$.util.stream.k1
    public final boolean n() {
        return ((Boolean) H0(u3.y0(r1.NONE))).booleanValue();
    }

    @Override // j$.util.stream.k1
    public final long[] toArray() {
        return (long[]) u3.q0((c2) I0(new e0(22))).b();
    }

    @Override // j$.util.stream.k1
    public final long count() {
        return ((Long) H0(new b4(0))).longValue();
    }
}
