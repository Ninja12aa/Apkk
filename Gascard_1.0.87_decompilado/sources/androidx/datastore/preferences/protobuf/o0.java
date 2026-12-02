package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f5950a;

    public o0(Unsafe unsafe) {
        this.f5950a = unsafe;
    }

    public final int a(Class cls) {
        return this.f5950a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f5950a.arrayIndexScale(cls);
    }

    public abstract boolean c(long j, Object obj);

    public abstract double d(long j, Object obj);

    public abstract float e(long j, Object obj);

    public final int f(long j, Object obj) {
        return this.f5950a.getInt(obj, j);
    }

    public final long g(long j, Object obj) {
        return this.f5950a.getLong(obj, j);
    }

    public final Object h(long j, Object obj) {
        return this.f5950a.getObject(obj, j);
    }

    public final long i(Field field) {
        return this.f5950a.objectFieldOffset(field);
    }

    public abstract void j(Object obj, long j, boolean z3);

    public abstract void k(Object obj, long j, byte b6);

    public abstract void l(Object obj, long j, double d6);

    public abstract void m(Object obj, long j, float f2);

    public final void n(int i6, long j, Object obj) {
        this.f5950a.putInt(obj, j, i6);
    }

    public final void o(Object obj, long j, long j6) {
        this.f5950a.putLong(obj, j, j6);
    }

    public final void p(long j, Object obj, Object obj2) {
        this.f5950a.putObject(obj, j, obj2);
    }

    public boolean q() {
        Unsafe unsafe = this.f5950a;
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

    public abstract boolean r();
}
