package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzpq extends zzadk implements zzaes {
    private static final zzpq zzb;
    private int zze;
    private zzadq zzf = zzadk.zzA();
    private zzadq zzg = zzadk.zzA();
    private zzadq zzh = zzadk.zzA();
    private zzadq zzi = zzadk.zzA();
    private zzadq zzj = zzadk.zzA();
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;

    static {
        zzpq zzpqVar = new zzpq();
        zzb = zzpqVar;
        zzadk.zzG(zzpq.class, zzpqVar);
    }

    private zzpq() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0005\u0000\u0001\u0014\u0002\u0014\u0003\u0014\u0004\u0014\u0005\u0014\u0006င\u0000\u0007ဌ\u0001\bဌ\u0002\tဌ\u0003\nင\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zzpp.zza, "zzm", zzpo.zza, "zzn", zzpm.zza, "zzo"});
        }
        if (i11 == 3) {
            return new zzpq();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzpn(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
