package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f8966a;

    public j0(Unsafe unsafe) {
        this.f8966a = unsafe;
    }

    public final int a(Class cls) {
        return this.f8966a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f8966a.arrayIndexScale(cls);
    }

    public abstract boolean c(Object obj, long j9);

    public abstract double d(Object obj, long j9);

    public abstract float e(Object obj, long j9);

    public final int f(Object obj, long j9) {
        return this.f8966a.getInt(obj, j9);
    }

    public final long g(Object obj, long j9) {
        return this.f8966a.getLong(obj, j9);
    }

    public final Object h(Object obj, long j9) {
        return this.f8966a.getObject(obj, j9);
    }

    public final long i(Field field) {
        return this.f8966a.objectFieldOffset(field);
    }

    public abstract void j(Object obj, long j9, boolean z8);

    public abstract void k(Object obj, long j9, byte b9);

    public abstract void l(Object obj, long j9, double d4);

    public abstract void m(Object obj, long j9, float f9);

    public final void n(long j9, Object obj, int i9) {
        this.f8966a.putInt(obj, j9, i9);
    }

    public final void o(Object obj, long j9, long j10) {
        this.f8966a.putLong(obj, j9, j10);
    }

    public final void p(Object obj, long j9, Object obj2) {
        this.f8966a.putObject(obj, j9, obj2);
    }

    public boolean q() {
        Unsafe unsafe = this.f8966a;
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
            k0.a(th);
            return false;
        }
    }

    public abstract boolean r();
}
