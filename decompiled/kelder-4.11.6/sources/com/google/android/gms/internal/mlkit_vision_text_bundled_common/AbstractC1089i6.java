package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.perf.util.Constants;
import java.security.AccessController;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.i6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1089i6 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f7886a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f7887b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC1081h6 f7888c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f7889d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f7890e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f7891f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f7892g;

    /* JADX WARN: Can't wrap try/catch for region: R(21:0|1|(18:(1:65)(1:(1:67))|4|(7:43|44|45|46|47|(4:51|52|(1:54)|57)|(14:50|8|(14:36|37|38|39|11|12|13|(3:26|27|(6:31|(1:19)|20|(1:22)|23|24))|15|(2:17|19)|20|(0)|23|24)|10|11|12|13|(0)|15|(0)|20|(0)|23|24))|6|7|8|(0)|10|11|12|13|(0)|15|(0)|20|(0)|23|24)|3|4|(0)|6|7|8|(0)|10|11|12|13|(0)|15|(0)|20|(0)|23|24) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0157, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0078, code lost:
    
        if (r0.getType() == r2) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0050  */
    static {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1089i6.<clinit>():void");
    }

    public static void a(Class cls) {
        if (f7890e) {
            f7888c.f7883a.arrayIndexScale(cls);
        }
    }

    public static void b(Object obj, long j, byte b2) {
        AbstractC1081h6 abstractC1081h6 = f7888c;
        long j6 = (-4) & j;
        int i5 = abstractC1081h6.f7883a.getInt(obj, j6);
        int i6 = ((~((int) j)) & 3) << 3;
        abstractC1081h6.f7883a.putInt(obj, j6, ((255 & b2) << i6) | (i5 & (~(Constants.MAX_HOST_LENGTH << i6))));
    }

    public static void c(Object obj, long j, byte b2) {
        AbstractC1081h6 abstractC1081h6 = f7888c;
        long j6 = (-4) & j;
        int i5 = (((int) j) & 3) << 3;
        abstractC1081h6.f7883a.putInt(obj, j6, ((255 & b2) << i5) | (abstractC1081h6.f7883a.getInt(obj, j6) & (~(Constants.MAX_HOST_LENGTH << i5))));
    }

    public static int d(long j, Object obj) {
        return f7888c.f7883a.getInt(obj, j);
    }

    public static long e(long j, Object obj) {
        return f7888c.f7883a.getLong(obj, j);
    }

    public static Object f(Class cls) {
        try {
            return f7886a.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    public static Object g(long j, Object obj) {
        return f7888c.f7883a.getObject(obj, j);
    }

    public static Unsafe h() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1057e6());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void i(Object obj, long j, int i5) {
        f7888c.f7883a.putInt(obj, j, i5);
    }

    public static void j(Object obj, long j, long j6) {
        f7888c.f7883a.putLong(obj, j, j6);
    }

    public static void k(long j, Object obj, Object obj2) {
        f7888c.f7883a.putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean l(long j, Object obj) {
        return ((byte) ((f7888c.f7883a.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & Constants.MAX_HOST_LENGTH)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean m(long j, Object obj) {
        return ((byte) ((f7888c.f7883a.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & Constants.MAX_HOST_LENGTH)) != 0;
    }

    public static boolean n(Class cls) {
        int i5 = AbstractC1048d5.f7856a;
        try {
            Class cls2 = f7887b;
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

    public static int o(Class cls) {
        if (f7890e) {
            return f7888c.f7883a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
