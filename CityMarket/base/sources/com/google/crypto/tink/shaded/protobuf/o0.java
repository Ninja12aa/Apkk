package com.google.crypto.tink.shaded.protobuf;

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
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f21361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f21362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f21363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f21364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f21365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f21366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f21367g;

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

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final boolean c(long j10, Object obj) {
            if (o0.f21367g) {
                return o0.h(j10, obj) != 0;
            }
            return o0.i(j10, obj) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final byte d(long j10, Object obj) {
            return o0.f21367g ? o0.h(j10, obj) : o0.i(j10, obj);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void k(Object obj, long j10, boolean z10) {
            if (o0.f21367g) {
                o0.m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                o0.n(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void l(Object obj, long j10, byte b10) {
            if (o0.f21367g) {
                o0.m(obj, j10, b10);
            } else {
                o0.n(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void m(Object obj, long j10, double d10) {
            p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void n(Object obj, long j10, float f10) {
            o(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final boolean c(long j10, Object obj) {
            if (o0.f21367g) {
                return o0.h(j10, obj) != 0;
            }
            return o0.i(j10, obj) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final byte d(long j10, Object obj) {
            return o0.f21367g ? o0.h(j10, obj) : o0.i(j10, obj);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void k(Object obj, long j10, boolean z10) {
            if (o0.f21367g) {
                o0.m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                o0.n(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void l(Object obj, long j10, byte b10) {
            if (o0.f21367g) {
                o0.m(obj, j10, b10);
            } else {
                o0.n(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void m(Object obj, long j10, double d10) {
            p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void n(Object obj, long j10, float f10) {
            o(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final boolean c(long j10, Object obj) {
            return this.f21368a.getBoolean(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final byte d(long j10, Object obj) {
            return this.f21368a.getByte(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final double e(long j10, Object obj) {
            return this.f21368a.getDouble(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final float f(long j10, Object obj) {
            return this.f21368a.getFloat(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void k(Object obj, long j10, boolean z10) {
            this.f21368a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void l(Object obj, long j10, byte b10) {
            this.f21368a.putByte(obj, j10, b10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void m(Object obj, long j10, double d10) {
            this.f21368a.putDouble(obj, j10, d10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final void n(Object obj, long j10, float f10) {
            this.f21368a.putFloat(obj, j10, f10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f21368a.getClass();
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
                o0.a(th);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public final boolean s() {
            if (!super.s()) {
                return false;
            }
            try {
                Class<?> cls = this.f21368a.getClass();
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
                o0.a(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Unsafe f21368a;

        public e(Unsafe unsafe) {
            this.f21368a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f21368a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f21368a.arrayIndexScale(cls);
        }

        public abstract boolean c(long j10, Object obj);

        public abstract byte d(long j10, Object obj);

        public abstract double e(long j10, Object obj);

        public abstract float f(long j10, Object obj);

        public final int g(long j10, Object obj) {
            return this.f21368a.getInt(obj, j10);
        }

        public final long h(long j10, Object obj) {
            return this.f21368a.getLong(obj, j10);
        }

        public final Object i(long j10, Object obj) {
            return this.f21368a.getObject(obj, j10);
        }

        public final long j(Field field) {
            return this.f21368a.objectFieldOffset(field);
        }

        public abstract void k(Object obj, long j10, boolean z10);

        public abstract void l(Object obj, long j10, byte b10);

        public abstract void m(Object obj, long j10, double d10);

        public abstract void n(Object obj, long j10, float f10);

        public final void o(int i10, long j10, Object obj) {
            this.f21368a.putInt(obj, j10, i10);
        }

        public final void p(Object obj, long j10, long j11) {
            this.f21368a.putLong(obj, j10, j11);
        }

        public final void q(long j10, Object obj, Object obj2) {
            this.f21368a.putObject(obj, j10, obj2);
        }

        public boolean r() {
            Unsafe unsafe = this.f21368a;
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
                o0.a(th);
                return false;
            }
        }

        public boolean s() {
            Unsafe unsafe = this.f21368a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return o0.e() != null;
            } catch (Throwable th) {
                o0.a(th);
                return false;
            }
        }
    }

    static {
        Unsafe unsafeJ = j();
        f21361a = unsafeJ;
        f21362b = C2411d.f21265a;
        boolean zF = f(Long.TYPE);
        boolean zF2 = f(Integer.TYPE);
        e dVar = null;
        if (unsafeJ != null) {
            if (!C2411d.a()) {
                dVar = new d(unsafeJ);
            } else if (zF) {
                dVar = new c(unsafeJ);
            } else if (zF2) {
                dVar = new b(unsafeJ);
            }
        }
        f21363c = dVar;
        f21364d = dVar == null ? false : dVar.s();
        f21365e = dVar == null ? false : dVar.r();
        f21366f = c(byte[].class);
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
        Field fieldE = e();
        if (fieldE != null && dVar != null) {
            dVar.j(fieldE);
        }
        f21367g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private o0() {
    }

    public static void a(Throwable th) {
        Logger.getLogger(o0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th)));
    }

    public static <T> T b(Class<T> cls) {
        try {
            return (T) f21361a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int c(Class<?> cls) {
        if (f21365e) {
            return f21363c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f21365e) {
            f21363c.b(cls);
        }
    }

    public static Field e() {
        Field declaredField;
        Field declaredField2;
        if (C2411d.a()) {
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

    public static boolean f(Class<?> cls) {
        if (!C2411d.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f21362b;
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

    public static byte g(byte[] bArr, long j10) {
        return f21363c.d(f21366f + j10, bArr);
    }

    public static byte h(long j10, Object obj) {
        return (byte) ((f21363c.g((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & C2606t1.f25309c);
    }

    public static byte i(long j10, Object obj) {
        return (byte) ((f21363c.g((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & C2606t1.f25309c);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(Object obj, long j10, boolean z10) {
        f21363c.k(obj, j10, z10);
    }

    public static void l(byte[] bArr, byte b10, long j10) {
        f21363c.l(bArr, f21366f + j10, b10);
    }

    public static void m(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iG = f21363c.g(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        q(((255 & b10) << i10) | (iG & (~(C2606t1.f25309c << i10))), j11, obj);
    }

    public static void n(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        q(((255 & b10) << i10) | (f21363c.g(j11, obj) & (~(C2606t1.f25309c << i10))), j11, obj);
    }

    public static void o(Object obj, long j10, double d10) {
        f21363c.m(obj, j10, d10);
    }

    public static void p(Object obj, long j10, float f10) {
        f21363c.n(obj, j10, f10);
    }

    public static void q(int i10, long j10, Object obj) {
        f21363c.o(i10, j10, obj);
    }

    public static void r(Object obj, long j10, long j11) {
        f21363c.p(obj, j10, j11);
    }

    public static void s(long j10, Object obj, Object obj2) {
        f21363c.q(j10, obj, obj2);
    }
}
