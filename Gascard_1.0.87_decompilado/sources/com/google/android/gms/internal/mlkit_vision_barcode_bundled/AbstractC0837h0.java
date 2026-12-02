package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0837h0 extends J {
    private static final Map zzb = new ConcurrentHashMap();
    protected O0 zzc;
    private int zzd;

    public AbstractC0837h0() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = O0.f6758f;
    }

    public static AbstractC0837h0 e(Class cls) {
        Map map = zzb;
        AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) map.get(cls);
        if (abstractC0837h0 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0837h0 = (AbstractC0837h0) map.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (abstractC0837h0 == null) {
            AbstractC0837h0 abstractC0837h02 = (AbstractC0837h0) ((AbstractC0837h0) T0.g(cls)).m(6, null);
            if (abstractC0837h02 != null) {
                map.put(cls, abstractC0837h02);
                return abstractC0837h02;
            }
            throw new IllegalStateException();
        }
        return abstractC0837h0;
    }

    public static Object f(Method method, AbstractC0837h0 abstractC0837h0, Object... objArr) {
        try {
            return method.invoke(abstractC0837h0, objArr);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e5);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void h(Class cls, AbstractC0837h0 abstractC0837h0) {
        abstractC0837h0.g();
        zzb.put(cls, abstractC0837h0);
    }

    public static final boolean j(AbstractC0837h0 abstractC0837h0, boolean z3) {
        AbstractC0837h0 abstractC0837h02 = null;
        byte byteValue = ((Byte) abstractC0837h0.m(1, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean h6 = D0.f6711c.a(abstractC0837h0.getClass()).h(abstractC0837h0);
        if (z3) {
            if (true == h6) {
                abstractC0837h02 = abstractC0837h0;
            }
            abstractC0837h0.m(2, abstractC0837h02);
        }
        return h6;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0
    public final boolean a() {
        return j(this, true);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J
    public final int b(J0 j02) {
        if (k()) {
            int c6 = j02.c(this);
            if (c6 >= 0) {
                return c6;
            }
            throw new IllegalStateException(AbstractC0025m0.i(c6, "serialized size must be non-negative, was "));
        }
        int i6 = this.zzd & Integer.MAX_VALUE;
        if (i6 == Integer.MAX_VALUE) {
            int c7 = j02.c(this);
            if (c7 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | c7;
                return c7;
            }
            throw new IllegalStateException(AbstractC0025m0.i(c7, "serialized size must be non-negative, was "));
        }
        return i6;
    }

    public final int c() {
        if (k()) {
            int c6 = D0.f6711c.a(getClass()).c(this);
            if (c6 >= 0) {
                return c6;
            }
            throw new IllegalStateException(AbstractC0025m0.i(c6, "serialized size must be non-negative, was "));
        }
        int i6 = this.zzd & Integer.MAX_VALUE;
        if (i6 != Integer.MAX_VALUE) {
            return i6;
        }
        int c7 = D0.f6711c.a(getClass()).c(this);
        if (c7 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | c7;
            return c7;
        }
        throw new IllegalStateException(AbstractC0025m0.i(c7, "serialized size must be non-negative, was "));
    }

    public final AbstractC0829d0 d() {
        return (AbstractC0829d0) m(5, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return D0.f6711c.a(getClass()).f(this, (AbstractC0837h0) obj);
    }

    public final void g() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (!k()) {
            int i6 = this.zza;
            if (i6 == 0) {
                int g6 = D0.f6711c.a(getClass()).g(this);
                this.zza = g6;
                return g6;
            }
            return i6;
        }
        return D0.f6711c.a(getClass()).g(this);
    }

    public final void i() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean k() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public final void l(U u6) {
        J0 a6 = D0.f6711c.a(getClass());
        C0862u0 c0862u0 = u6.f6779a;
        if (c0862u0 == null) {
            c0862u0 = new C0862u0(u6);
        }
        a6.i(this, c0862u0);
    }

    public abstract Object m(int i6, AbstractC0837h0 abstractC0837h0);

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC0872z0.f6916a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC0872z0.c(this, sb, 0);
        return sb.toString();
    }
}
