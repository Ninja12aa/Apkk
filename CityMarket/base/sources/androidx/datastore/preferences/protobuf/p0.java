package androidx.datastore.preferences.protobuf;

import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f14795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f14796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f14797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f14798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f14799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f14800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f14801g;

    /* JADX INFO: compiled from: UnsafeUtil.java */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        public static Unsafe a() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }

        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ Unsafe run() {
            return a();
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            return p0.f14801g ? p0.b(j10, obj) : p0.c(j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final double d(long j10, Object obj) {
            return Double.longBitsToDouble(g(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final float e(long j10, Object obj) {
            return Float.intBitsToFloat(f(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void j(Object obj, long j10, boolean z10) {
            if (p0.f14801g) {
                p0.k(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                p0.l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void k(Object obj, long j10, byte b10) {
            if (p0.f14801g) {
                p0.k(obj, j10, b10);
            } else {
                p0.l(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void l(Object obj, long j10, double d10) {
            o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void m(Object obj, long j10, float f10) {
            n(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final boolean r() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            return p0.f14801g ? p0.b(j10, obj) : p0.c(j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final double d(long j10, Object obj) {
            return Double.longBitsToDouble(g(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final float e(long j10, Object obj) {
            return Float.intBitsToFloat(f(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void j(Object obj, long j10, boolean z10) {
            if (p0.f14801g) {
                p0.k(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                p0.l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void k(Object obj, long j10, byte b10) {
            if (p0.f14801g) {
                p0.k(obj, j10, b10);
            } else {
                p0.l(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void l(Object obj, long j10, double d10) {
            o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void m(Object obj, long j10, float f10) {
            n(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final boolean r() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            return this.f14802a.getBoolean(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final double d(long j10, Object obj) {
            return this.f14802a.getDouble(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final float e(long j10, Object obj) {
            return this.f14802a.getFloat(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void j(Object obj, long j10, boolean z10) {
            this.f14802a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void k(Object obj, long j10, byte b10) {
            this.f14802a.putByte(obj, j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void l(Object obj, long j10, double d10) {
            this.f14802a.putDouble(obj, j10, d10);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final void m(Object obj, long j10, float f10) {
            this.f14802a.putFloat(obj, j10, f10);
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final boolean q() {
            if (!super.q()) {
                return false;
            }
            try {
                Class<?> cls = this.f14802a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                p0.a(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.p0.e
        public final boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f14802a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                p0.a(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Unsafe f14802a;

        public e(Unsafe unsafe) {
            this.f14802a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f14802a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f14802a.arrayIndexScale(cls);
        }

        public abstract boolean c(long j10, Object obj);

        public abstract double d(long j10, Object obj);

        public abstract float e(long j10, Object obj);

        public final int f(long j10, Object obj) {
            return this.f14802a.getInt(obj, j10);
        }

        public final long g(long j10, Object obj) {
            return this.f14802a.getLong(obj, j10);
        }

        public final Object h(long j10, Object obj) {
            return this.f14802a.getObject(obj, j10);
        }

        public final long i(Field field) {
            return this.f14802a.objectFieldOffset(field);
        }

        public abstract void j(Object obj, long j10, boolean z10);

        public abstract void k(Object obj, long j10, byte b10);

        public abstract void l(Object obj, long j10, double d10);

        public abstract void m(Object obj, long j10, float f10);

        public final void n(int i10, long j10, Object obj) {
            this.f14802a.putInt(obj, j10, i10);
        }

        public final void o(Object obj, long j10, long j11) {
            this.f14802a.putLong(obj, j10, j11);
        }

        public final void p(long j10, Object obj, Object obj2) {
            this.f14802a.putObject(obj, j10, obj2);
        }

        public boolean q() {
            Unsafe unsafe = this.f14802a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                p0.a(th);
                return false;
            }
        }

        public boolean r() {
            Unsafe unsafe = this.f14802a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return p0.g() != null;
            } catch (Throwable th) {
                p0.a(th);
                return false;
            }
        }
    }

    static {
        Unsafe unsafeI = i();
        f14795a = unsafeI;
        f14796b = C1442d.f14699a;
        boolean zH = h(Long.TYPE);
        boolean zH2 = h(Integer.TYPE);
        e dVar = null;
        if (unsafeI != null) {
            if (!C1442d.a()) {
                dVar = new d(unsafeI);
            } else if (zH) {
                dVar = new c(unsafeI);
            } else if (zH2) {
                dVar = new b(unsafeI);
            }
        }
        f14797c = dVar;
        f14798d = dVar == null ? false : dVar.r();
        f14799e = dVar == null ? false : dVar.q();
        f14800f = e(byte[].class);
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
        Field fieldG = g();
        if (fieldG != null && dVar != null) {
            dVar.i(fieldG);
        }
        f14801g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private p0() {
    }

    public static void a(Throwable th) {
        Logger.getLogger(p0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static boolean b(long j10, Object obj) {
        return ((byte) ((f14797c.f((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & C2606t1.f25309c)) != 0;
    }

    public static boolean c(long j10, Object obj) {
        return ((byte) ((f14797c.f((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & C2606t1.f25309c)) != 0;
    }

    public static <T> T d(Class<T> cls) {
        try {
            return (T) f14795a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int e(Class<?> cls) {
        if (f14799e) {
            return f14797c.a(cls);
        }
        return -1;
    }

    public static void f(Class cls) {
        if (f14799e) {
            f14797c.b(cls);
        }
    }

    public static Field g() {
        Field declaredField;
        Field declaredField2;
        if (C1442d.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean h(Class<?> cls) {
        if (!C1442d.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f14796b;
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
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, byte b10, long j10) {
        f14797c.k(bArr, f14800f + j10, b10);
    }

    public static void k(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iF = f14797c.f(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        m(((255 & b10) << i10) | (iF & (~(C2606t1.f25309c << i10))), j11, obj);
    }

    public static void l(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m(((255 & b10) << i10) | (f14797c.f(j11, obj) & (~(C2606t1.f25309c << i10))), j11, obj);
    }

    public static void m(int i10, long j10, Object obj) {
        f14797c.n(i10, j10, obj);
    }

    public static void n(Object obj, long j10, long j11) {
        f14797c.o(obj, j10, j11);
    }

    public static void o(long j10, Object obj, Object obj2) {
        f14797c.p(j10, obj, obj2);
    }
}
