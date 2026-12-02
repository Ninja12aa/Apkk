package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n0 extends o0 {
    @Override // androidx.datastore.preferences.protobuf.o0
    public final boolean c(long j, Object obj) {
        return this.f5950a.getBoolean(obj, j);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final double d(long j, Object obj) {
        return this.f5950a.getDouble(obj, j);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final float e(long j, Object obj) {
        return this.f5950a.getFloat(obj, j);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void j(Object obj, long j, boolean z3) {
        this.f5950a.putBoolean(obj, j, z3);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void k(Object obj, long j, byte b6) {
        this.f5950a.putByte(obj, j, b6);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void l(Object obj, long j, double d6) {
        this.f5950a.putDouble(obj, j, d6);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void m(Object obj, long j, float f2) {
        this.f5950a.putFloat(obj, j, f2);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final boolean q() {
        if (!super.q()) {
            return false;
        }
        try {
            Class<?> cls = this.f5950a.getClass();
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

    @Override // androidx.datastore.preferences.protobuf.o0
    public final boolean r() {
        Unsafe unsafe = this.f5950a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (p0.g() != null) {
                    try {
                        Class<?> cls3 = this.f5950a.getClass();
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
