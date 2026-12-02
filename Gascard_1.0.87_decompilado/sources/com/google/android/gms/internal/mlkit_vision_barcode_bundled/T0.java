package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class T0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f6770a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f6771b;

    /* renamed from: c, reason: collision with root package name */
    public static final S0 f6772c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f6773d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f6774e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f6775f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f6776g;

    /* JADX WARN: Removed duplicated region for block: B:15:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    static {
        boolean z3;
        S0 s02;
        boolean z4;
        Field b6;
        S0 s03;
        Unsafe i6 = i();
        f6770a = i6;
        int i7 = L.f6739a;
        f6771b = Memory.class;
        Class cls = Long.TYPE;
        boolean o6 = o(cls);
        Class cls2 = Integer.TYPE;
        boolean o7 = o(cls2);
        S0 s04 = null;
        if (i6 != null) {
            if (o6) {
                s04 = new S0(i6);
            } else if (o7) {
                s04 = new S0(i6);
            }
        }
        f6772c = s04;
        boolean z6 = true;
        if (s04 != null) {
            try {
                Class<?> cls3 = s04.f6767a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
            } catch (Throwable th) {
                Logger.getLogger(T0.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
            if (b() != null) {
                z3 = true;
                f6773d = z3;
                s02 = f6772c;
                if (s02 != null) {
                    try {
                        Class<?> cls4 = s02.f6767a.getClass();
                        cls4.getMethod("objectFieldOffset", Field.class);
                        cls4.getMethod("arrayBaseOffset", Class.class);
                        cls4.getMethod("arrayIndexScale", Class.class);
                        cls4.getMethod("getInt", Object.class, cls);
                        cls4.getMethod("putInt", Object.class, cls, cls2);
                        cls4.getMethod("getLong", Object.class, cls);
                        cls4.getMethod("putLong", Object.class, cls, cls);
                        cls4.getMethod("getObject", Object.class, cls);
                        cls4.getMethod("putObject", Object.class, cls, Object.class);
                        z4 = true;
                    } catch (Throwable th2) {
                        Logger.getLogger(T0.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                    }
                    f6774e = z4;
                    f6775f = p(byte[].class);
                    p(boolean[].class);
                    a(boolean[].class);
                    p(int[].class);
                    a(int[].class);
                    p(long[].class);
                    a(long[].class);
                    p(float[].class);
                    a(float[].class);
                    p(double[].class);
                    a(double[].class);
                    p(Object[].class);
                    a(Object[].class);
                    b6 = b();
                    if (b6 != null && (s03 = f6772c) != null) {
                        s03.f6767a.objectFieldOffset(b6);
                    }
                    if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                        z6 = false;
                    }
                    f6776g = z6;
                }
                z4 = false;
                f6774e = z4;
                f6775f = p(byte[].class);
                p(boolean[].class);
                a(boolean[].class);
                p(int[].class);
                a(int[].class);
                p(long[].class);
                a(long[].class);
                p(float[].class);
                a(float[].class);
                p(double[].class);
                a(double[].class);
                p(Object[].class);
                a(Object[].class);
                b6 = b();
                if (b6 != null) {
                    s03.f6767a.objectFieldOffset(b6);
                }
                if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                }
                f6776g = z6;
            }
        }
        z3 = false;
        f6773d = z3;
        s02 = f6772c;
        if (s02 != null) {
        }
        z4 = false;
        f6774e = z4;
        f6775f = p(byte[].class);
        p(boolean[].class);
        a(boolean[].class);
        p(int[].class);
        a(int[].class);
        p(long[].class);
        a(long[].class);
        p(float[].class);
        a(float[].class);
        p(double[].class);
        a(double[].class);
        p(Object[].class);
        a(Object[].class);
        b6 = b();
        if (b6 != null) {
        }
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
        }
        f6776g = z6;
    }

    public static void a(Class cls) {
        if (f6774e) {
            f6772c.f6767a.arrayIndexScale(cls);
        }
    }

    public static Field b() {
        Field field;
        Field field2;
        int i6 = L.f6739a;
        try {
            field = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            field = null;
        }
        if (field == null) {
            try {
                field2 = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused2) {
                field2 = null;
            }
            if (field2 == null || field2.getType() != Long.TYPE) {
                return null;
            }
            return field2;
        }
        return field;
    }

    public static void c(Object obj, long j, byte b6) {
        S0 s02 = f6772c;
        long j6 = (-4) & j;
        int i6 = s02.f6767a.getInt(obj, j6);
        int i7 = ((~((int) j)) & 3) << 3;
        s02.f6767a.putInt(obj, j6, ((255 & b6) << i7) | (i6 & (~(255 << i7))));
    }

    public static void d(Object obj, long j, byte b6) {
        S0 s02 = f6772c;
        long j6 = (-4) & j;
        int i6 = (((int) j) & 3) << 3;
        s02.f6767a.putInt(obj, j6, ((255 & b6) << i6) | (s02.f6767a.getInt(obj, j6) & (~(255 << i6))));
    }

    public static int e(long j, Object obj) {
        return f6772c.f6767a.getInt(obj, j);
    }

    public static long f(long j, Object obj) {
        return f6772c.f6767a.getLong(obj, j);
    }

    public static Object g(Class cls) {
        try {
            return f6770a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    public static Object h(long j, Object obj) {
        return f6772c.f6767a.getObject(obj, j);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(int i6, long j, Object obj) {
        f6772c.f6767a.putInt(obj, j, i6);
    }

    public static void k(Object obj, long j, long j6) {
        f6772c.f6767a.putLong(obj, j, j6);
    }

    public static void l(long j, Object obj, Object obj2) {
        f6772c.f6767a.putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean m(long j, Object obj) {
        if (((byte) ((f6772c.f6767a.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean n(long j, Object obj) {
        if (((byte) ((f6772c.f6767a.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static boolean o(Class cls) {
        int i6 = L.f6739a;
        try {
            Class cls2 = f6771b;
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

    public static int p(Class cls) {
        if (f6774e) {
            return f6772c.f6767a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
