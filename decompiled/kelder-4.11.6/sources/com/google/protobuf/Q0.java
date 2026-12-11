package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f8289a;

    public Q0(Unsafe unsafe) {
        this.f8289a = unsafe;
    }

    public final int a(Class cls) {
        return this.f8289a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f8289a.arrayIndexScale(cls);
    }

    public abstract void c(long j, long j6, byte[] bArr);

    public abstract boolean d(long j, Object obj);

    public abstract byte e(long j);

    public abstract byte f(long j, Object obj);

    public abstract double g(long j, Object obj);

    public abstract float h(long j, Object obj);

    public final int i(long j, Object obj) {
        return this.f8289a.getInt(obj, j);
    }

    public final long j(long j, Object obj) {
        return this.f8289a.getLong(obj, j);
    }

    public final Object k(long j, Object obj) {
        return this.f8289a.getObject(obj, j);
    }

    public final long l(Field field) {
        return this.f8289a.objectFieldOffset(field);
    }

    public abstract void m(Object obj, long j, boolean z2);

    public abstract void n(Object obj, long j, byte b2);

    public abstract void o(Object obj, long j, double d4);

    public abstract void p(Object obj, long j, float f6);

    public final void q(Object obj, long j, int i5) {
        this.f8289a.putInt(obj, j, i5);
    }

    public final void r(Object obj, long j, long j6) {
        this.f8289a.putLong(obj, j, j6);
    }

    public final void s(long j, Object obj, Object obj2) {
        this.f8289a.putObject(obj, j, obj2);
    }

    public boolean t() {
        Unsafe unsafe = this.f8289a;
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
            R0.a(th);
            return false;
        }
    }

    public abstract boolean u();
}
