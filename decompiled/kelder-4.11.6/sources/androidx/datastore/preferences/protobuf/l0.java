package androidx.datastore.preferences.protobuf;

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
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f5758a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f5759b;

    /* renamed from: c, reason: collision with root package name */
    public static final k0 f5760c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f5761d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f5762e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f5763f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f5764g;

    static {
        Unsafe i5 = i();
        f5758a = i5;
        f5759b = AbstractC0620c.f5714a;
        boolean h6 = h(Long.TYPE);
        boolean h7 = h(Integer.TYPE);
        k0 k0Var = null;
        if (i5 != null) {
            if (!AbstractC0620c.a()) {
                k0Var = new j0(i5);
            } else if (h6) {
                k0Var = new i0(i5, 1);
            } else if (h7) {
                k0Var = new i0(i5, 0);
            }
        }
        f5760c = k0Var;
        f5761d = k0Var == null ? false : k0Var.r();
        f5762e = k0Var == null ? false : k0Var.q();
        f5763f = e(byte[].class);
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
        if (g2 != null && k0Var != null) {
            k0Var.i(g2);
        }
        f5764g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(l0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static boolean b(long j, Object obj) {
        return ((byte) ((f5760c.f((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & Constants.MAX_HOST_LENGTH)) != 0;
    }

    public static boolean c(long j, Object obj) {
        return ((byte) ((f5760c.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & Constants.MAX_HOST_LENGTH)) != 0;
    }

    public static Object d(Class cls) {
        try {
            return f5758a.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    public static int e(Class cls) {
        if (f5762e) {
            return f5760c.a(cls);
        }
        return -1;
    }

    public static void f(Class cls) {
        if (f5762e) {
            f5760c.b(cls);
        }
    }

    public static Field g() {
        Field field;
        Field field2;
        if (AbstractC0620c.a()) {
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

    public static boolean h(Class cls) {
        if (!AbstractC0620c.a()) {
            return false;
        }
        try {
            Class cls2 = f5759b;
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
            return (Unsafe) AccessController.doPrivileged(new h0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, long j, byte b2) {
        f5760c.k(bArr, f5763f + j, b2);
    }

    public static void k(Object obj, long j, byte b2) {
        long j6 = (-4) & j;
        int f6 = f5760c.f(j6, obj);
        int i5 = ((~((int) j)) & 3) << 3;
        m(obj, j6, ((255 & b2) << i5) | (f6 & (~(Constants.MAX_HOST_LENGTH << i5))));
    }

    public static void l(Object obj, long j, byte b2) {
        long j6 = (-4) & j;
        int i5 = (((int) j) & 3) << 3;
        m(obj, j6, ((255 & b2) << i5) | (f5760c.f(j6, obj) & (~(Constants.MAX_HOST_LENGTH << i5))));
    }

    public static void m(Object obj, long j, int i5) {
        f5760c.n(obj, j, i5);
    }

    public static void n(Object obj, long j, long j6) {
        f5760c.o(obj, j, j6);
    }

    public static void o(long j, Object obj, Object obj2) {
        f5760c.p(j, obj, obj2);
    }
}
