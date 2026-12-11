package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class E4 extends AbstractC0863j0 {
    private static final E4 zzi;
    private static volatile I0 zzj;
    private int zzb;
    private InterfaceC0956t0 zze = L0.f7017W;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private int zzh;

    static {
        E4 e42 = new E4();
        zzi = e42;
        AbstractC0863j0.o(E4.class, e42);
    }

    public static D4 A() {
        return (D4) zzi.j();
    }

    public static D4 B(E4 e42) {
        AbstractC0843h0 j = zzi.j();
        j.i(e42);
        return (D4) j;
    }

    public final /* synthetic */ void C(int i5, G4 g42) {
        I();
        this.zze.set(i5, g42);
    }

    public final /* synthetic */ void D(G4 g42) {
        I();
        this.zze.add(g42);
    }

    public final /* synthetic */ void E(ArrayList arrayList) {
        I();
        M.d(arrayList, this.zze);
    }

    public final void F() {
        this.zze = L0.f7017W;
    }

    public final /* synthetic */ void G(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void H(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzg = str;
    }

    public final void I() {
        InterfaceC0956t0 interfaceC0956t0 = this.zze;
        if (((N) interfaceC0956t0).f7042S) {
            return;
        }
        this.zze = android.support.v4.media.session.a.h(interfaceC0956t0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzi, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zze", G4.class, "zzf", "zzg", "zzh", J.f6909k});
        }
        if (i6 == 3) {
            return new E4();
        }
        if (i6 == 4) {
            return new D4(zzi);
        }
        if (i6 == 5) {
            return zzi;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzj;
        if (i03 != null) {
            return i03;
        }
        synchronized (E4.class) {
            try {
                i02 = zzj;
                if (i02 == null) {
                    i02 = new C0853i0(zzi);
                    zzj = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final List t() {
        return this.zze;
    }

    public final int u() {
        return this.zze.size();
    }

    public final G4 v(int i5) {
        return (G4) this.zze.get(i5);
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final String x() {
        return this.zzf;
    }

    public final boolean y() {
        return (this.zzb & 2) != 0;
    }

    public final String z() {
        return this.zzg;
    }
}
