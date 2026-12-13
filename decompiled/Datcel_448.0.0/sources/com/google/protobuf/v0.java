package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f11401a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f11402b;

    /* renamed from: c, reason: collision with root package name */
    public static final u0 f11403c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f11404d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f11405e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f11406f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f11407g;

    static {
        Unsafe j9 = j();
        f11401a = j9;
        f11402b = AbstractC0617c.f11336a;
        boolean f9 = f(Long.TYPE);
        boolean f10 = f(Integer.TYPE);
        u0 u0Var = null;
        if (j9 != null) {
            if (!AbstractC0617c.a()) {
                u0Var = new t0(j9);
            } else if (f9) {
                u0Var = new s0(j9, 1);
            } else if (f10) {
                u0Var = new s0(j9, 0);
            }
        }
        f11403c = u0Var;
        f11404d = u0Var == null ? false : u0Var.s();
        f11405e = u0Var == null ? false : u0Var.r();
        f11406f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field e9 = e();
        if (e9 != null && u0Var != null) {
            u0Var.j(e9);
        }
        f11407g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(v0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f11401a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    public static int c(Class cls) {
        if (f11405e) {
            return f11403c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f11405e) {
            f11403c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (AbstractC0617c.a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static boolean f(Class cls) {
        if (!AbstractC0617c.a()) {
            return false;
        }
        try {
            Class cls2 = f11402b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(long j9, byte[] bArr) {
        return f11403c.d(bArr, f11406f + j9);
    }

    public static byte h(Object obj, long j9) {
        return (byte) ((f11403c.g(obj, (-4) & j9) >>> ((int) (((~j9) & 3) << 3))) & 255);
    }

    public static byte i(Object obj, long j9) {
        return (byte) ((f11403c.g(obj, (-4) & j9) >>> ((int) ((j9 & 3) << 3))) & 255);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new r0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j9, byte b9) {
        f11403c.l(bArr, f11406f + j9, b9);
    }

    public static void l(Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int g2 = f11403c.g(obj, j10);
        int i9 = ((~((int) j9)) & 3) << 3;
        n(j10, obj, ((255 & b9) << i9) | (g2 & (~(255 << i9))));
    }

    public static void m(Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int i9 = (((int) j9) & 3) << 3;
        n(j10, obj, ((255 & b9) << i9) | (f11403c.g(obj, j10) & (~(255 << i9))));
    }

    public static void n(long j9, Object obj, int i9) {
        f11403c.o(j9, obj, i9);
    }

    public static void o(Object obj, long j9, Object obj2) {
        f11403c.q(obj, j9, obj2);
    }
}
