package com.google.protobuf;

import com.facebook.appevents.integrity.IntegrityManager;
import com.google.firebase.perf.util.Constants;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class R0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f8290a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f8291b;

    /* renamed from: c, reason: collision with root package name */
    public static final Q0 f8292c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f8293d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f8294e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f8295f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f8296g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f8297h;

    static {
        Unsafe j = j();
        f8290a = j;
        f8291b = AbstractC1224e.f8337a;
        boolean f6 = f(Long.TYPE);
        boolean f7 = f(Integer.TYPE);
        Q0 q0 = null;
        if (j != null) {
            if (!AbstractC1224e.a()) {
                q0 = new P0(j);
            } else if (f6) {
                q0 = new O0(j, 1);
            } else if (f7) {
                q0 = new O0(j, 0);
            }
        }
        f8292c = q0;
        f8293d = q0 == null ? false : q0.u();
        f8294e = q0 == null ? false : q0.t();
        f8295f = c(byte[].class);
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
        Field e6 = e();
        f8296g = (e6 == null || q0 == null) ? -1L : q0.l(e6);
        f8297h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(R0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f8290a.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    public static int c(Class cls) {
        if (f8294e) {
            return f8292c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f8294e) {
            f8292c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (AbstractC1224e.a()) {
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
            field = Buffer.class.getDeclaredField(IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static boolean f(Class cls) {
        if (!AbstractC1224e.a()) {
            return false;
        }
        try {
            Class cls2 = f8291b;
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
        return f8292c.f(f8295f + j, bArr);
    }

    public static byte h(long j, Object obj) {
        return (byte) ((f8292c.i((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & Constants.MAX_HOST_LENGTH);
    }

    public static byte i(long j, Object obj) {
        return (byte) ((f8292c.i((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & Constants.MAX_HOST_LENGTH);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new N0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j, byte b2) {
        f8292c.n(bArr, f8295f + j, b2);
    }

    public static void l(Object obj, long j, byte b2) {
        long j6 = (-4) & j;
        int i5 = f8292c.i(j6, obj);
        int i6 = ((~((int) j)) & 3) << 3;
        n(obj, j6, ((255 & b2) << i6) | (i5 & (~(Constants.MAX_HOST_LENGTH << i6))));
    }

    public static void m(Object obj, long j, byte b2) {
        long j6 = (-4) & j;
        int i5 = (((int) j) & 3) << 3;
        n(obj, j6, ((255 & b2) << i5) | (f8292c.i(j6, obj) & (~(Constants.MAX_HOST_LENGTH << i5))));
    }

    public static void n(Object obj, long j, int i5) {
        f8292c.q(obj, j, i5);
    }

    public static void o(Object obj, long j, long j6) {
        f8292c.r(obj, j, j6);
    }

    public static void p(long j, Object obj, Object obj2) {
        f8292c.s(j, obj, obj2);
    }
}
