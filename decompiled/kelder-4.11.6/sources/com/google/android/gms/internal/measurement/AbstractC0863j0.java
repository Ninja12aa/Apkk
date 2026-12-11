package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.measurement.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0863j0 extends M {
    public static final /* synthetic */ int zzd = 0;
    private static final Map zze = new ConcurrentHashMap();
    private int zzb;
    protected T0 zzc;

    public AbstractC0863j0() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = T0.f7121f;
    }

    public static AbstractC0863j0 e(AbstractC0863j0 abstractC0863j0, byte[] bArr, C0783b0 c0783b0) {
        int length = bArr.length;
        if (length != 0) {
            AbstractC0863j0 i5 = abstractC0863j0.i();
            try {
                N0 a3 = K0.f7001c.a(i5.getClass());
                a3.a(i5, bArr, 0, length, new P(c0783b0));
                a3.g(i5);
                abstractC0863j0 = i5;
            } catch (R0 e6) {
                throw e6.a();
            } catch (C0974v0 e7) {
                if (e7.f7604S) {
                    throw new C0974v0(e7.getMessage(), e7);
                }
                throw e7;
            } catch (IOException e8) {
                if (e8.getCause() instanceof C0974v0) {
                    throw ((C0974v0) e8.getCause());
                }
                throw new C0974v0(e8.getMessage(), e8);
            } catch (IndexOutOfBoundsException unused) {
                throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        r(abstractC0863j0);
        return abstractC0863j0;
    }

    public static AbstractC0863j0 n(Class cls) {
        Map map = zze;
        AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) map.get(cls);
        if (abstractC0863j0 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0863j0 = (AbstractC0863j0) map.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (abstractC0863j0 != null) {
            return abstractC0863j0;
        }
        AbstractC0863j0 abstractC0863j02 = (AbstractC0863j0) ((AbstractC0863j0) Y0.c(cls)).s(6);
        if (abstractC0863j02 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC0863j02);
        return abstractC0863j02;
    }

    public static void o(Class cls, AbstractC0863j0 abstractC0863j0) {
        abstractC0863j0.h();
        zze.put(cls, abstractC0863j0);
    }

    public static Object p(Method method, M m6, Object... objArr) {
        try {
            return method.invoke(m6, objArr);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e6);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final boolean q(AbstractC0863j0 abstractC0863j0, boolean z2) {
        byte byteValue = ((Byte) abstractC0863j0.s(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean f6 = K0.f7001c.a(abstractC0863j0.getClass()).f(abstractC0863j0);
        if (z2) {
            abstractC0863j0.s(2);
        }
        return f6;
    }

    public static void r(AbstractC0863j0 abstractC0863j0) {
        if (abstractC0863j0 != null && !q(abstractC0863j0, true)) {
            throw new R0().a();
        }
    }

    @Override // com.google.android.gms.internal.measurement.M
    public final int c(N0 n02) {
        if (g()) {
            int c6 = n02.c(this);
            if (c6 >= 0) {
                return c6;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(c6).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(c6);
            throw new IllegalStateException(sb.toString());
        }
        int i5 = this.zzb & Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE) {
            return i5;
        }
        int c7 = n02.c(this);
        if (c7 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | c7;
            return c7;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(c7).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(c7);
        throw new IllegalStateException(sb2.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return K0.f7001c.a(getClass()).h(this, (AbstractC0863j0) obj);
    }

    public final void f(AbstractC0773a0 abstractC0773a0) {
        N0 a3 = K0.f7001c.a(getClass());
        P2 p22 = abstractC0773a0.f7234c;
        if (p22 == null) {
            p22 = new P2(abstractC0773a0);
        }
        a3.d(this, p22);
    }

    public final boolean g() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            return K0.f7001c.a(getClass()).i(this);
        }
        int i5 = this.zza;
        if (i5 != 0) {
            return i5;
        }
        int i6 = K0.f7001c.a(getClass()).i(this);
        this.zza = i6;
        return i6;
    }

    public final AbstractC0863j0 i() {
        return (AbstractC0863j0) s(4);
    }

    public final AbstractC0843h0 j() {
        return (AbstractC0843h0) s(5);
    }

    public final AbstractC0843h0 k() {
        AbstractC0843h0 abstractC0843h0 = (AbstractC0843h0) s(5);
        abstractC0843h0.i(this);
        return abstractC0843h0;
    }

    public final void l() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final int m() {
        if (g()) {
            int c6 = K0.f7001c.a(getClass()).c(this);
            if (c6 >= 0) {
                return c6;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(c6).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(c6);
            throw new IllegalStateException(sb.toString());
        }
        int i5 = this.zzb & Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE) {
            return i5;
        }
        int c7 = K0.f7001c.a(getClass()).c(this);
        if (c7 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | c7;
            return c7;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(c7).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(c7);
        throw new IllegalStateException(sb2.toString());
    }

    public abstract Object s(int i5);

    public final String toString() {
        String obj = super.toString();
        char[] cArr = E0.f6798a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        E0.b(this, sb, 0);
        return sb.toString();
    }
}
