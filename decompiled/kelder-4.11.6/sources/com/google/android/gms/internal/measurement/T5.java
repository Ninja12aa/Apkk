package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* loaded from: classes.dex */
public final class T5 extends AbstractC0863j0 {
    private static final InterfaceC0921p0 zzl = new C0833g0(14);
    private static final T5 zzq;
    private static volatile I0 zzr;
    private int zzb;
    private boolean zzf;
    private long zzh;
    private InterfaceC0956t0 zzi;
    private InterfaceC0956t0 zzj;
    private InterfaceC0912o0 zzk;
    private V5 zzm;
    private boolean zzn;
    private boolean zzo;
    private R5 zzp;
    private U zze = U.f7135T;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        T5 t52 = new T5();
        zzq = t52;
        AbstractC0863j0.o(T5.class, t52);
    }

    public T5() {
        L0 l02 = L0.f7017W;
        this.zzi = l02;
        this.zzj = l02;
        this.zzk = C0873k0.f7406W;
    }

    public static S5 G() {
        return (S5) zzq.j();
    }

    public static T5 H() {
        return zzq;
    }

    public final List A() {
        return new C0930q0(this.zzk, zzl, 0);
    }

    public final boolean B() {
        return (this.zzb & 16) != 0;
    }

    public final V5 C() {
        V5 v52 = this.zzm;
        return v52 == null ? V5.v() : v52;
    }

    public final boolean D() {
        return this.zzn;
    }

    public final boolean E() {
        return this.zzo;
    }

    public final R5 F() {
        R5 r52 = this.zzp;
        return r52 == null ? R5.u() : r52;
    }

    public final /* synthetic */ void I(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzq, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001a\u0006\u001a\u0007ࠬ\bဉ\u0004\nဇ\u0005\u000bဇ\u0006\fဉ\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", J.f6901b, "zzm", "zzn", "zzo", "zzp"});
        }
        if (i6 == 3) {
            return new T5();
        }
        if (i6 == 4) {
            return new S5(zzq);
        }
        if (i6 == 5) {
            return zzq;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzr;
        if (i03 != null) {
            return i03;
        }
        synchronized (T5.class) {
            try {
                i02 = zzr;
                if (i02 == null) {
                    i02 = new C0853i0(zzq);
                    zzr = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final U u() {
        return this.zze;
    }

    public final boolean v() {
        return this.zzf;
    }

    public final String w() {
        return this.zzg;
    }

    public final long x() {
        return this.zzh;
    }

    public final InterfaceC0956t0 y() {
        return this.zzi;
    }

    public final InterfaceC0956t0 z() {
        return this.zzj;
    }
}
