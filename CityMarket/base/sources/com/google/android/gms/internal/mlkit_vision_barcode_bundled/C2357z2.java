package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2357z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f19375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f19376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC2352y2 f19377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f19378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f19379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f19380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f19381g;

    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0165 A[PHI: r0
      0x0165: PHI (r0v42 java.lang.reflect.Field) = (r0v35 java.lang.reflect.Field), (r0v37 java.lang.reflect.Field) binds: [B:43:0x0153, B:49:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        AbstractC2352y2 c2342w2;
        Field declaredField;
        boolean z10;
        boolean z11;
        Field declaredField2;
        Field field;
        AbstractC2352y2 abstractC2352y2;
        Unsafe unsafeJ = j();
        f19375a = unsafeJ;
        int i10 = C2335v0.f19341a;
        f19376b = Memory.class;
        Class cls = Long.TYPE;
        boolean zS = s(cls);
        boolean zS2 = s(Integer.TYPE);
        if (unsafeJ == null) {
            c2342w2 = null;
        } else if (zS) {
            c2342w2 = new C2347x2(unsafeJ);
        } else if (zS2) {
            c2342w2 = new C2342w2(unsafeJ);
        } else {
            c2342w2 = null;
        }
        f19377c = c2342w2;
        if (c2342w2 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls2 = c2342w2.f19359a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                try {
                    declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
                } catch (Throwable unused) {
                    declaredField = null;
                }
                if (declaredField == null) {
                    try {
                        declaredField = Buffer.class.getDeclaredField("address");
                    } catch (Throwable unused2) {
                        declaredField = null;
                    }
                    if (declaredField == null || declaredField.getType() != Long.TYPE) {
                        declaredField = null;
                    }
                }
                if (declaredField == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th) {
                Logger.getLogger(C2357z2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        f19378d = z10;
        AbstractC2352y2 abstractC2352y3 = f19377c;
        if (abstractC2352y3 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls3 = abstractC2352y3.f19359a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                z11 = true;
            } catch (Throwable th2) {
                Logger.getLogger(C2357z2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                z11 = false;
            }
        }
        f19379e = z11;
        f19380f = u(byte[].class);
        u(boolean[].class);
        a(boolean[].class);
        u(int[].class);
        a(int[].class);
        u(long[].class);
        a(long[].class);
        u(float[].class);
        a(float[].class);
        u(double[].class);
        a(double[].class);
        u(Object[].class);
        a(Object[].class);
        int i11 = C2335v0.f19341a;
        try {
            declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        if (declaredField2 == null) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused4) {
                declaredField2 = null;
            }
            if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
                field = null;
            } else {
                field = declaredField2;
            }
        } else {
            field = declaredField2;
        }
        if (field != null && (abstractC2352y2 = f19377c) != null) {
            abstractC2352y2.f19359a.objectFieldOffset(field);
        }
        f19381g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private C2357z2() {
    }

    public static void a(Class cls) {
        if (f19379e) {
            f19377c.f19359a.arrayIndexScale(cls);
        }
    }

    public static void b(Object obj, long j10, byte b10) {
        AbstractC2352y2 abstractC2352y2 = f19377c;
        long j11 = (-4) & j10;
        int i10 = abstractC2352y2.f19359a.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        abstractC2352y2.f19359a.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(C2606t1.f25309c << i11))));
    }

    public static void c(Object obj, long j10, byte b10) {
        AbstractC2352y2 abstractC2352y2 = f19377c;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        abstractC2352y2.f19359a.putInt(obj, j11, ((255 & b10) << i10) | (abstractC2352y2.f19359a.getInt(obj, j11) & (~(C2606t1.f25309c << i10))));
    }

    public static double d(long j10, Object obj) {
        return f19377c.a(j10, obj);
    }

    public static float e(long j10, Object obj) {
        return f19377c.b(j10, obj);
    }

    public static int f(long j10, Object obj) {
        return f19377c.f19359a.getInt(obj, j10);
    }

    public static long g(long j10, Object obj) {
        return f19377c.f19359a.getLong(obj, j10);
    }

    public static Object h(Class cls) {
        try {
            return f19375a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static Object i(long j10, Object obj) {
        return f19377c.f19359a.getObject(obj, j10);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C2337v2());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(Object obj, long j10, boolean z10) {
        f19377c.c(obj, j10, z10);
    }

    public static void l(Object obj, long j10, double d10) {
        f19377c.e(obj, j10, d10);
    }

    public static void m(Object obj, long j10, float f10) {
        f19377c.f(obj, j10, f10);
    }

    public static void n(int i10, long j10, Object obj) {
        f19377c.f19359a.putInt(obj, j10, i10);
    }

    public static void o(Object obj, long j10, long j11) {
        f19377c.f19359a.putLong(obj, j10, j11);
    }

    public static void p(long j10, Object obj, Object obj2) {
        f19377c.f19359a.putObject(obj, j10, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean q(long j10, Object obj) {
        return ((byte) ((f19377c.f19359a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & C2606t1.f25309c)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean r(long j10, Object obj) {
        return ((byte) ((f19377c.f19359a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & C2606t1.f25309c)) != 0;
    }

    public static boolean s(Class cls) {
        int i10 = C2335v0.f19341a;
        try {
            Class cls2 = f19376b;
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

    public static boolean t(long j10, Object obj) {
        return f19377c.g(j10, obj);
    }

    public static int u(Class cls) {
        if (f19379e) {
            return f19377c.f19359a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
