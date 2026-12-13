package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class i0 extends j0 {
    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean c(Object obj, long j9) {
        return this.f8966a.getBoolean(obj, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final double d(Object obj, long j9) {
        return this.f8966a.getDouble(obj, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final float e(Object obj, long j9) {
        return this.f8966a.getFloat(obj, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void j(Object obj, long j9, boolean z8) {
        this.f8966a.putBoolean(obj, j9, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void k(Object obj, long j9, byte b9) {
        this.f8966a.putByte(obj, j9, b9);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void l(Object obj, long j9, double d4) {
        this.f8966a.putDouble(obj, j9, d4);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void m(Object obj, long j9, float f9) {
        this.f8966a.putFloat(obj, j9, f9);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean q() {
        if (!super.q()) {
            return false;
        }
        try {
            Class<?> cls = this.f8966a.getClass();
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
            k0.a(th);
            return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean r() {
        Unsafe unsafe = this.f8966a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (k0.g() != null) {
                    try {
                        Class<?> cls3 = this.f8966a.getClass();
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
                        k0.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                k0.a(th2);
            }
        }
        return false;
    }
}
