package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ab, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1561ab extends O1 implements InterfaceC1823q2 {
    private static final C1561ab zzi;
    private int zzb;
    private long zzg;
    private C1721k2 zzh = C1721k2.f18110b;
    private String zzd = "";
    private AbstractC1754m1 zze = AbstractC1754m1.f18152b;
    private String zzf = "";

    static {
        C1561ab c1561ab = new C1561ab();
        zzi = c1561ab;
        O1.t(C1561ab.class, c1561ab);
    }

    private C1561ab() {
    }

    public static C1561ab E(AbstractC1805p1 abstractC1805p1, A1 a10) throws C1603d2 {
        O1 o1J = O1.j(zzi, abstractC1805p1, a10);
        O1.w(o1J);
        return (C1561ab) o1J;
    }

    public static C1561ab F() {
        return zzi;
    }

    public final String A() {
        return this.zzf;
    }

    public final long B() {
        return this.zzg;
    }

    public final int C() {
        return this.zzh.size();
    }

    public final Map D() {
        return Collections.unmodifiableMap(this.zzh);
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u00052", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", C1704j2.a(zzaig.zzi, zzaig.zzk, Ta.F())});
        }
        if (i11 == 3) {
            return new C1561ab();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new Za(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1561ab.class);
    }

    public final String y() {
        return this.zzd;
    }

    public final AbstractC1754m1 z() {
        return this.zze;
    }
}
