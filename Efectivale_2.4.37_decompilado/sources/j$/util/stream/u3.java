package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import okhttp3.internal.http2.Http2;

/* loaded from: classes2.dex */
public abstract class u3 implements f8 {

    /* renamed from: a, reason: collision with root package name */
    public static final x2 f12834a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final v2 f12835b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final w2 f12836c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final u2 f12837d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f12838e = new int[0];

    /* renamed from: f, reason: collision with root package name */
    public static final long[] f12839f = new long[0];

    /* renamed from: g, reason: collision with root package name */
    public static final double[] f12840g = new double[0];

    public abstract w1 A0(long j6, IntFunction intFunction);

    public abstract p4 D0();

    public abstract k5 E0(j$.util.i1 i1Var, k5 k5Var);

    public abstract k5 F0(k5 k5Var);

    public abstract j$.util.i1 G0(j$.util.i1 i1Var);

    public abstract void g0(j$.util.i1 i1Var, k5 k5Var);

    public abstract boolean h0(j$.util.i1 i1Var, k5 k5Var);

    public abstract e2 k0(j$.util.i1 i1Var, boolean z6, IntFunction intFunction);

    public abstract long l0(j$.util.i1 i1Var);

    @Override // j$.util.stream.f8
    public /* synthetic */ int w() {
        return 0;
    }

    public static j$.util.r r0(Function function) {
        j$.util.r rVar = new j$.util.r(5);
        rVar.f12526b = function;
        return rVar;
    }

    public static long X(long j6, long j7, long j8) {
        if (j6 >= 0) {
            return Math.max(-1L, Math.min(j6 - j7, j8));
        }
        return -1L;
    }

    public static long a0(long j6, long j7) {
        long j8 = j7 >= 0 ? j6 + j7 : Long.MAX_VALUE;
        if (j8 >= 0) {
            return j8;
        }
        return Long.MAX_VALUE;
    }

    public static j$.util.i1 Y(a7 a7Var, j$.util.i1 i1Var, long j6, long j7) {
        long a02 = a0(j6, j7);
        int i6 = t5.f12822a[a7Var.ordinal()];
        if (i6 == 1) {
            return new t7(i1Var, j6, a02);
        }
        if (i6 == 2) {
            return new s7((j$.util.z0) i1Var, j6, a02);
        }
        if (i6 == 3) {
            return new s7((j$.util.c1) i1Var, j6, a02);
        }
        if (i6 != 4) {
            throw new IllegalStateException("Unknown shape " + a7Var);
        }
        return new s7((j$.util.w0) i1Var, j6, a02);
    }

    public static j$.util.concurrent.t B0(r1 r1Var, Predicate predicate) {
        Objects.requireNonNull(predicate);
        Objects.requireNonNull(r1Var);
        return new j$.util.concurrent.t(a7.REFERENCE, r1Var, new j$.util.concurrent.t(5, r1Var, predicate));
    }

    public static y2 j0(a7 a7Var) {
        int i6 = g2.f12628a[a7Var.ordinal()];
        if (i6 == 1) {
            return f12834a;
        }
        if (i6 == 2) {
            return f12835b;
        }
        if (i6 == 3) {
            return f12836c;
        }
        if (i6 == 4) {
            return f12837d;
        }
        throw new IllegalStateException("Unknown shape " + a7Var);
    }

    public static j$.util.concurrent.t w0(r1 r1Var) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(r1Var);
        return new j$.util.concurrent.t(a7.INT_VALUE, r1Var, new l1(r1Var, 1));
    }

    public static m5 C0(c5 c5Var, long j6, long j7) {
        if (j6 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j6);
        }
        return new m5(c5Var, m0(j7), j6, j7);
    }

    public static e2 W(e2 e2Var, long j6, long j7, IntFunction intFunction) {
        if (j6 == 0 && j7 == e2Var.count()) {
            return e2Var;
        }
        j$.util.i1 spliterator = e2Var.spliterator();
        long j8 = j7 - j6;
        w1 Z = Z(j8, intFunction);
        Z.c(j8);
        for (int i6 = 0; i6 < j6 && spliterator.tryAdvance(new e0(29)); i6++) {
        }
        if (j7 == e2Var.count()) {
            spliterator.forEachRemaining(Z);
        } else {
            for (int i7 = 0; i7 < j8 && spliterator.tryAdvance(Z); i7++) {
            }
        }
        Z.end();
        return Z.build();
    }

    public static h2 f0(a7 a7Var, e2 e2Var, e2 e2Var2) {
        int i6 = g2.f12628a[a7Var.ordinal()];
        if (i6 == 1) {
            return new h2(e2Var, e2Var2);
        }
        if (i6 == 2) {
            return new h2((a2) e2Var, (a2) e2Var2);
        }
        if (i6 == 3) {
            return new h2((c2) e2Var, (c2) e2Var2);
        }
        if (i6 != 4) {
            throw new IllegalStateException("Unknown shape " + a7Var);
        }
        return new h2((y1) e2Var, (y1) e2Var2);
    }

    public static j$.util.concurrent.t y0(r1 r1Var) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(r1Var);
        return new j$.util.concurrent.t(a7.LONG_VALUE, r1Var, new l1(r1Var, 0));
    }

    public static void K() {
        throw new IllegalStateException("called wrong accept method");
    }

    public static j$.util.concurrent.t u0(r1 r1Var) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(r1Var);
        return new j$.util.concurrent.t(a7.DOUBLE_VALUE, r1Var, new l1(r1Var, 2));
    }

    public static void L() {
        throw new IllegalStateException("called wrong accept method");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.i2, j$.util.stream.w1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.u6, j$.util.stream.w1] */
    public static w1 Z(long j6, IntFunction intFunction) {
        if (j6 >= 0 && j6 < 2147483639) {
            return new i2(j6, intFunction);
        }
        return new u6();
    }

    public static void D() {
        throw new IllegalStateException("called wrong accept method");
    }

    public static void G(i5 i5Var, Integer num) {
        if (h8.f12648a) {
            h8.a(i5Var.getClass(), "{0} calling Sink.OfInt.accept(Integer)");
            throw null;
        }
        i5Var.accept(num.intValue());
    }

    public static void I(j5 j5Var, Long l6) {
        if (h8.f12648a) {
            h8.a(j5Var.getClass(), "{0} calling Sink.OfLong.accept(Long)");
            throw null;
        }
        j5Var.accept(l6.longValue());
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.a3, j$.util.stream.u1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.t6, j$.util.stream.u1] */
    public static u1 s0(long j6) {
        if (j6 < 0 || j6 >= 2147483639) {
            return new t6();
        }
        return new a3(j6);
    }

    public static void E(h5 h5Var, Double d6) {
        if (h8.f12648a) {
            h8.a(h5Var.getClass(), "{0} calling Sink.OfDouble.accept(Double)");
            throw null;
        }
        h5Var.accept(d6.doubleValue());
    }

    public static o5 x0(z0 z0Var, long j6, long j7) {
        if (j6 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j6);
        }
        return new o5(z0Var, m0(j7), j6, j7);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.j3, j$.util.stream.v1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.t6, j$.util.stream.v1] */
    public static v1 t0(long j6) {
        if (j6 < 0 || j6 >= 2147483639) {
            return new t6();
        }
        return new j3(j6);
    }

    public static Object[] M(d2 d2Var, IntFunction intFunction) {
        if (h8.f12648a) {
            h8.a(d2Var.getClass(), "{0} calling Node.OfPrimitive.asArray");
            throw null;
        }
        if (d2Var.count() >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) d2Var.count());
        d2Var.k(objArr, 0);
        return objArr;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.r2, j$.util.stream.t1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.t6, j$.util.stream.t1] */
    public static t1 i0(long j6) {
        if (j6 < 0 || j6 >= 2147483639) {
            return new t6();
        }
        return new r2(j6);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.function.LongFunction, j$.util.stream.k0, java.lang.Object] */
    public static e2 b0(u3 u3Var, j$.util.i1 i1Var, boolean z6, IntFunction intFunction) {
        long l02 = u3Var.l0(i1Var);
        if (l02 < 0 || !i1Var.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            ?? obj = new Object();
            obj.f12692a = intFunction;
            e2 e2Var = (e2) new k2(u3Var, i1Var, obj, new f2(7), 3).invoke();
            return z6 ? n0(e2Var, intFunction) : e2Var;
        }
        if (l02 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) l02);
        new p3(i1Var, u3Var, objArr).invoke();
        return new i2(objArr);
    }

    public static void R(a2 a2Var, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            a2Var.g((IntConsumer) consumer);
        } else {
            if (h8.f12648a) {
                h8.a(a2Var.getClass(), "{0} calling Node.OfInt.forEachRemaining(Consumer)");
                throw null;
            }
            ((j$.util.z0) a2Var.spliterator()).forEachRemaining(consumer);
        }
    }

    public static q5 z0(h1 h1Var, long j6, long j7) {
        if (j6 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j6);
        }
        return new q5(h1Var, m0(j7), j6, j7);
    }

    public static void O(a2 a2Var, Integer[] numArr, int i6) {
        if (h8.f12648a) {
            h8.a(a2Var.getClass(), "{0} calling Node.OfInt.copyInto(Integer[], int)");
            throw null;
        }
        int[] iArr = (int[]) a2Var.b();
        for (int i7 = 0; i7 < iArr.length; i7++) {
            numArr[i6 + i7] = Integer.valueOf(iArr[i7]);
        }
    }

    public static a2 U(a2 a2Var, long j6, long j7) {
        if (j6 == 0 && j7 == a2Var.count()) {
            return a2Var;
        }
        long j8 = j7 - j6;
        j$.util.z0 z0Var = (j$.util.z0) a2Var.spliterator();
        u1 s02 = s0(j8);
        s02.c(j8);
        for (int i6 = 0; i6 < j6 && z0Var.tryAdvance((IntConsumer) new z1(0)); i6++) {
        }
        if (j7 == a2Var.count()) {
            z0Var.forEachRemaining((IntConsumer) s02);
        } else {
            for (int i7 = 0; i7 < j8 && z0Var.tryAdvance((IntConsumer) s02); i7++) {
            }
        }
        s02.end();
        return s02.build();
    }

    public static a2 d0(u3 u3Var, j$.util.i1 i1Var, boolean z6) {
        long l02 = u3Var.l0(i1Var);
        if (l02 < 0 || !i1Var.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            a2 a2Var = (a2) new k2(u3Var, i1Var, new f2(3), new f2(4), 1).invoke();
            return z6 ? p0(a2Var) : a2Var;
        }
        if (l02 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        int[] iArr = new int[(int) l02];
        new n3(i1Var, u3Var, iArr).invoke();
        return new a3(iArr);
    }

    public static c2 e0(u3 u3Var, j$.util.i1 i1Var, boolean z6) {
        long l02 = u3Var.l0(i1Var);
        if (l02 < 0 || !i1Var.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            c2 c2Var = (c2) new k2(u3Var, i1Var, new f2(5), new f2(6), 2).invoke();
            return z6 ? q0(c2Var) : c2Var;
        }
        if (l02 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        long[] jArr = new long[(int) l02];
        new o3(i1Var, u3Var, jArr).invoke();
        return new j3(jArr);
    }

    public static void S(c2 c2Var, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            c2Var.g((LongConsumer) consumer);
        } else {
            if (h8.f12648a) {
                h8.a(c2Var.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((j$.util.c1) c2Var.spliterator()).forEachRemaining(consumer);
        }
    }

    public static void P(c2 c2Var, Long[] lArr, int i6) {
        if (h8.f12648a) {
            h8.a(c2Var.getClass(), "{0} calling Node.OfInt.copyInto(Long[], int)");
            throw null;
        }
        long[] jArr = (long[]) c2Var.b();
        for (int i7 = 0; i7 < jArr.length; i7++) {
            lArr[i6 + i7] = Long.valueOf(jArr[i7]);
        }
    }

    public static c2 V(c2 c2Var, long j6, long j7) {
        if (j6 == 0 && j7 == c2Var.count()) {
            return c2Var;
        }
        long j8 = j7 - j6;
        j$.util.c1 c1Var = (j$.util.c1) c2Var.spliterator();
        v1 t02 = t0(j8);
        t02.c(j8);
        for (int i6 = 0; i6 < j6 && c1Var.tryAdvance((LongConsumer) new b2(0)); i6++) {
        }
        if (j7 == c2Var.count()) {
            c1Var.forEachRemaining((LongConsumer) t02);
        } else {
            for (int i7 = 0; i7 < j8 && c1Var.tryAdvance((LongConsumer) t02); i7++) {
            }
        }
        t02.end();
        return t02.build();
    }

    public static y1 c0(u3 u3Var, j$.util.i1 i1Var, boolean z6) {
        long l02 = u3Var.l0(i1Var);
        if (l02 < 0 || !i1Var.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            y1 y1Var = (y1) new k2(u3Var, i1Var, new f2(1), new f2(2), 0).invoke();
            return z6 ? o0(y1Var) : y1Var;
        }
        if (l02 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        double[] dArr = new double[(int) l02];
        new m3(i1Var, u3Var, dArr).invoke();
        return new r2(dArr);
    }

    public static s5 v0(y yVar, long j6, long j7) {
        if (j6 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j6);
        }
        return new s5(yVar, m0(j7), j6, j7);
    }

    public static e2 n0(e2 e2Var, IntFunction intFunction) {
        if (e2Var.o() <= 0) {
            return e2Var;
        }
        long count = e2Var.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) count);
        new t3(e2Var, objArr, 1).invoke();
        return new i2(objArr);
    }

    public static void Q(y1 y1Var, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            y1Var.g((DoubleConsumer) consumer);
        } else {
            if (h8.f12648a) {
                h8.a(y1Var.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((j$.util.w0) y1Var.spliterator()).forEachRemaining(consumer);
        }
    }

    public static a2 p0(a2 a2Var) {
        if (a2Var.o() <= 0) {
            return a2Var;
        }
        long count = a2Var.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        int[] iArr = new int[(int) count];
        new t3(a2Var, iArr, 0).invoke();
        return new a3(iArr);
    }

    public static void N(y1 y1Var, Double[] dArr, int i6) {
        if (h8.f12648a) {
            h8.a(y1Var.getClass(), "{0} calling Node.OfDouble.copyInto(Double[], int)");
            throw null;
        }
        double[] dArr2 = (double[]) y1Var.b();
        for (int i7 = 0; i7 < dArr2.length; i7++) {
            dArr[i6 + i7] = Double.valueOf(dArr2[i7]);
        }
    }

    public static y1 T(y1 y1Var, long j6, long j7) {
        if (j6 == 0 && j7 == y1Var.count()) {
            return y1Var;
        }
        long j8 = j7 - j6;
        j$.util.w0 w0Var = (j$.util.w0) y1Var.spliterator();
        t1 i02 = i0(j8);
        i02.c(j8);
        for (int i6 = 0; i6 < j6 && w0Var.tryAdvance((DoubleConsumer) new x1(0)); i6++) {
        }
        if (j7 == y1Var.count()) {
            w0Var.forEachRemaining((DoubleConsumer) i02);
        } else {
            for (int i7 = 0; i7 < j8 && w0Var.tryAdvance((DoubleConsumer) i02); i7++) {
            }
        }
        i02.end();
        return i02.build();
    }

    public static c2 q0(c2 c2Var) {
        if (c2Var.o() <= 0) {
            return c2Var;
        }
        long count = c2Var.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        long[] jArr = new long[(int) count];
        new t3(c2Var, jArr, 0).invoke();
        return new j3(jArr);
    }

    public static int m0(long j6) {
        return (j6 != -1 ? z6.f12920u : 0) | z6.f12919t;
    }

    public static y1 o0(y1 y1Var) {
        if (y1Var.o() <= 0) {
            return y1Var;
        }
        long count = y1Var.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        double[] dArr = new double[(int) count];
        new t3(y1Var, dArr, 0).invoke();
        return new r2(dArr);
    }

    @Override // j$.util.stream.f8
    public Object f(a aVar, j$.util.i1 i1Var) {
        p4 D0 = D0();
        aVar.E0(i1Var, D0);
        return D0.get();
    }

    @Override // j$.util.stream.f8
    public Object j(u3 u3Var, j$.util.i1 i1Var) {
        return ((p4) new w4(this, u3Var, i1Var).invoke()).get();
    }
}
