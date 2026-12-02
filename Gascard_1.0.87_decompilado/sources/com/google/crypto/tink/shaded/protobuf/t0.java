package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f7065a;

    public t0(Unsafe unsafe) {
        this.f7065a = unsafe;
    }

    public final int a(Class cls) {
        return this.f7065a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f7065a.arrayIndexScale(cls);
    }

    public abstract boolean c(long j, Object obj);

    public abstract byte d(long j, Object obj);

    public abstract double e(long j, Object obj);

    public abstract float f(long j, Object obj);

    public final int g(long j, Object obj) {
        return this.f7065a.getInt(obj, j);
    }

    public final long h(long j, Object obj) {
        return this.f7065a.getLong(obj, j);
    }

    public final Object i(long j, Object obj) {
        return this.f7065a.getObject(obj, j);
    }

    public final long j(Field field) {
        return this.f7065a.objectFieldOffset(field);
    }

    public abstract void k(Object obj, long j, boolean z3);

    public abstract void l(Object obj, long j, byte b6);

    public abstract void m(Object obj, long j, double d6);

    public abstract void n(Object obj, long j, float f2);

    public final void o(int i6, long j, Object obj) {
        this.f7065a.putInt(obj, j, i6);
    }

    public final void p(Object obj, long j, long j6) {
        this.f7065a.putLong(obj, j, j6);
    }

    public final void q(long j, Object obj, Object obj2) {
        this.f7065a.putObject(obj, j, obj2);
    }

    public boolean r() {
        Unsafe unsafe = this.f7065a;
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
            u0.a(th);
            return false;
        }
    }

    public abstract boolean s();
}
