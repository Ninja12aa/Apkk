package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.J1;
import com.google.android.gms.internal.measurement.O1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class O1<MessageT extends O1<MessageT, BuilderT>, BuilderT extends J1<MessageT, BuilderT>> extends Z0<MessageT, BuilderT> {
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected M2 zzc = M2.f17560f;

    public static O1 j(O1 o10, AbstractC1805p1 abstractC1805p1, A1 a10) throws C1603d2 {
        O1 o1N = o10.n();
        try {
            C2 c2B = C1975z2.f18520b.b(o1N.getClass());
            c2B.i(o1N, C1822q1.x(abstractC1805p1), a10);
            c2B.a(o1N);
            return o1N;
        } catch (K2 e10) {
            throw new C1603d2(e10.getMessage());
        } catch (C1603d2 e11) {
            if (e11.f17955a) {
                throw new C1603d2(e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof C1603d2) {
                throw ((C1603d2) e12.getCause());
            }
            throw new C1603d2(e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C1603d2) {
                throw ((C1603d2) e13.getCause());
            }
            throw e13;
        }
    }

    public static O1 k(O1 o10, byte[] bArr, A1 a10) throws C1603d2 {
        int length = bArr.length;
        if (length != 0) {
            o10 = o10.n();
            try {
                C2 c2B = C1975z2.f18520b.b(o10.getClass());
                c2B.d(o10, bArr, 0, length, new C1602d1(a10));
                c2B.a(o10);
            } catch (K2 e10) {
                throw new C1603d2(e10.getMessage());
            } catch (C1603d2 e11) {
                if (e11.f17955a) {
                    throw new C1603d2(e11);
                }
                throw e11;
            } catch (IOException e12) {
                if (e12.getCause() instanceof C1603d2) {
                    throw ((C1603d2) e12.getCause());
                }
                throw new C1603d2(e12);
            } catch (IndexOutOfBoundsException unused) {
                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        w(o10);
        return o10;
    }

    public static <T extends O1<T, ?>> InterfaceC1941x2<T> r(Class<T> cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            s(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            throw new IllegalStateException("Default instance cannot be null.");
        }
        if (obj instanceof InterfaceC1941x2) {
            return (InterfaceC1941x2) obj;
        }
        K1 k10 = new K1((O1) obj);
        return concurrentMap.replace(cls, obj, k10) ? k10 : (InterfaceC1941x2) concurrentMap.get(cls);
    }

    public static <T extends O1> T s(Class<T> cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (obj == null) {
            obj = (O1) ((O1) T2.a(cls)).x(6);
            if (obj == null) {
                throw new IllegalStateException();
            }
            concurrentMap.put(cls, obj);
        }
        return obj instanceof O1 ? (T) obj : (T) ((K1) obj).f17520a;
    }

    public static void t(Class cls, O1 o10) {
        o10.m();
        zzd.put(cls, o10);
    }

    public static Object u(Method method, InterfaceC1806p2 interfaceC1806p2, Object... objArr) {
        try {
            return method.invoke(interfaceC1806p2, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final boolean v(O1 o10, boolean z10) {
        Object objX = o10.x(1);
        if (objX == null) {
            return true;
        }
        if (objX instanceof Byte) {
            byte bByteValue = ((Byte) objX).byteValue();
            if (bByteValue == 1) {
                return true;
            }
            if (bByteValue == 0) {
                return false;
            }
        }
        boolean zE = C1975z2.f18520b.b(o10.getClass()).e(o10);
        if (z10) {
            o10.x(2);
        }
        return zE;
    }

    public static void w(O1 o10) throws C1603d2 {
        if (o10 != null && !v(o10, true)) {
            throw new C1603d2(new K2(o10).getMessage());
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1823q2
    public final O1 a() {
        return (O1) x(6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1806p2
    public final void d(AbstractC1923w1 abstractC1923w1) {
        C1975z2.f18520b.b(getClass()).g(this, C1940x1.d(abstractC1923w1));
    }

    @Override // com.google.android.gms.internal.measurement.Z0
    public final int e(C2 c10) {
        int iF;
        int iF2;
        if (l()) {
            if (c10 == null) {
                iF2 = C1975z2.f18520b.b(getClass()).f(this);
            } else {
                iF2 = c10.f(this);
            }
            if (iF2 >= 0) {
                return iF2;
            }
            throw new IllegalStateException(p183l7.h.i(new StringBuilder(String.valueOf(iF2).length() + 42), "serialized size must be non-negative, was ", iF2));
        }
        int i10 = this.zzb & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        if (c10 == null) {
            iF = C1975z2.f18520b.b(getClass()).f(this);
        } else {
            iF = c10.f(this);
        }
        q(iF);
        return iF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C1975z2.f18520b.b(getClass()).h(this, (O1) obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1806p2
    public final InterfaceC1789o2 f() {
        return (J1) x(5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1806p2
    public final int g() {
        return e(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1806p2
    public final InterfaceC1941x2 h() {
        return (InterfaceC1941x2) x(7);
    }

    public final int hashCode() {
        if (l()) {
            return C1975z2.f18520b.b(getClass()).b(this);
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iB = C1975z2.f18520b.b(getClass()).b(this);
        this.zza = iB;
        return iB;
    }

    public final boolean l() {
        return this.zzb < 0;
    }

    public final void m() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final O1 n() {
        return (O1) x(4);
    }

    public final J1 o() {
        return (J1) x(5);
    }

    public final J1 p() {
        J1 j10 = (J1) x(5);
        j10.q(this);
        return j10;
    }

    public final void q(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(p183l7.h.i(new StringBuilder(String.valueOf(i10).length() + 42), "serialized size must be non-negative, was ", i10));
        }
        this.zzb = i10 | (this.zzb & Integer.MIN_VALUE);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = C1856s2.f18324a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C1856s2.b(this, sb2, 0);
        return sb2.toString();
    }

    public abstract Object x(int i10);
}
