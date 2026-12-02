package j$.util.concurrent;

import j$.util.stream.IntStream;
import j$.util.stream.a0;
import j$.util.stream.j1;
import j$.util.stream.z6;
import j$.util.x1;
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
    public long f12391a;

    /* renamed from: b, reason: collision with root package name */
    public int f12392b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12393c;
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("rnd", Long.TYPE), new ObjectStreamField("initialized", Boolean.TYPE)};

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f12387d = new ThreadLocal();

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f12388e = new AtomicInteger();

    /* renamed from: f, reason: collision with root package name */
    public static final v f12389f = new ThreadLocal();

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicLong f12390g = new AtomicLong(f(System.currentTimeMillis()) ^ f(System.nanoTime()));

    public /* synthetic */ ThreadLocalRandom(int i6) {
        this();
    }

    public static int e(long j6) {
        long j7 = (j6 ^ (j6 >>> 33)) * (-49064778989728563L);
        return (int) (((j7 ^ (j7 >>> 33)) * (-4265267296055464877L)) >>> 32);
    }

    public static long f(long j6) {
        long j7 = (j6 ^ (j6 >>> 33)) * (-49064778989728563L);
        long j8 = (j7 ^ (j7 >>> 33)) * (-4265267296055464877L);
        return j8 ^ (j8 >>> 33);
    }

    private ThreadLocalRandom() {
        this.f12393c = true;
    }

    public static final void d() {
        int addAndGet = f12388e.addAndGet(-1640531527);
        if (addAndGet == 0) {
            addAndGet = 1;
        }
        long f6 = f(f12390g.getAndAdd(-4942790177534073029L));
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) f12389f.get();
        threadLocalRandom.f12391a = f6;
        threadLocalRandom.f12392b = addAndGet;
    }

    public static ThreadLocalRandom current() {
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) f12389f.get();
        if (threadLocalRandom.f12392b == 0) {
            d();
        }
        return threadLocalRandom;
    }

    @Override // java.util.Random
    public final void setSeed(long j6) {
        if (this.f12393c) {
            throw new UnsupportedOperationException();
        }
    }

    public final long g() {
        long j6 = this.f12391a - 7046029254386353131L;
        this.f12391a = j6;
        return j6;
    }

    @Override // java.util.Random
    public final int next(int i6) {
        return nextInt() >>> (32 - i6);
    }

    public final long c(long j6, long j7) {
        long f6 = f(g());
        if (j6 >= j7) {
            return f6;
        }
        long j8 = j7 - j6;
        long j9 = j8 - 1;
        if ((j8 & j9) == 0) {
            return (f6 & j9) + j6;
        }
        if (j8 > 0) {
            while (true) {
                long j10 = f6 >>> 1;
                long j11 = j10 + j9;
                long j12 = j10 % j8;
                if (j11 - j12 >= 0) {
                    return j12 + j6;
                }
                f6 = f(g());
            }
        } else {
            while (true) {
                if (f6 >= j6 && f6 < j7) {
                    return f6;
                }
                f6 = f(g());
            }
        }
    }

    public final int b(int i6, int i7) {
        int e6 = e(g());
        if (i6 >= i7) {
            return e6;
        }
        int i8 = i7 - i6;
        int i9 = i8 - 1;
        if ((i8 & i9) == 0) {
            return (e6 & i9) + i6;
        }
        if (i8 > 0) {
            int i10 = e6 >>> 1;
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
                if (e6 >= i6 && e6 < i7) {
                    return e6;
                }
                e6 = e(g());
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
        int e6 = e(g());
        int i7 = i6 - 1;
        if ((i6 & i7) == 0) {
            return e6 & i7;
        }
        while (true) {
            int i8 = e6 >>> 1;
            int i9 = i8 + i7;
            int i10 = i8 % i6;
            if (i9 - i10 >= 0) {
                return i10;
            }
            e6 = e(g());
        }
    }

    public final int nextInt(int i6, int i7) {
        if (i6 >= i7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return b(i6, i7);
    }

    @Override // java.util.Random
    public final long nextLong() {
        return f(g());
    }

    public final long nextLong(long j6) {
        if (j6 <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        long f6 = f(g());
        long j7 = j6 - 1;
        if ((j6 & j7) == 0) {
            return f6 & j7;
        }
        while (true) {
            long j8 = f6 >>> 1;
            long j9 = j8 + j7;
            long j10 = j8 % j6;
            if (j9 - j10 >= 0) {
                return j10;
            }
            f6 = f(g());
        }
    }

    public final long nextLong(long j6, long j7) {
        if (j6 >= j7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return c(j6, j7);
    }

    @Override // java.util.Random
    public final double nextDouble() {
        return (f(g()) >>> 11) * 1.1102230246251565E-16d;
    }

    public final double nextDouble(double d6) {
        if (d6 <= 0.0d) {
            throw new IllegalArgumentException("bound must be positive");
        }
        double f6 = (f(g()) >>> 11) * 1.1102230246251565E-16d * d6;
        return f6 < d6 ? f6 : Double.longBitsToDouble(Double.doubleToLongBits(d6) - 1);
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
        ThreadLocal threadLocal = f12387d;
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
                f12387d.set(Double.valueOf(nextDouble2 * sqrt));
                return nextDouble * sqrt;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [j$.util.stream.IntStream, j$.util.stream.a] */
    @Override // java.util.Random
    public final IntStream ints(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        x xVar = new x(0L, j6, Integer.MAX_VALUE, 0);
        return IntStream.Wrapper.convert(new j$.util.stream.a(xVar, z6.j(xVar), false));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j$.util.stream.IntStream, j$.util.stream.a] */
    @Override // java.util.Random
    public final java.util.stream.IntStream ints() {
        x xVar = new x(0L, Long.MAX_VALUE, Integer.MAX_VALUE, 0);
        return IntStream.Wrapper.convert(new j$.util.stream.a(xVar, z6.j(xVar), false));
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [j$.util.stream.IntStream, j$.util.stream.a] */
    @Override // java.util.Random
    public final java.util.stream.IntStream ints(long j6, int i6, int i7) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (i6 >= i7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        x xVar = new x(0L, j6, i6, i7);
        return IntStream.Wrapper.convert(new j$.util.stream.a(xVar, z6.j(xVar), false));
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [j$.util.stream.IntStream, j$.util.stream.a] */
    @Override // java.util.Random
    public final java.util.stream.IntStream ints(int i6, int i7) {
        if (i6 >= i7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        x xVar = new x(0L, Long.MAX_VALUE, i6, i7);
        return IntStream.Wrapper.convert(new j$.util.stream.a(xVar, z6.j(xVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [j$.util.stream.k1, j$.util.stream.a] */
    @Override // java.util.Random
    public final LongStream longs(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        y yVar = new y(0L, j6, Long.MAX_VALUE, 0L);
        return j1.f(new j$.util.stream.a(yVar, z6.j(yVar), false));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j$.util.stream.k1, j$.util.stream.a] */
    @Override // java.util.Random
    public final LongStream longs() {
        y yVar = new y(0L, Long.MAX_VALUE, Long.MAX_VALUE, 0L);
        return j1.f(new j$.util.stream.a(yVar, z6.j(yVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [j$.util.stream.k1, j$.util.stream.a] */
    @Override // java.util.Random
    public final LongStream longs(long j6, long j7, long j8) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (j7 >= j8) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        y yVar = new y(0L, j6, j7, j8);
        return j1.f(new j$.util.stream.a(yVar, z6.j(yVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [j$.util.stream.k1, j$.util.stream.a] */
    @Override // java.util.Random
    public final LongStream longs(long j6, long j7) {
        if (j6 >= j7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        y yVar = new y(0L, Long.MAX_VALUE, j6, j7);
        return j1.f(new j$.util.stream.a(yVar, z6.j(yVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [j$.util.stream.b0, j$.util.stream.a] */
    @Override // java.util.Random
    public final DoubleStream doubles(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        w wVar = new w(0L, j6, Double.MAX_VALUE, 0.0d);
        return a0.f(new j$.util.stream.a(wVar, z6.j(wVar), false));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j$.util.stream.b0, j$.util.stream.a] */
    @Override // java.util.Random
    public final DoubleStream doubles() {
        w wVar = new w(0L, Long.MAX_VALUE, Double.MAX_VALUE, 0.0d);
        return a0.f(new j$.util.stream.a(wVar, z6.j(wVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [j$.util.stream.b0, j$.util.stream.a] */
    @Override // java.util.Random
    public final DoubleStream doubles(long j6, double d6, double d7) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (d6 >= d7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        w wVar = new w(0L, j6, d6, d7);
        return a0.f(new j$.util.stream.a(wVar, z6.j(wVar), false));
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [j$.util.stream.b0, j$.util.stream.a] */
    @Override // java.util.Random
    public final DoubleStream doubles(double d6, double d7) {
        if (d6 >= d7) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        w wVar = new w(0L, Long.MAX_VALUE, d6, d7);
        return a0.f(new j$.util.stream.a(wVar, z6.j(wVar), false));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.ThreadLocal, j$.util.concurrent.v] */
    static {
        if (((Boolean) AccessController.doPrivileged(new x1(1))).booleanValue()) {
            byte[] seed = SecureRandom.getSeed(8);
            long j6 = seed[0] & 255;
            for (int i6 = 1; i6 < 8; i6++) {
                j6 = (j6 << 8) | (seed[i6] & 255);
            }
            f12390g.set(j6);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("rnd", this.f12391a);
        putFields.put("initialized", true);
        objectOutputStream.writeFields();
    }

    private Object readResolve() {
        return current();
    }
}
