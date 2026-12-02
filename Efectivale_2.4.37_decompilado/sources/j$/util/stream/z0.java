package j$.util.stream;

import j$.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public abstract class z0 extends a implements IntStream {
    @Override // j$.util.stream.IntStream
    public final j$.util.e0 findAny() {
        return (j$.util.e0) H0(f0.f12617d);
    }

    @Override // j$.util.stream.IntStream
    public final j$.util.e0 findFirst() {
        return (j$.util.e0) H0(f0.f12616c);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream sorted() {
        return new d6(this, z6.f12916q | z6.f12914o, 0);
    }

    public void forEach(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        H0(new m0(intConsumer, false));
    }

    public void forEachOrdered(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        H0(new m0(intConsumer, true));
    }

    public static j$.util.z0 T0(j$.util.i1 i1Var) {
        if (i1Var instanceof j$.util.z0) {
            return (j$.util.z0) i1Var;
        }
        if (h8.f12648a) {
            h8.a(a.class, "using IntStream.adapt(Spliterator<Integer> s)");
            throw null;
        }
        throw new UnsupportedOperationException("IntStream.adapt(Spliterator<Integer> s)");
    }

    @Override // j$.util.stream.a
    public final a7 L0() {
        return a7.INT_VALUE;
    }

    @Override // j$.util.stream.a
    public final e2 J0(a aVar, j$.util.i1 i1Var, boolean z6, IntFunction intFunction) {
        return u3.d0(aVar, i1Var, z6);
    }

    @Override // j$.util.stream.a
    public final j$.util.i1 S0(a aVar, Supplier supplier, boolean z6) {
        return new b7(aVar, supplier, z6);
    }

    @Override // j$.util.stream.a
    public final boolean K0(j$.util.i1 i1Var, k5 k5Var) {
        IntConsumer k0Var;
        boolean e6;
        j$.util.z0 T0 = T0(i1Var);
        if (k5Var instanceof IntConsumer) {
            k0Var = (IntConsumer) k5Var;
        } else {
            if (h8.f12648a) {
                h8.a(a.class, "using IntStream.adapt(Sink<Integer> s)");
                throw null;
            }
            Objects.requireNonNull(k5Var);
            k0Var = new j$.util.k0(k5Var, 1);
        }
        do {
            e6 = k5Var.e();
            if (e6) {
                break;
            }
        } while (T0.tryAdvance(k0Var));
        return e6;
    }

    @Override // j$.util.stream.u3
    public final w1 A0(long j6, IntFunction intFunction) {
        return u3.s0(j6);
    }

    @Override // j$.util.stream.g
    public final j$.util.n0 iterator() {
        j$.util.z0 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.k1(spliterator);
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final j$.util.z0 spliterator() {
        return T0(super.spliterator());
    }

    @Override // j$.util.stream.IntStream
    public final k1 asLongStream() {
        return new s(this, 0, 1);
    }

    @Override // j$.util.stream.IntStream
    public final b0 asDoubleStream() {
        return new q(this, 0, 3);
    }

    @Override // j$.util.stream.IntStream
    public final x6 boxed() {
        return new p(this, 0, new e0(9), 1);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream e() {
        Objects.requireNonNull(null);
        return new r(this, z6.f12915p | z6.f12913n, 1);
    }

    @Override // j$.util.stream.IntStream
    public final x6 mapToObj(IntFunction intFunction) {
        Objects.requireNonNull(intFunction);
        return new p(this, z6.f12915p | z6.f12913n, intFunction, 1);
    }

    @Override // j$.util.stream.IntStream
    public final k1 l() {
        Objects.requireNonNull(null);
        return new s(this, z6.f12915p | z6.f12913n, 2);
    }

    @Override // j$.util.stream.IntStream
    public final b0 g() {
        Objects.requireNonNull(null);
        return new q(this, z6.f12915p | z6.f12913n, 4);
    }

    @Override // j$.util.stream.IntStream
    public final int reduce(int i6, IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return ((Integer) H0(new k4(a7.INT_VALUE, intBinaryOperator, i6))).intValue();
    }

    @Override // j$.util.stream.IntStream
    public final IntStream s(k0 k0Var) {
        Objects.requireNonNull(k0Var);
        return new t0(this, z6.f12915p | z6.f12913n | z6.f12919t, k0Var, 1);
    }

    @Override // j$.util.stream.IntStream
    public final j$.util.e0 reduce(IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return (j$.util.e0) H0(new x3(a7.INT_VALUE, intBinaryOperator, 3));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream b() {
        Objects.requireNonNull(null);
        return new r(this, z6.f12919t, 3);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream peek(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return new t0(this, intConsumer);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream limit(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException(Long.toString(j6));
        }
        return u3.x0(this, 0L, j6);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream skip(long j6) {
        if (j6 >= 0) {
            return j6 == 0 ? this : u3.x0(this, j6, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j6));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream a() {
        int i6 = z8.f12928a;
        Objects.requireNonNull(null);
        return new d6(this, z8.f12928a, 1);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream c() {
        int i6 = z8.f12928a;
        Objects.requireNonNull(null);
        return new d6(this, z8.f12929b, 2);
    }

    @Override // j$.util.stream.IntStream
    public final long count() {
        return ((Long) H0(new b4(3))).longValue();
    }

    @Override // j$.util.stream.IntStream
    public final IntStream distinct() {
        return ((c5) boxed()).distinct().mapToInt(new e0(8));
    }

    @Override // j$.util.stream.IntStream
    public final int sum() {
        return reduce(0, new e0(13));
    }

    @Override // j$.util.stream.IntStream
    public final j$.util.e0 min() {
        return reduce(new e0(10));
    }

    @Override // j$.util.stream.IntStream
    public final j$.util.e0 max() {
        return reduce(new e0(14));
    }

    @Override // j$.util.stream.IntStream
    public final j$.util.d0 average() {
        long j6 = ((long[]) collect(new e0(15), new e0(16), new e0(17)))[0];
        return j6 > 0 ? new j$.util.d0(r0[1] / j6) : j$.util.d0.f12447c;
    }

    @Override // j$.util.stream.IntStream
    public final j$.util.z summaryStatistics() {
        return (j$.util.z) collect(new j$.time.format.a(10), new e0(11), new e0(12));
    }

    @Override // j$.util.stream.IntStream
    public final Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        n nVar = new n(biConsumer, 1);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objIntConsumer);
        Objects.requireNonNull(nVar);
        return H0(new z3(a7.INT_VALUE, nVar, objIntConsumer, supplier, 4));
    }

    @Override // j$.util.stream.IntStream
    public final boolean y() {
        return ((Boolean) H0(u3.w0(r1.ANY))).booleanValue();
    }

    @Override // j$.util.stream.IntStream
    public final boolean q() {
        return ((Boolean) H0(u3.w0(r1.ALL))).booleanValue();
    }

    @Override // j$.util.stream.IntStream
    public final boolean t() {
        return ((Boolean) H0(u3.w0(r1.NONE))).booleanValue();
    }

    @Override // j$.util.stream.IntStream
    public final int[] toArray() {
        return (int[]) u3.p0((a2) I0(new e0(7))).b();
    }
}
