package j$.sun.misc;

import j$.util.concurrent.l;
import j$.util.concurrent.q;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f10493b;

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f10494a;

    static {
        Field g6 = g();
        g6.setAccessible(true);
        try {
            f10493b = new a((Unsafe) g6.get(null));
        } catch (IllegalAccessException e5) {
            throw new AssertionError("Couldn't get the Unsafe", e5);
        }
    }

    public a(Unsafe unsafe) {
        this.f10494a = unsafe;
    }

    public static Field g() {
        try {
            return Unsafe.class.getDeclaredField("theUnsafe");
        } catch (NoSuchFieldException e5) {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && Unsafe.class.isAssignableFrom(field.getType())) {
                    return field;
                }
            }
            throw new AssertionError("Couldn't find the Unsafe", e5);
        }
    }

    public final int e(q qVar, long j) {
        while (true) {
            int intVolatile = this.f10494a.getIntVolatile(qVar, j);
            q qVar2 = qVar;
            long j6 = j;
            if (this.f10494a.compareAndSwapInt(qVar2, j6, intVolatile, intVolatile - 4)) {
                return intVolatile;
            }
            qVar = qVar2;
            j = j6;
        }
    }

    public final long i(Field field) {
        return this.f10494a.objectFieldOffset(field);
    }

    public final long h(Class cls, String str) {
        try {
            return i(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e5) {
            throw new AssertionError("Cannot find field:", e5);
        }
    }

    public final int a(Class cls) {
        return this.f10494a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f10494a.arrayIndexScale(cls);
    }

    public final Object f(Object obj, long j) {
        return this.f10494a.getObjectVolatile(obj, j);
    }

    public final void j(Object obj, long j, l lVar) {
        this.f10494a.putObjectVolatile(obj, j, lVar);
    }

    public final boolean c(Object obj, long j, int i6, int i7) {
        return this.f10494a.compareAndSwapInt(obj, j, i6, i7);
    }

    public final boolean d(Object obj, long j, long j6, long j7) {
        return this.f10494a.compareAndSwapLong(obj, j, j6, j7);
    }
}
