package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2247d1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2272i1<MessageType extends AbstractC2272i1<MessageType, BuilderType>, BuilderType extends C2247d1<MessageType, BuilderType>> extends AbstractC2320s0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C2327t2 zzc = C2327t2.f19323f;

    public static AbstractC2272i1 f(Class cls) {
        Map map = zzb;
        AbstractC2272i1 abstractC2272i1 = (AbstractC2272i1) map.get(cls);
        if (abstractC2272i1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC2272i1 = (AbstractC2272i1) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC2272i1 == null) {
            abstractC2272i1 = (AbstractC2272i1) ((AbstractC2272i1) C2357z2.h(cls)).q(6, null);
            if (abstractC2272i1 == null) {
                throw new IllegalStateException();
            }
            map.put(cls, abstractC2272i1);
        }
        return abstractC2272i1;
    }

    public static Object g(Method method, N1 n10, Object... objArr) {
        try {
            return method.invoke(n10, objArr);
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

    public static void j(Class cls, AbstractC2272i1 abstractC2272i1) {
        abstractC2272i1.i();
        zzb.put(cls, abstractC2272i1);
    }

    public static final boolean l(AbstractC2272i1 abstractC2272i1, boolean z10) {
        byte bByteValue = ((Byte) abstractC2272i1.q(1, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zA = V1.f19195c.a(abstractC2272i1.getClass()).a(abstractC2272i1);
        if (z10) {
            abstractC2272i1.q(2, true == zA ? abstractC2272i1 : null);
        }
        return zA;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.N1
    public final void a(M0 m1) {
        V1.f19195c.a(getClass()).d(this, Q0.f(m1));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2320s0
    public final int b(InterfaceC2263g2 interfaceC2263g2) {
        if (n()) {
            int iG = interfaceC2263g2.g(this);
            if (iG >= 0) {
                return iG;
            }
            throw new IllegalStateException(Dc.a.k(iG, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iG2 = interfaceC2263g2.g(this);
        if (iG2 < 0) {
            throw new IllegalStateException(Dc.a.k(iG2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iG2;
        return iG2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.N1
    public final int c() {
        int iG;
        if (n()) {
            iG = V1.f19195c.a(getClass()).g(this);
            if (iG < 0) {
                throw new IllegalStateException(Dc.a.k(iG, "serialized size must be non-negative, was "));
            }
        } else {
            iG = this.zzd & Integer.MAX_VALUE;
            if (iG == Integer.MAX_VALUE) {
                iG = V1.f19195c.a(getClass()).g(this);
                if (iG < 0) {
                    throw new IllegalStateException(Dc.a.k(iG, "serialized size must be non-negative, was "));
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iG;
            }
        }
        return iG;
    }

    public final C2247d1 d() {
        return (C2247d1) q(5, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return V1.f19195c.a(getClass()).h(this, (AbstractC2272i1) obj);
    }

    public final void h() {
        V1.f19195c.a(getClass()).b(this);
        i();
    }

    public final int hashCode() {
        if (n()) {
            return V1.f19195c.a(getClass()).e(this);
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iE = V1.f19195c.a(getClass()).e(this);
        this.zza = iE;
        return iE;
    }

    public final void i() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void k() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1
    public final /* synthetic */ AbstractC2272i1 m() {
        return (AbstractC2272i1) q(6, null);
    }

    public final boolean n() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1
    public final boolean o() {
        return l(this, true);
    }

    public abstract Object q(int i10, AbstractC2272i1 abstractC2272i1);

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.N1
    public final /* synthetic */ M1 r() {
        C2247d1 c2247d1 = (C2247d1) q(5, null);
        c2247d1.f(this);
        return c2247d1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.N1
    public final /* synthetic */ M1 s() {
        return (C2247d1) q(5, null);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = P1.f19161a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        P1.c(this, sb2, 0);
        return sb2.toString();
    }
}
