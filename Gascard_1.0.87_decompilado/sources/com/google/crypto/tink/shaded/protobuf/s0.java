package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s0 extends t0 {
    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final boolean c(long j, Object obj) {
        return this.f7065a.getBoolean(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final byte d(long j, Object obj) {
        return this.f7065a.getByte(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final double e(long j, Object obj) {
        return this.f7065a.getDouble(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final float f(long j, Object obj) {
        return this.f7065a.getFloat(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final void k(Object obj, long j, boolean z3) {
        this.f7065a.putBoolean(obj, j, z3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final void l(Object obj, long j, byte b6) {
        this.f7065a.putByte(obj, j, b6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final void m(Object obj, long j, double d6) {
        this.f7065a.putDouble(obj, j, d6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final void n(Object obj, long j, float f2) {
        this.f7065a.putFloat(obj, j, f2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final boolean r() {
        if (!super.r()) {
            return false;
        }
        try {
            Class<?> cls = this.f7065a.getClass();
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
            u0.a(th);
            return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final boolean s() {
        Unsafe unsafe = this.f7065a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (u0.e() != null) {
                    try {
                        Class<?> cls3 = this.f7065a.getClass();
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
                        u0.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                u0.a(th2);
            }
        }
        return false;
    }
}
