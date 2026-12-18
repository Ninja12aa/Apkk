package j$.sun.misc;

import j$.util.concurrent.l;
import j$.util.concurrent.q;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f12112b;

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f12113a;

    static {
        Field g6 = g();
        g6.setAccessible(true);
        try {
            f12112b = new a((Unsafe) g6.get(null));
        } catch (IllegalAccessException e6) {
            throw new AssertionError("Couldn't get the Unsafe", e6);
        }
    }

    public a(Unsafe unsafe) {
        this.f12113a = unsafe;
    }

    public static Field g() {
        try {
            return Unsafe.class.getDeclaredField("theUnsafe");
        } catch (NoSuchFieldException e6) {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && Unsafe.class.isAssignableFrom(field.getType())) {
                    return field;
                }
            }
            throw new AssertionError("Couldn't find the Unsafe", e6);
        }
    }

    public final int e(q qVar, long j6) {
        while (true) {
            int intVolatile = this.f12113a.getIntVolatile(qVar, j6);
            q qVar2 = qVar;
            long j7 = j6;
            if (this.f12113a.compareAndSwapInt(qVar2, j7, intVolatile, intVolatile - 4)) {
                return intVolatile;
            }
            qVar = qVar2;
            j6 = j7;
        }
    }

    public final long i(Field field) {
        return this.f12113a.objectFieldOffset(field);
    }

    public final long h(Class cls, String str) {
        try {
            return i(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e6) {
            throw new AssertionError("Cannot find field:", e6);
        }
    }

    public final int a(Class cls) {
        return this.f12113a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f12113a.arrayIndexScale(cls);
    }

    public final Object f(Object obj, long j6) {
        return this.f12113a.getObjectVolatile(obj, j6);
    }

    public final void j(Object obj, long j6, l lVar) {
        this.f12113a.putObjectVolatile(obj, j6, lVar);
    }

    public final boolean c(Object obj, long j6, int i6, int i7) {
        return this.f12113a.compareAndSwapInt(obj, j6, i6, i7);
    }

    public final boolean d(Object obj, long j6, long j7, long j8) {
        return this.f12113a.compareAndSwapLong(obj, j6, j7, j8);
    }
}
