package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class n0 extends o0 {
    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final boolean c(Object obj, long j9) {
        return this.f10897a.getBoolean(obj, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final byte d(Object obj, long j9) {
        return this.f10897a.getByte(obj, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final double e(Object obj, long j9) {
        return this.f10897a.getDouble(obj, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final float f(Object obj, long j9) {
        return this.f10897a.getFloat(obj, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final void k(Object obj, long j9, boolean z8) {
        this.f10897a.putBoolean(obj, j9, z8);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final void l(Object obj, long j9, byte b9) {
        this.f10897a.putByte(obj, j9, b9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final void m(Object obj, long j9, double d4) {
        this.f10897a.putDouble(obj, j9, d4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final void n(Object obj, long j9, float f9) {
        this.f10897a.putFloat(obj, j9, f9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final boolean r() {
        if (!super.r()) {
            return false;
        }
        try {
            Class<?> cls = this.f10897a.getClass();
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
            p0.a(th);
            return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public final boolean s() {
        Unsafe unsafe = this.f10897a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (p0.e() != null) {
                    try {
                        Class<?> cls3 = this.f10897a.getClass();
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
                        p0.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                p0.a(th2);
            }
        }
        return false;
    }
}
