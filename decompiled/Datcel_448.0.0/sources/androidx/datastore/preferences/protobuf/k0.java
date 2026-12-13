package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f8975a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f8976b;

    /* renamed from: c, reason: collision with root package name */
    public static final j0 f8977c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f8978d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f8979e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f8980f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f8981g;

    static {
        Unsafe i9 = i();
        f8975a = i9;
        f8976b = AbstractC0367c.f8937a;
        boolean h9 = h(Long.TYPE);
        boolean h10 = h(Integer.TYPE);
        j0 j0Var = null;
        if (i9 != null) {
            if (!AbstractC0367c.a()) {
                j0Var = new i0(i9);
            } else if (h9) {
                j0Var = new h0(i9, 1);
            } else if (h10) {
                j0Var = new h0(i9, 0);
            }
        }
        f8977c = j0Var;
        f8978d = j0Var == null ? false : j0Var.r();
        f8979e = j0Var == null ? false : j0Var.q();
        f8980f = e(byte[].class);
        e(boolean[].class);
        f(boolean[].class);
        e(int[].class);
        f(int[].class);
        e(long[].class);
        f(long[].class);
        e(float[].class);
        f(float[].class);
        e(double[].class);
        f(double[].class);
        e(Object[].class);
        f(Object[].class);
        Field g2 = g();
        if (g2 != null && j0Var != null) {
            j0Var.i(g2);
        }
        f8981g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(k0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static boolean b(Object obj, long j9) {
        return ((byte) ((f8977c.f(obj, (-4) & j9) >>> ((int) (((~j9) & 3) << 3))) & 255)) != 0;
    }

    public static boolean c(Object obj, long j9) {
        return ((byte) ((f8977c.f(obj, (-4) & j9) >>> ((int) ((j9 & 3) << 3))) & 255)) != 0;
    }

    public static Object d(Class cls) {
        try {
            return f8975a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    public static int e(Class cls) {
        if (f8979e) {
            return f8977c.a(cls);
        }
        return -1;
    }

    public static void f(Class cls) {
        if (f8979e) {
            f8977c.b(cls);
        }
    }

    public static Field g() {
        Field field;
        Field field2;
        if (AbstractC0367c.a()) {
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

    public static boolean h(Class cls) {
        if (!AbstractC0367c.a()) {
            return false;
        }
        try {
            Class cls2 = f8976b;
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

    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new g0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, long j9, byte b9) {
        f8977c.k(bArr, f8980f + j9, b9);
    }

    public static void k(Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int f9 = f8977c.f(obj, j10);
        int i9 = ((~((int) j9)) & 3) << 3;
        m(j10, obj, ((255 & b9) << i9) | (f9 & (~(255 << i9))));
    }

    public static void l(Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int i9 = (((int) j9) & 3) << 3;
        m(j10, obj, ((255 & b9) << i9) | (f8977c.f(obj, j10) & (~(255 << i9))));
    }

    public static void m(long j9, Object obj, int i9) {
        f8977c.n(j9, obj, i9);
    }

    public static void n(Object obj, long j9, long j10) {
        f8977c.o(obj, j9, j10);
    }

    public static void o(Object obj, long j9, Object obj2) {
        f8977c.p(obj, j9, obj2);
    }
}
