package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class P0 extends Q0 {
    @Override // com.google.protobuf.Q0
    public final void c(long j, long j6, byte[] bArr) {
        this.f8289a.copyMemory((Object) null, j, bArr, R0.f8295f, j6);
    }

    @Override // com.google.protobuf.Q0
    public final boolean d(long j, Object obj) {
        return this.f8289a.getBoolean(obj, j);
    }

    @Override // com.google.protobuf.Q0
    public final byte e(long j) {
        return this.f8289a.getByte(j);
    }

    @Override // com.google.protobuf.Q0
    public final byte f(long j, Object obj) {
        return this.f8289a.getByte(obj, j);
    }

    @Override // com.google.protobuf.Q0
    public final double g(long j, Object obj) {
        return this.f8289a.getDouble(obj, j);
    }

    @Override // com.google.protobuf.Q0
    public final float h(long j, Object obj) {
        return this.f8289a.getFloat(obj, j);
    }

    @Override // com.google.protobuf.Q0
    public final void m(Object obj, long j, boolean z2) {
        this.f8289a.putBoolean(obj, j, z2);
    }

    @Override // com.google.protobuf.Q0
    public final void n(Object obj, long j, byte b2) {
        this.f8289a.putByte(obj, j, b2);
    }

    @Override // com.google.protobuf.Q0
    public final void o(Object obj, long j, double d4) {
        this.f8289a.putDouble(obj, j, d4);
    }

    @Override // com.google.protobuf.Q0
    public final void p(Object obj, long j, float f6) {
        this.f8289a.putFloat(obj, j, f6);
    }

    @Override // com.google.protobuf.Q0
    public final boolean t() {
        if (!super.t()) {
            return false;
        }
        try {
            Class<?> cls = this.f8289a.getClass();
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
            R0.a(th);
            return false;
        }
    }

    @Override // com.google.protobuf.Q0
    public final boolean u() {
        Unsafe unsafe = this.f8289a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (R0.e() != null) {
                    try {
                        Class<?> cls3 = this.f8289a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        R0.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                R0.a(th2);
            }
        }
        return false;
    }
}
