package com.google.android.gms.internal.measurement;

import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f17705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f17706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final R2 f17707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f17708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f17709e;

    /* JADX WARN: Code duplicated, block: B:44:0x0152 A[PHI: r0
      0x0152: PHI (r0v29 java.lang.reflect.Field) = (r0v22 java.lang.reflect.Field), (r0v24 java.lang.reflect.Field) binds: [B:37:0x0140, B:43:0x0150] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:4:0x001d  */
    static {
        R2 p10;
        boolean z10;
        Field declaredField;
        R2 r10;
        Field declaredField2;
        Field declaredField3;
        Unsafe unsafeN = n();
        f17705a = unsafeN;
        int i10 = C1585c1.f17929a;
        f17706b = Memory.class;
        Class cls = Long.TYPE;
        boolean zO = o(cls);
        boolean zO2 = o(Integer.TYPE);
        Field field = null;
        if (unsafeN == null) {
            p10 = null;
        } else if (zO) {
            p10 = new Q2(unsafeN);
        } else if (zO2) {
            p10 = new P2(unsafeN);
        } else {
            p10 = null;
        }
        f17707c = p10;
        if (p10 != null) {
            try {
                Class<?> cls2 = p10.f17663a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                try {
                    declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
                } catch (Throwable unused) {
                    declaredField2 = null;
                }
                if (declaredField2 == null) {
                    try {
                        declaredField3 = Buffer.class.getDeclaredField("address");
                    } catch (Throwable unused2) {
                        declaredField3 = null;
                    }
                    if (declaredField3 != null) {
                        declaredField3.getType();
                        Class cls3 = Long.TYPE;
                    }
                }
            } catch (Throwable th) {
                Logger.getLogger(T2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        R2 r11 = f17707c;
        if (r11 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = r11.f17663a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                Class cls5 = Long.TYPE;
                cls4.getMethod("getInt", Object.class, cls5);
                cls4.getMethod("putInt", Object.class, cls5, Integer.TYPE);
                cls4.getMethod("getLong", Object.class, cls5);
                cls4.getMethod("putLong", Object.class, cls5, cls5);
                cls4.getMethod("getObject", Object.class, cls5);
                cls4.getMethod("putObject", Object.class, cls5, Object.class);
                z10 = true;
            } catch (Throwable th2) {
                Logger.getLogger(T2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                z10 = false;
            }
        }
        f17708d = z10;
        t(byte[].class);
        t(boolean[].class);
        u(boolean[].class);
        t(int[].class);
        u(int[].class);
        t(long[].class);
        u(long[].class);
        t(float[].class);
        u(float[].class);
        t(double[].class);
        u(double[].class);
        t(Object[].class);
        u(Object[].class);
        int i11 = C1585c1.f17929a;
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused3) {
            declaredField = null;
        }
        if (declaredField == null) {
            try {
                declaredField = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused4) {
                declaredField = null;
            }
            if (declaredField != null && declaredField.getType() == Long.TYPE) {
                field = declaredField;
            }
        } else {
            field = declaredField;
        }
        if (field != null && (r10 = f17707c) != null) {
            r10.f17663a.objectFieldOffset(field);
        }
        f17709e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private T2() {
    }

    public static Object a(Class cls) {
        try {
            return f17705a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int b(long j10, Object obj) {
        return f17707c.f17663a.getInt(obj, j10);
    }

    public static void c(int i10, long j10, Object obj) {
        f17707c.f17663a.putInt(obj, j10, i10);
    }

    public static long d(long j10, Object obj) {
        return f17707c.f17663a.getLong(obj, j10);
    }

    public static void e(Object obj, long j10, long j11) {
        f17707c.f17663a.putLong(obj, j10, j11);
    }

    public static boolean f(long j10, Object obj) {
        return f17707c.a(j10, obj);
    }

    public static void g(Object obj, long j10, boolean z10) {
        f17707c.b(obj, j10, z10);
    }

    public static float h(long j10, Object obj) {
        return f17707c.c(j10, obj);
    }

    public static void i(Object obj, long j10, float f10) {
        f17707c.d(obj, j10, f10);
    }

    public static double j(long j10, Object obj) {
        return f17707c.e(j10, obj);
    }

    public static void k(Object obj, long j10, double d10) {
        f17707c.f(obj, j10, d10);
    }

    public static Object l(long j10, Object obj) {
        return f17707c.f17663a.getObject(obj, j10);
    }

    public static void m(long j10, Object obj, Object obj2) {
        f17707c.f17663a.putObject(obj, j10, obj2);
    }

    public static Unsafe n() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new O2());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(T2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static boolean o(Class cls) {
        int i10 = C1585c1.f17929a;
        try {
            Class cls2 = f17706b;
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

    public static /* synthetic */ boolean p(long j10, Object obj) {
        return ((byte) ((f17707c.f17663a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & C2606t1.f25309c)) != 0;
    }

    public static /* synthetic */ boolean q(long j10, Object obj) {
        return ((byte) ((f17707c.f17663a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & C2606t1.f25309c)) != 0;
    }

    public static /* synthetic */ void r(Object obj, long j10, boolean z10) {
        Unsafe unsafe = f17707c.f17663a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i11) | ((~(C2606t1.f25309c << i11)) & i10));
    }

    public static /* synthetic */ void s(Object obj, long j10, boolean z10) {
        Unsafe unsafe = f17707c.f17663a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i10) | ((~(C2606t1.f25309c << i10)) & unsafe.getInt(obj, j11)));
    }

    public static void t(Class cls) {
        if (f17708d) {
            f17707c.f17663a.arrayBaseOffset(cls);
        }
    }

    public static void u(Class cls) {
        if (f17708d) {
            f17707c.f17663a.arrayIndexScale(cls);
        }
    }
}
