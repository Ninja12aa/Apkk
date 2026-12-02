package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f7066a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f7067b;

    /* renamed from: c, reason: collision with root package name */
    public static final t0 f7068c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f7069d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f7070e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f7071f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f7072g;

    static {
        boolean s6;
        boolean r6;
        Unsafe j = j();
        f7066a = j;
        f7067b = AbstractC0875c.f7001a;
        boolean f2 = f(Long.TYPE);
        boolean f6 = f(Integer.TYPE);
        t0 t0Var = null;
        if (j != null) {
            if (AbstractC0875c.a()) {
                if (f2) {
                    t0Var = new r0(j, 1);
                } else if (f6) {
                    t0Var = new r0(j, 0);
                }
            } else {
                t0Var = new t0(j);
            }
        }
        f7068c = t0Var;
        boolean z3 = false;
        if (t0Var == null) {
            s6 = false;
        } else {
            s6 = t0Var.s();
        }
        f7069d = s6;
        if (t0Var == null) {
            r6 = false;
        } else {
            r6 = t0Var.r();
        }
        f7070e = r6;
        f7071f = c(byte[].class);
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
        Field e5 = e();
        if (e5 != null && t0Var != null) {
            t0Var.j(e5);
        }
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z3 = true;
        }
        f7072g = z3;
    }

    public static void a(Throwable th) {
        Logger.getLogger(u0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f7066a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    public static int c(Class cls) {
        if (f7070e) {
            return f7068c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f7070e) {
            f7068c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (AbstractC0875c.a()) {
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
        if (!AbstractC0875c.a()) {
            return false;
        }
        try {
            Class cls2 = f7067b;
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

    public static byte g(byte[] bArr, long j) {
        return f7068c.d(f7071f + j, bArr);
    }

    public static byte h(long j, Object obj) {
        return (byte) ((f7068c.g((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte i(long j, Object obj) {
        return (byte) ((f7068c.g((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j, byte b6) {
        f7068c.l(bArr, f7071f + j, b6);
    }

    public static void l(Object obj, long j, byte b6) {
        long j6 = (-4) & j;
        int g6 = f7068c.g(j6, obj);
        int i6 = ((~((int) j)) & 3) << 3;
        n(((255 & b6) << i6) | (g6 & (~(255 << i6))), j6, obj);
    }

    public static void m(Object obj, long j, byte b6) {
        long j6 = (-4) & j;
        int i6 = (((int) j) & 3) << 3;
        n(((255 & b6) << i6) | (f7068c.g(j6, obj) & (~(255 << i6))), j6, obj);
    }

    public static void n(int i6, long j, Object obj) {
        f7068c.o(i6, j, obj);
    }

    public static void o(Object obj, long j, long j6) {
        f7068c.p(obj, j, j6);
    }

    public static void p(long j, Object obj, Object obj2) {
        f7068c.q(j, obj, obj2);
    }
}
