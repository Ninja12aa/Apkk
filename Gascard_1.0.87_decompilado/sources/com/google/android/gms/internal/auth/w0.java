package com.google.android.gms.internal.auth;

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
public abstract class w0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f6673a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f6674b;

    /* renamed from: c, reason: collision with root package name */
    public static final v0 f6675c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f6676d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f6677e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f6678f;

    /* JADX WARN: Removed duplicated region for block: B:15:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    static {
        boolean z3;
        v0 v0Var;
        boolean z4;
        Field p6;
        v0 v0Var2;
        Unsafe e5 = e();
        f6673a = e5;
        int i6 = C.f6552a;
        f6674b = Memory.class;
        Class cls = Long.TYPE;
        boolean m6 = m(cls);
        Class cls2 = Integer.TYPE;
        boolean m7 = m(cls2);
        v0 v0Var3 = null;
        if (e5 != null) {
            if (m6) {
                v0Var3 = new v0(e5);
            } else if (m7) {
                v0Var3 = new v0(e5);
            }
        }
        f6675c = v0Var3;
        boolean z6 = true;
        if (v0Var3 != null) {
            try {
                Class<?> cls3 = v0Var3.f6669a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
            } catch (Throwable th) {
                Logger.getLogger(w0.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
            if (p() != null) {
                z3 = true;
                f6676d = z3;
                v0Var = f6675c;
                if (v0Var != null) {
                    try {
                        Class<?> cls4 = v0Var.f6669a.getClass();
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
                        Logger.getLogger(w0.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                    }
                    f6677e = z4;
                    n(byte[].class);
                    n(boolean[].class);
                    o(boolean[].class);
                    n(int[].class);
                    o(int[].class);
                    n(long[].class);
                    o(long[].class);
                    n(float[].class);
                    o(float[].class);
                    n(double[].class);
                    o(double[].class);
                    n(Object[].class);
                    o(Object[].class);
                    p6 = p();
                    if (p6 != null && (v0Var2 = f6675c) != null) {
                        v0Var2.f6669a.objectFieldOffset(p6);
                    }
                    if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                        z6 = false;
                    }
                    f6678f = z6;
                }
                z4 = false;
                f6677e = z4;
                n(byte[].class);
                n(boolean[].class);
                o(boolean[].class);
                n(int[].class);
                o(int[].class);
                n(long[].class);
                o(long[].class);
                n(float[].class);
                o(float[].class);
                n(double[].class);
                o(double[].class);
                n(Object[].class);
                o(Object[].class);
                p6 = p();
                if (p6 != null) {
                    v0Var2.f6669a.objectFieldOffset(p6);
                }
                if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                }
                f6678f = z6;
            }
        }
        z3 = false;
        f6676d = z3;
        v0Var = f6675c;
        if (v0Var != null) {
        }
        z4 = false;
        f6677e = z4;
        n(byte[].class);
        n(boolean[].class);
        o(boolean[].class);
        n(int[].class);
        o(int[].class);
        n(long[].class);
        o(long[].class);
        n(float[].class);
        o(float[].class);
        n(double[].class);
        o(double[].class);
        n(Object[].class);
        o(Object[].class);
        p6 = p();
        if (p6 != null) {
        }
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
        }
        f6678f = z6;
    }

    public static int a(long j, Object obj) {
        return f6675c.f6669a.getInt(obj, j);
    }

    public static long b(long j, Object obj) {
        return f6675c.f6669a.getLong(obj, j);
    }

    public static Object c(Class cls) {
        try {
            return f6673a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    public static Object d(long j, Object obj) {
        return f6675c.f6669a.getObject(obj, j);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe e() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ void f(Object obj, long j, boolean z3) {
        v0 v0Var = f6675c;
        long j6 = (-4) & j;
        int i6 = v0Var.f6669a.getInt(obj, j6);
        int i7 = ((~((int) j)) & 3) << 3;
        v0Var.f6669a.putInt(obj, j6, ((z3 ? 1 : 0) << i7) | ((~(255 << i7)) & i6));
    }

    public static /* synthetic */ void g(Object obj, long j, boolean z3) {
        v0 v0Var = f6675c;
        long j6 = (-4) & j;
        int i6 = (((int) j) & 3) << 3;
        v0Var.f6669a.putInt(obj, j6, ((z3 ? 1 : 0) << i6) | ((~(255 << i6)) & v0Var.f6669a.getInt(obj, j6)));
    }

    public static void h(int i6, long j, Object obj) {
        f6675c.f6669a.putInt(obj, j, i6);
    }

    public static void i(Object obj, long j, long j6) {
        f6675c.f6669a.putLong(obj, j, j6);
    }

    public static void j(long j, Object obj, Object obj2) {
        f6675c.f6669a.putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean k(long j, Object obj) {
        if (((byte) ((f6675c.f6669a.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean l(long j, Object obj) {
        if (((byte) ((f6675c.f6669a.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static boolean m(Class cls) {
        int i6 = C.f6552a;
        try {
            Class cls2 = f6674b;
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

    public static void n(Class cls) {
        if (f6677e) {
            f6675c.f6669a.arrayBaseOffset(cls);
        }
    }

    public static void o(Class cls) {
        if (f6677e) {
            f6675c.f6669a.arrayIndexScale(cls);
        }
    }

    public static Field p() {
        Field field;
        Field field2;
        int i6 = C.f6552a;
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
}
