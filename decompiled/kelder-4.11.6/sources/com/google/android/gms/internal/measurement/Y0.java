package com.google.android.gms.internal.measurement;

import com.google.firebase.perf.util.Constants;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class Y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f7200a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f7201b;

    /* renamed from: c, reason: collision with root package name */
    public static final X0 f7202c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f7203d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f7204e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f7205f;

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|1|(17:(1:60)(1:(1:62))|4|(6:6|7|8|9|10|(3:12|13|(1:15)))|58|23|(14:51|52|53|54|26|27|28|(3:41|42|(6:46|(1:34)|35|(1:37)|38|39))|30|(2:32|34)|35|(0)|38|39)|25|26|27|28|(0)|30|(0)|35|(0)|38|39)|3|4|(0)|58|23|(0)|25|26|27|28|(0)|30|(0)|35|(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0146, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0047  */
    static {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.Y0.<clinit>():void");
    }

    public static void a(Object obj, long j, byte b2) {
        Unsafe unsafe = (Unsafe) f7202c.f7183a;
        long j6 = (-4) & j;
        int i5 = unsafe.getInt(obj, j6);
        int i6 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j6, ((255 & b2) << i6) | (i5 & (~(Constants.MAX_HOST_LENGTH << i6))));
    }

    public static void b(Object obj, long j, byte b2) {
        Unsafe unsafe = (Unsafe) f7202c.f7183a;
        long j6 = (-4) & j;
        int i5 = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j6, ((255 & b2) << i5) | (unsafe.getInt(obj, j6) & (~(Constants.MAX_HOST_LENGTH << i5))));
    }

    public static Object c(Class cls) {
        try {
            return f7200a.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    public static int d(long j, Object obj) {
        return ((Unsafe) f7202c.f7183a).getInt(obj, j);
    }

    public static void e(Object obj, long j, int i5) {
        ((Unsafe) f7202c.f7183a).putInt(obj, j, i5);
    }

    public static long f(long j, Object obj) {
        return ((Unsafe) f7202c.f7183a).getLong(obj, j);
    }

    public static void g(Object obj, long j, long j6) {
        ((Unsafe) f7202c.f7183a).putLong(obj, j, j6);
    }

    public static Object h(long j, Object obj) {
        return ((Unsafe) f7202c.f7183a).getObject(obj, j);
    }

    public static void i(long j, Object obj, Object obj2) {
        ((Unsafe) f7202c.f7183a).putObject(obj, j, obj2);
    }

    public static void j(byte[] bArr, long j, byte b2) {
        f7202c.b(bArr, f7204e + j, b2);
    }

    public static Unsafe k() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new U0());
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
            Logger.getLogger(Y0.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static boolean l(Class cls) {
        int i5 = O.f7054a;
        try {
            Class cls2 = f7201b;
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

    public static /* synthetic */ boolean m(long j, Object obj) {
        return ((byte) ((((Unsafe) f7202c.f7183a).getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & Constants.MAX_HOST_LENGTH)) != 0;
    }

    public static /* synthetic */ boolean n(long j, Object obj) {
        return ((byte) ((((Unsafe) f7202c.f7183a).getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & Constants.MAX_HOST_LENGTH)) != 0;
    }

    public static int o(Class cls) {
        if (f7203d) {
            return ((Unsafe) f7202c.f7183a).arrayBaseOffset(cls);
        }
        return -1;
    }

    public static void p(Class cls) {
        if (f7203d) {
            ((Unsafe) f7202c.f7183a).arrayIndexScale(cls);
        }
    }
}
