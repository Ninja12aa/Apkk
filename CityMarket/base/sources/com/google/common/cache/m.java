package com.google.common.cache;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Striped64.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends Number {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal<int[]> f20680d = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Random f20681e = new Random();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f20682f = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Unsafe f20683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f20684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f20685i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile transient b[] f20686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile transient long f20687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile transient int f20688c;

    /* JADX INFO: compiled from: Striped64.java */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        public static Unsafe a() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ Unsafe run() {
            return a();
        }
    }

    /* JADX INFO: compiled from: Striped64.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Unsafe f20689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f20690c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f20691a;

        static {
            try {
                Unsafe unsafeF = m.f();
                f20689b = unsafeF;
                f20690c = unsafeF.objectFieldOffset(b.class.getDeclaredField("a"));
            } catch (Exception e10) {
                throw new Error(e10);
            }
        }

        public b(long j10) {
            this.f20691a = j10;
        }

        public final boolean a(long j10, long j11) {
            return f20689b.compareAndSwapLong(this, f20690c, j10, j11);
        }
    }

    static {
        try {
            Unsafe unsafeF = f();
            f20683g = unsafeF;
            f20684h = unsafeF.objectFieldOffset(m.class.getDeclaredField("b"));
            f20685i = unsafeF.objectFieldOffset(m.class.getDeclaredField("c"));
        } catch (Exception e10) {
            throw new Error(e10);
        }
    }

    public static Unsafe f() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new a());
        }
    }

    public final boolean d(long j10, long j11) {
        return f20683g.compareAndSwapLong(this, f20684h, j10, j11);
    }

    public final boolean e() {
        return f20683g.compareAndSwapInt(this, f20685i, 0, 1);
    }
}
