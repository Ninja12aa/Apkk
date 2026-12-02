package j$.util.concurrent;

import j$.util.U;
import j$.util.stream.A0;
import j$.util.stream.AbstractC1231c;
import j$.util.stream.EnumC1324u3;
import j$.util.stream.IntStream;
import j$.util.stream.J;
import j$.util.stream.N1;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.security.AccessController;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/* loaded from: classes2.dex */
public class ThreadLocalRandom extends Random {
    private static final long serialVersionUID = -5851777807851030925L;

    /* renamed from: a, reason: collision with root package name */
    public long f10829a;

    /* renamed from: b, reason: collision with root package name */
    public int f10830b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10831c;
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("rnd", Long.TYPE), new ObjectStreamField("initialized", Boolean.TYPE)};

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f10825d = new ThreadLocal();

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f10826e = new AtomicInteger();

    /* renamed from: f, reason: collision with root package name */
    public static final t f10827f = new ThreadLocal();

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicLong f10828g = new AtomicLong(f(System.currentTimeMillis()) ^ f(System.nanoTime()));

    public /* synthetic */ ThreadLocalRandom(int i6) {
        this();
    }

    public static int e(long j) {
        long j6 = (j ^ (j >>> 33)) * (-49064778989728563L);
        return (int) (((j6 ^ (j6 >>> 33)) * (-4265267296055464877L)) >>> 32);
    }

    public static long f(long j) {
        long j6 = (j ^ (j >>> 33)) * (-49064778989728563L);
        long j7 = (j6 ^ (j6 >>> 33)) * (-4265267296055464877L);
        return j7 ^ (j7 >>> 33);
    }

    private ThreadLocalRandom() {
        this.f10831c = true;
    }

    public static final void d() {
        int addAndGet = f10826e.addAndGet(-1640531527);
        if (addAndGet == 0) {
            addAndGet = 1;
        }
        long f2 = f(f10828g.getAndAdd(-4942790177534073029L));
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) f10827f.get();
        threadLocalRandom.f10829a = f2;
        threadLocalRandom.f10830b = addAndGet;
    }

    public static ThreadLocalRandom current() {
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) f10827f.get();
        if (threadLocalRandom.f10830b == 0) {
            d();
        }
        return threadLocalRandom;
    }

    @Override // java.util.Random
    public final void setSeed(long j) {
        if (this.f10831c) {
            throw new UnsupportedOperationException();
        }
    }

    public final long g() {
        long j = this.f10829a - 7046029254386353131L;
        this.f10829a = j;
        return j;
    }

    @Override // java.util.Random
    public final int next(int i6) {
        return nextInt() >>> (32 - i6);
    }

    public final long c(long j, long j6) {
        long f2 = f(g());
        if (j >= j6) {
            return f2;
        }
        long j7 = j6 - j;
        long j8 = j7 - 1;
        if ((j7 & j8) == 0) {
            return (f2 & j8) + j;
        }
        if (j7 > 0) {
            while (true) {
                long j9 = f2 >>> 1;
                long j10 = j9 + j8;
                long j11 = j9 % j7;
                if (j10 - j11 >= 0) {
                    return j11 + j;
                }
                f2 = f(g());
            }
        } else {
            while (true) {
                if (f2 >= j && f2 < j6) {
                    return f2;
                }
                f2 = f(g());
            }
        }
    }

    public final int b(int i6, int i7) {
        int e5 = e(g());
        if (i6 >= i7) {
            return e5;
        }
        int i8 = i7 - i6;
        int i9 = i8 - 1;
        if ((i8 & i9) == 0) {
            return (e5 & i9) + i6;
        }
        if (i8 > 0) {
            int i10 = e5 >>> 1;
            while (true) {
                int i11 = i10 + i9;
                int i12 = i10 % i8;
                if (i11 - i12 >= 0) {
                    return i12 + i6;
                }
                i10 = e(g()) >>> 1;
            }
        } else {
            while (true) {
                if (e5 >= i6 && e5 < i7) {
                    return e5;
                }
                e5 = e(g());
            }
        }
    }

    public final double a(double d6, double d7) {
        double nextLong = (nextLong() >>> 11) * 1.1102230246251565E-16d;
        if (d6 >= d7) {
            return nextLong;
        }
        double d8 = ((d7 - d6) * nextLong) + d6;
        return d8 >= d7 ? Double.longBitsToDouble(Double.doubleToLongBits(d7) - 1) : d8;
    }

    @Override // java.util.Random
    public final int nextInt() {
        return e(g());
    }

    @Override // java.util.Random
    public final int nextInt(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        int e5 = e(g());
        int i7 = i6 - 1;
        if ((i6 & i7) == 0) {
            return e5 & i7;
        }
        while (true) {
            int i8 = e5 >>> 1;
            int i9 = i8 + i7;
            int i10 = i8 % i6;
            if (i9 - i10 >= 0) {
                return i10;
            }
            e5 = e(g());
        }
    }

    public int nextInt(int i6, int i7) {
        if (i6 >= i7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return b(i6, i7);
    }

    @Override // java.util.Random
    public final long nextLong() {
        return f(g());
    }

    public final long nextLong(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        long f2 = f(g());
        long j6 = j - 1;
        if ((j & j6) == 0) {
            return f2 & j6;
        }
        while (true) {
            long j7 = f2 >>> 1;
            long j8 = j7 + j6;
            long j9 = j7 % j;
            if (j8 - j9 >= 0) {
                return j9;
            }
            f2 = f(g());
        }
    }

    public final long nextLong(long j, long j6) {
        if (j >= j6) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return c(j, j6);
    }

    @Override // java.util.Random
    public final double nextDouble() {
        return (f(g()) >>> 11) * 1.1102230246251565E-16d;
    }

    public final double nextDouble(double d6) {
        if (d6 <= 0.0d) {
            throw new IllegalArgumentException("bound must be positive");
        }
        double f2 = (f(g()) >>> 11) * 1.1102230246251565E-16d * d6;
        return f2 < d6 ? f2 : Double.longBitsToDouble(Double.doubleToLongBits(d6) - 1);
    }

    public final double nextDouble(double d6, double d7) {
        if (d6 >= d7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return a(d6, d7);
    }

    @Override // java.util.Random
    public final boolean nextBoolean() {
        return e(g()) < 0;
    }

    @Override // java.util.Random
    public final float nextFloat() {
        return (e(g()) >>> 8) * 5.9604645E-8f;
    }

    @Override // java.util.Random
    public final double nextGaussian() {
        ThreadLocal threadLocal = f10825d;
        Double d6 = (Double) threadLocal.get();
        if (d6 != null) {
            threadLocal.set(null);
            return d6.doubleValue();
        }
        while (true) {
            double nextDouble = (nextDouble() * 2.0d) - 1.0d;
            double nextDouble2 = (nextDouble() * 2.0d) - 1.0d;
            double d7 = (nextDouble2 * nextDouble2) + (nextDouble * nextDouble);
            if (d7 < 1.0d && d7 != 0.0d) {
                double sqrt = StrictMath.sqrt((StrictMath.log(d7) * (-2.0d)) / d7);
                f10825d.set(Double.valueOf(nextDouble2 * sqrt));
                return nextDouble * sqrt;
            }
        }
    }

    @Override // java.util.Random
    public final IntStream ints(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        return IntStream.Wrapper.convert(N1.A(new v(0L, j, Integer.MAX_VALUE, 0), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints() {
        return IntStream.Wrapper.convert(N1.A(new v(0L, Long.MAX_VALUE, Integer.MAX_VALUE, 0), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(long j, int i6, int i7) {
        if (j < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (i6 >= i7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return IntStream.Wrapper.convert(N1.A(new v(0L, j, i6, i7), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(int i6, int i7) {
        if (i6 >= i7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return IntStream.Wrapper.convert(N1.A(new v(0L, Long.MAX_VALUE, i6, i7), false));
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [j$.util.stream.B0, j$.util.stream.c] */
    @Override // java.util.Random
    public final LongStream longs(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        w wVar = new w(0L, j, Long.MAX_VALUE, 0L);
        return A0.a(new AbstractC1231c(wVar, EnumC1324u3.F(wVar), false));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j$.util.stream.B0, j$.util.stream.c] */
    @Override // java.util.Random
    public final LongStream longs() {
        w wVar = new w(0L, Long.MAX_VALUE, Long.MAX_VALUE, 0L);
        return A0.a(new AbstractC1231c(wVar, EnumC1324u3.F(wVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [j$.util.stream.B0, j$.util.stream.c] */
    @Override // java.util.Random
    public final LongStream longs(long j, long j6, long j7) {
        if (j < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (j6 >= j7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        w wVar = new w(0L, j, j6, j7);
        return A0.a(new AbstractC1231c(wVar, EnumC1324u3.F(wVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [j$.util.stream.B0, j$.util.stream.c] */
    @Override // java.util.Random
    public final LongStream longs(long j, long j6) {
        if (j >= j6) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        w wVar = new w(0L, Long.MAX_VALUE, j, j6);
        return A0.a(new AbstractC1231c(wVar, EnumC1324u3.F(wVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [j$.util.stream.K, j$.util.stream.c] */
    @Override // java.util.Random
    public final DoubleStream doubles(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        u uVar = new u(0L, j, Double.MAX_VALUE, 0.0d);
        return J.a(new AbstractC1231c(uVar, EnumC1324u3.F(uVar), false));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j$.util.stream.K, j$.util.stream.c] */
    @Override // java.util.Random
    public final DoubleStream doubles() {
        u uVar = new u(0L, Long.MAX_VALUE, Double.MAX_VALUE, 0.0d);
        return J.a(new AbstractC1231c(uVar, EnumC1324u3.F(uVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [j$.util.stream.K, j$.util.stream.c] */
    @Override // java.util.Random
    public final DoubleStream doubles(long j, double d6, double d7) {
        if (j < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (d6 >= d7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        u uVar = new u(0L, j, d6, d7);
        return J.a(new AbstractC1231c(uVar, EnumC1324u3.F(uVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [j$.util.stream.K, j$.util.stream.c] */
    @Override // java.util.Random
    public final DoubleStream doubles(double d6, double d7) {
        if (d6 >= d7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        u uVar = new u(0L, Long.MAX_VALUE, d6, d7);
        return J.a(new AbstractC1231c(uVar, EnumC1324u3.F(uVar), false));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.ThreadLocal, j$.util.concurrent.t] */
    static {
        if (((Boolean) AccessController.doPrivileged(new U(1))).booleanValue()) {
            byte[] seed = SecureRandom.getSeed(8);
            long j = seed[0] & 255;
            for (int i6 = 1; i6 < 8; i6++) {
                j = (j << 8) | (seed[i6] & 255);
            }
            f10828g.set(j);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("rnd", this.f10829a);
        putFields.put("initialized", true);
        objectOutputStream.writeFields();
    }

    private Object readResolve() {
        return current();
    }
}
