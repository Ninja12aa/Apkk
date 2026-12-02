package androidx.datastore.preferences.protobuf;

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
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f5953a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f5954b;

    /* renamed from: c, reason: collision with root package name */
    public static final o0 f5955c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f5956d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f5957e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f5958f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f5959g;

    static {
        boolean r6;
        boolean q6;
        Unsafe i6 = i();
        f5953a = i6;
        f5954b = AbstractC0680c.f5884a;
        boolean h6 = h(Long.TYPE);
        boolean h7 = h(Integer.TYPE);
        o0 o0Var = null;
        if (i6 != null) {
            if (AbstractC0680c.a()) {
                if (h6) {
                    o0Var = new m0(i6, 1);
                } else if (h7) {
                    o0Var = new m0(i6, 0);
                }
            } else {
                o0Var = new o0(i6);
            }
        }
        f5955c = o0Var;
        boolean z3 = false;
        if (o0Var == null) {
            r6 = false;
        } else {
            r6 = o0Var.r();
        }
        f5956d = r6;
        if (o0Var == null) {
            q6 = false;
        } else {
            q6 = o0Var.q();
        }
        f5957e = q6;
        f5958f = e(byte[].class);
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
        Field g6 = g();
        if (g6 != null && o0Var != null) {
            o0Var.i(g6);
        }
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z3 = true;
        }
        f5959g = z3;
    }

    public static void a(Throwable th) {
        Logger.getLogger(p0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static boolean b(long j, Object obj) {
        if (((byte) ((f5955c.f((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static boolean c(long j, Object obj) {
        if (((byte) ((f5955c.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static Object d(Class cls) {
        try {
            return f5953a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    public static int e(Class cls) {
        if (f5957e) {
            return f5955c.a(cls);
        }
        return -1;
    }

    public static void f(Class cls) {
        if (f5957e) {
            f5955c.b(cls);
        }
    }

    public static Field g() {
        Field field;
        Field field2;
        if (AbstractC0680c.a()) {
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
        if (!AbstractC0680c.a()) {
            return false;
        }
        try {
            Class cls2 = f5954b;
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

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, long j, byte b6) {
        f5955c.k(bArr, f5958f + j, b6);
    }

    public static void k(Object obj, long j, byte b6) {
        long j6 = (-4) & j;
        int f2 = f5955c.f(j6, obj);
        int i6 = ((~((int) j)) & 3) << 3;
        m(((255 & b6) << i6) | (f2 & (~(255 << i6))), j6, obj);
    }

    public static void l(Object obj, long j, byte b6) {
        long j6 = (-4) & j;
        int i6 = (((int) j) & 3) << 3;
        m(((255 & b6) << i6) | (f5955c.f(j6, obj) & (~(255 << i6))), j6, obj);
    }

    public static void m(int i6, long j, Object obj) {
        f5955c.n(i6, j, obj);
    }

    public static void n(Object obj, long j, long j6) {
        f5955c.o(obj, j, j6);
    }

    public static void o(long j, Object obj, Object obj2) {
        f5955c.p(j, obj, obj2);
    }
}
